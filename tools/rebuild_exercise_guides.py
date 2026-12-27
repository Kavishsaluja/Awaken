"""Rebuild local CC BY-SA exercise guides from the included original PNG poses.

Requires Pillow and ffmpeg. No network access. Normal build.sh uses bundled MP4s.
"""
from pathlib import Path
import hashlib
import json
import subprocess
import tempfile
from PIL import Image

root = Path(__file__).resolve().parents[1]
source = root / "third_party/exercise-demos"
assets = root / "app/src/main/assets/demos"
raw = root / "app/src/main/res/raw"
record = json.loads((source / "provenance.json").read_text())
guides = record["demonstrations"]

for guide in guides:
    with tempfile.TemporaryDirectory(prefix="awaken-guide-") as directory:
        stage = Path(directory)
        for index in (1, 2, 3):
            pose = Image.open(source / guide["sourceSlug"] / f"frame-{index}.png").convert("RGBA")
            background = Image.new("RGB", pose.size, "#000000")
            background.paste(pose, (0, 0), pose)
            background.save(stage / f"pose-{index}.png")
        hold = guide["kind"] in ("plank", "sideplank", "wallsit")
        sequence = [2] * 5 if hold else [3, 2, 1, 2, 3]
        frames = "".join(f"file '{stage / f'pose-{index}.png'}'\nduration 0.8\n" for index in sequence)
        frames += f"file '{stage / f'pose-{sequence[-1]}.png'}'\n"
        (stage / "frames.txt").write_text(frames)
        output = raw / (guide["resource"] + ".mp4")
        subprocess.run([
            "ffmpeg", "-hide_banner", "-loglevel", "error", "-y", "-f", "concat", "-safe", "0",
            "-i", str(stage / "frames.txt"), "-an", "-vf", "fps=24,format=yuv420p", "-t", "4",
            "-c:v", "libx264", "-profile:v", "baseline", "-level", "3.0", "-crf", "20",
            "-preset", "fast", "-movflags", "+faststart", str(output),
        ], check=True)
        guide["sha256"] = hashlib.sha256(output.read_bytes()).hexdigest()
        guide["bytes"] = output.stat().st_size
        print(guide["kind"], guide["bytes"])

(source / "provenance.json").write_text(json.dumps(record, indent=2))
(assets / "credits.json").write_text(json.dumps(guides, indent=2))
