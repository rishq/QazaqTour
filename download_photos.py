import json, re, urllib.parse, urllib.request, html
from pathlib import Path
from PIL import Image, ImageOps
from io import BytesIO

UA = {"User-Agent": "QazaqTourDemo/1.0 (hackathon prototype)"}
titles = {
    "kolsai": "File:Kolsai lake.jpg",
    "borovoe": "File:Lake Burabai 2.jpg",
    "tamgaly": "File:Tamgaly-Tas Petroglyphs.JPG",
    "charyn": "File:Charyn Canyon, Kazakhstan 01.jpg",
    "issyk": "File:Озеро Иссык летом.jpg",
    "dune": "File:Алтын-Эмель, Поющий бархан.jpg",
}
out = Path("client/app/src/main/res/drawable-nodpi")
out.mkdir(parents=True, exist_ok=True)
credits = {}
for pid, title in titles.items():
    url = "https://commons.wikimedia.org/w/api.php?" + urllib.parse.urlencode({
        "action": "query", "titles": title, "prop": "imageinfo",
        "iiprop": "url|extmetadata", "iiurlwidth": 1400, "format": "json",
    })
    data = json.load(urllib.request.urlopen(urllib.request.Request(url, headers=UA), timeout=40))
    page = next(iter(data["query"]["pages"].values()))
    info = page["imageinfo"][0]
    meta = info.get("extmetadata", {})
    artist = re.sub(r"<[^>]+>", "", meta.get("Artist", {}).get("value", "")).strip()
    artist = html.unescape(artist) or "Wikimedia Commons"
    lic = meta.get("LicenseShortName", {}).get("value", "CC")
    thumb = info.get("thumburl") or info["url"]
    raw = urllib.request.urlopen(urllib.request.Request(thumb, headers=UA), timeout=90).read()
    img = Image.open(BytesIO(raw))
    img = ImageOps.exif_transpose(img).convert("RGB")
    w, h = img.size
    target_w = 1200
    if w > target_w:
        img = img.resize((target_w, round(h * target_w / w)), Image.LANCZOS)
    dest = out / f"photo_{pid}.jpg"
    img.save(dest, "JPEG", quality=82, optimize=True, progressive=True)
    credits[pid] = {"title": title, "artist": artist, "license": lic, "file": dest.name, "size": dest.stat().st_size, "w": img.width, "h": img.height}
    print(pid, dest.stat().st_size, img.size, "|", artist, "|", lic)
Path("photo_credits.json").write_text(json.dumps(credits, ensure_ascii=False, indent=2), encoding="utf-8")
print("total", sum(c["size"] for c in credits.values()))
