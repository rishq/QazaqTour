import math, urllib.request, time
from pathlib import Path
from PIL import Image, ImageDraw

UA = {"User-Agent": "QazaqTourDemo/1.0 (hackathon prototype)"}
BASE = "https://tiles.openfreemap.org/planet/20261122_124456_pt"
root = Path("client/app/src/main/assets/map/vector")

def xy(lat, lon, z):
    n = 2 ** z
    x = int((lon + 180) / 360 * n)
    y = int((1 - math.asinh(math.tan(math.radians(lat))) / math.pi) / 2 * n)
    return x, y

def tile_range(lat1, lon1, lat2, lon2, z):
    x1, y1 = xy(lat1, lon1, z)
    x2, y2 = xy(lat2, lon2, z)
    for x in range(min(x1, x2), max(x1, x2) + 1):
        for y in range(min(y1, y2), max(y1, y2) + 1):
            yield z, x, y

tiles = set(tile_range(56.0, 46.0, 40.0, 88.0, 4))
for z in (5, 6, 7):
    tiles |= set(tile_range(56.0, 46.0, 40.0, 88.0, z))
places = [(42.9844,78.3244),(53.0789,70.3106),(43.8096,75.5407),(43.35,79.08),(43.25,77.48),(43.8833,78.6167)]
for lat, lon in places:
    for z in (8, 9, 10):
        tiles |= set(tile_range(lat+0.30, lon-0.30, lat-0.30, lon+0.30, z))

total = 0
failed = []
for i, (z, x, y) in enumerate(sorted(tiles)):
    dest = root / str(z) / str(x) / f"{y}.pbf"
    if dest.exists() and dest.stat().st_size > 0:
        total += dest.stat().st_size
        continue
    dest.parent.mkdir(parents=True, exist_ok=True)
    url = f"{BASE}/{z}/{x}/{y}.pbf"
    for attempt in range(3):
        try:
            req = urllib.request.Request(url, headers=UA)
            with urllib.request.urlopen(req, timeout=60) as r:
                data = r.read()
            dest.write_bytes(data)
            total += len(data)
            break
        except Exception as e:
            if attempt == 2:
                failed.append((z, x, y, str(e)))
            time.sleep(1)
print("tiles", len(tiles), "bytes", total, "failed", failed)

# glyphs
fonts = {"NotoSans": "Noto Sans Regular", "NotoSansBold": "Noto Sans Bold"}
ranges = ["0-255", "256-511", "512-767", "768-1023", "1024-1279", "1280-1535", "8192-8447"]
for alias, font in fonts.items():
    d = Path("client/app/src/main/assets/map/fonts") / alias
    d.mkdir(parents=True, exist_ok=True)
    for rng in ranges:
        url = f"https://tiles.openfreemap.org/fonts/{urllib.parse.quote(font)}/{rng}.pbf"
        try:
            data = urllib.request.urlopen(urllib.request.Request(url, headers=UA), timeout=60).read()
            (d / f"{rng}.pbf").write_bytes(data)
        except Exception as e:
            print("glyph fail", alias, rng, e)

# pin
S = 4
w, h = 96, 120
img = Image.new("RGBA", (w*S, h*S), (0,0,0,0))
d = ImageDraw.Draw(img)
cx, cy, r = 48*S, 42*S, 34*S
d.ellipse([cx-r, cy-r, cx+r, cy+r], fill=(255,255,255,255))
d.ellipse([cx-r+4*S, cy-r+4*S, cx+r-4*S, cy+r-4*S], fill=(31,107,74,255))
d.polygon([(cx-24*S, cy+18*S), (cx+24*S, cy+18*S), (cx, 112*S)], fill=(31,107,74,255))
d.ellipse([cx-12*S, cy-12*S, cx+12*S, cy+12*S], fill=(255,255,255,255))
img = img.resize((w, h), Image.LANCZOS)
Path("client/app/src/main/assets/map").mkdir(parents=True, exist_ok=True)
img.save("client/app/src/main/assets/map/pin.png")
print("pin ok", Path("client/app/src/main/assets/map/pin.png").stat().st_size)
