from pathlib import Path
root=Path(__file__).resolve().parents[1];res=root/'app/src/main/res';brand=root/'branding';brand.mkdir(exist_ok=True)
paths='M5,42 L23,5 L28,15 L15,42 Z M29,19 L41,42 L31,42 L24,28 Z M16,33 L29,33 L32,39 L13,39 Z'
for name,color in [('awaken-mark-white','#ffffff'),('awaken-mark-black','#000000')]:
 (brand/(name+'.svg')).write_text(f'<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 48 48"><title>Awaken — Aperture A</title><path fill="{color}" d="{paths}"/></svg>')
(brand/'awaken-lockup.svg').write_text(f'<svg xmlns="http://www.w3.org/2000/svg" width="880" height="160" viewBox="0 0 880 160"><rect width="880" height="160" fill="#000"/><g fill="#fff" transform="translate(30 24) scale(2.25)"><path d="{paths}"/></g><text x="180" y="95" fill="#fff" font-family="Arial,sans-serif" font-size="66" font-weight="600" letter-spacing="12">AWAKEN</text><text x="184" y="130" fill="#aaa" font-family="Arial,sans-serif" font-size="14" letter-spacing="4">EVERY DAY. A LITTLE STRONGER.</text></svg>')
vector=f'<vector xmlns:android="http://schemas.android.com/apk/res/android" android:width="108dp" android:height="108dp" android:viewportWidth="108" android:viewportHeight="108"><group android:translateX="18" android:translateY="18" android:scaleX="1.5" android:scaleY="1.5"><path android:fillColor="#FFFFFF" android:pathData="{paths}"/></group></vector>'
(res/'drawable/awaken_foreground.xml').write_text(vector)
(res/'drawable/icon.xml').write_text(vector.replace('<group','<path android:fillColor="#000000" android:pathData="M0,0H108V108H0Z"/><group',1))
for folder,mono in [('mipmap-anydpi-v26',False),('mipmap-anydpi-v33',True)]:
 d=res/folder;d.mkdir(exist_ok=True);(d/'ic_launcher.xml').write_text('<adaptive-icon xmlns:android="http://schemas.android.com/apk/res/android"><background android:drawable="@android:color/black"/><foreground android:drawable="@drawable/awaken_foreground"/>'+('<monochrome android:drawable="@drawable/awaken_foreground"/>' if mono else '')+'</adaptive-icon>')
d=res/'values-v31';d.mkdir(exist_ok=True);(d/'splash.xml').write_text('<resources><style name="AppTheme" parent="AwakenBase"><item name="android:windowSplashScreenBackground">#000000</item><item name="android:windowSplashScreenAnimatedIcon">@drawable/awaken_foreground</item><item name="android:windowSplashScreenAnimationDuration">250</item></style></resources>')
p=res/'values/styles.xml';s=p.read_text().replace('<style name="AppTheme" parent="android:style/Theme.Material.NoActionBar">','<style name="AppTheme" parent="AwakenBase"/>\n <style name="AwakenBase" parent="android:style/Theme.Material.NoActionBar">');p.write_text(s)
try:
 import cairosvg
 for name in ['awaken-mark-white','awaken-mark-black','awaken-lockup']:
  cairosvg.svg2png(url=str(brand/(name+'.svg')),write_to=str(brand/(name+'.png')),output_width=1024 if name!='awaken-lockup' else 1760,output_height=1024 if name!='awaken-lockup' else 320)
 print('Vector and PNG brand kit ready')
except ImportError:print('Vector brand kit ready')
