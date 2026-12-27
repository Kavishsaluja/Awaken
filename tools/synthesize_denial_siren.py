"""Original short two-tone denial cue; no third-party siren recording."""
from pathlib import Path
import math, struct, subprocess, tempfile, wave

root = Path(__file__).resolve().parents[1]
rate, seconds = 22050, 2.4
with tempfile.TemporaryDirectory() as folder:
    wav = Path(folder) / "denial.wav"
    phase = 0.0
    frames = bytearray()
    for i in range(round(rate * seconds)):
        t = i / rate
        sweep = .5 - .5 * math.cos(2 * math.pi * t / .8)
        phase += 2 * math.pi * (530 + 300 * sweep) / rate
        envelope = min(1.0, t / .045, (seconds - t) / .16)
        tone = math.sin(phase) + .13 * math.sin(2 * phase)
        value = .26 * max(0, envelope) * tone
        frames.extend(struct.pack("<h", round(max(-1, min(1, value)) * 32767)))
    with wave.open(str(wav), "wb") as out:
        out.setnchannels(1)
        out.setsampwidth(2)
        out.setframerate(rate)
        out.writeframes(frames)
    subprocess.run(["ffmpeg", "-y", "-loglevel", "error", "-i", str(wav), "-c:a", "libvorbis", "-q:a", "4", str(root / "app/src/main/res/raw/system_denied.ogg")], check=True)

