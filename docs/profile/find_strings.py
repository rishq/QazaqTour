import os, re

kt_files = []
for root, dirs, files in os.walk('app/src/main/java'):
    for f in files:
        if f.endswith('.kt') and f != 'ReviewSeed.kt':
            kt_files.append(os.path.join(root, f))

cyrillic_pattern = re.compile(r'"([^"]*[\u0400-\u04FF]+[^"]*)"')
found = []
for p in kt_files:
    with open(p, 'r', encoding='utf-8') as f:
        lines = f.readlines()
    for idx, line in enumerate(lines, 1):
        clean = line.split('//')[0]
        matches = cyrillic_pattern.findall(clean)
        for m in matches:
            found.append((p, idx, m))

print(f'Total cyrillic string literals found: {len(found)}')
for p, idx, m in found:
    print(f"{p}:{idx}: {m}")
