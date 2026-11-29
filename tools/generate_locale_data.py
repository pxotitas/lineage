#!/usr/bin/env python3
"""Generate localized class/ability/tree descriptions using translate-shell.
The generated YAML is committed; translation is a one-time authoring step, not a runtime dependency.
"""
import json, re, sys, time, urllib.parse, urllib.request
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
RES = ROOT / 'src/main/resources'
CLASSES = RES / 'defaults/classes'
LOCALES = RES / 'lang'


def set_path(root, path, value):
    node = root
    for part in path[:-1]:
        node = node.setdefault(part, {})
    node[path[-1]] = value


def parse_flat_locale(path):
    lines = path.read_text(encoding='utf-8').splitlines()
    root = {}
    i = 0
    while i < len(lines):
        line = lines[i]
        if not line or line.startswith('#'):
            i += 1
            continue
        if line.startswith(' ') or ':' not in line:
            i += 1
            continue
        key, raw = line.split(':', 1)
        raw = raw.strip()
        if raw:
            try: value = json.loads(raw)
            except Exception: value = raw.strip('"\'')
            set_path(root, key.split('.'), value)
            i += 1
            continue
        # A blank value is a list if the following lines are indented list items.
        values = []
        j = i + 1
        while j < len(lines) and lines[j].startswith('  - '):
            raw_item = lines[j][4:].strip()
            try: values.append(json.loads(raw_item))
            except Exception: values.append(raw_item.strip('"\''))
            j += 1
        if values:
            set_path(root, key.split('.'), values)
        else:
            set_path(root, key.split('.'), {})
        i = j
    return root


def write_yaml(node, path, indent=0):
    out = []
    pad = ' ' * indent
    for key, value in node.items():
        if isinstance(value, dict):
            out.append(f'{pad}{key}:')
            out.extend(write_yaml(value, path, indent + 2))
        elif isinstance(value, list):
            out.append(f'{pad}{key}:')
            for item in value:
                out.append(' ' * (indent + 2) + '- ' + json.dumps(item, ensure_ascii=False))
        else:
            out.append(f'{pad}{key}: ' + json.dumps(value, ensure_ascii=False))
    return out


def load_json(path):
    raw = path.read_text(encoding='utf-8')
    raw = re.sub(r'^\s*//.*$', '', raw, flags=re.M)
    return json.loads(raw)


def extract():
    data = {}
    terms = set()
    for folder in sorted(CLASSES.iterdir()):
        if not folder.is_dir() or not (folder / 'class.json').exists():
            continue
        cls = load_json(folder / 'class.json')
        cid = folder.name
        for term in [cls.get('name'), (cls.get('homeland') or {}).get('label')]:
            if term: terms.add(term)
        for field in ('description',):
            if cls.get(field): data[f'classes.{cid}.{field}'] = cls[field]
        for field in ('passive', 'weakness'):
            if cls.get(field): data[f'classes.{cid}.{field}'] = cls[field]
        if (cls.get('kit') or {}).get('name'):
            terms.add(cls['kit']['name'])
        tree_file = folder / 'tree.json'
        if tree_file.exists():
            tree = load_json(tree_file)
            for node in tree.get('nodes', []):
                if node.get('name'): terms.add(node['name'])
                if node.get('description'):
                    data[f'classes.{cid}.tree.{node["id"]}.description'] = node['description']
        abilities_dir = folder / 'abilities'
        if abilities_dir.exists():
            for ability_file in sorted(abilities_dir.glob('*.json')):
                ability = load_json(ability_file)
                aid = ability.get('id', ability_file.stem)
                if ability.get('name'): terms.add(ability['name'])
                if ability.get('description'):
                    data[f'classes.{cid}.abilities.{aid}.description'] = ability['description']
                for node in ability.get('tree', []):
                    if node.get('name'): terms.add(node['name'])
                    if node.get('description'):
                        data[f'classes.{cid}.abilities.{aid}.tree.{node["id"]}.description'] = node['description']
    return data, sorted(terms, key=len, reverse=True)


def mask_text(text, terms):
    masks = {}
    def put(value):
        token = f'ZZQMASK{len(masks):04d}QZZ'
        masks[token] = value
        return token
    # Protect runtime placeholders and newlines first.
    text = re.sub(r'\$[A-Za-z_][A-Za-z0-9_]*|\{[A-Za-z_][A-Za-z0-9_]*\}|§[0-9a-fk-or]', lambda m: put(m.group(0)), text)
    text = text.replace('\n', put('\n'))
    for term in terms:
        if len(term) < 3: continue
        pattern = re.compile(r'(?<![\w])' + re.escape(term) + r'(?![\w])')
        text = pattern.sub(lambda m: put(m.group(0)), text)
    return text, masks


def translate_batch(texts, target):
    separator = "ZXQSEP000QXZ"
    joined = f"\n{separator}\n".join(texts)
    params = urllib.parse.urlencode({"client": "gtx", "sl": "en", "tl": target, "dt": "t", "q": joined})
    url = "https://translate.googleapis.com/translate_a/single?" + params
    request = urllib.request.Request(url, headers={"User-Agent": "Mozilla/5.0"})
    with urllib.request.urlopen(request, timeout=45) as response:
        payload = json.load(response)
    translated = "".join(segment[0] for segment in payload[0] if segment and segment[0])
    output = [part.strip("\n") for part in translated.split(separator)]
    if len(output) != len(texts):
        raise RuntimeError(f"Expected {len(texts)} translated lines, got {len(output)}")
    return output


def translate_all(data, terms, target):
    keys = list(data)
    masked = []
    masks = []
    for key in keys:
        value = data[key]
        if isinstance(value, list):
            for idx, line in enumerate(value):
                m, table = mask_text(str(line), terms); masked.append(m); masks.append(table)
        else:
            m, table = mask_text(str(value), terms); masked.append(m); masks.append(table)
    translated = []
    # Keep requests comfortably below common translation endpoint size limits.
    batch, batch_chars, start = [], 0, 0
    while start < len(masked):
        batch = []
        batch_chars = 0
        while start < len(masked) and (not batch or batch_chars + len(masked[start]) < 3600) and len(batch) < 80:
            batch.append(masked[start]); batch_chars += len(masked[start]); start += 1
        out = translate_batch(batch, target)
        translated.extend(out)
        print(f'[{target}] translated {len(translated)}/{len(masked)} strings', flush=True)
        time.sleep(0.35)
    result = {}
    idx = 0
    for key in keys:
        value = data[key]
        if isinstance(value, list):
            out_list = []
            for _ in value:
                text = translated[idx]
                for token, original in masks[idx].items(): text = text.replace(token, original)
                out_list.append(text); idx += 1
            result[key] = out_list
        else:
            text = translated[idx]
            for token, original in masks[idx].items(): text = text.replace(token, original)
            result[key] = text; idx += 1
    return result


def main():
    for locale in ('en-US','pt-BR','es-ES'):
        current = (LOCALES / f'{locale}.yml').read_text(encoding='utf-8')
        if re.search(r'^(gui|classes):', current, re.M):
            raise SystemExit('Locale files are already nested; this is a one-time generator and will not overwrite them.')
    base = {locale: parse_flat_locale(LOCALES / f'{locale}.yml') for locale in ('en-US','pt-BR','es-ES')}
    data, _ = extract()
    terms = ["Herobrine", "Terralith", "DIO", "JoJo", "Ender Dragon", "Wither", "Minecraft", "Paper", "Arcana", "Sculk", "The World", "Made in Heaven", "King Crimson", "C-Moon", "November Rain", "Hamon"]
    print(f'Extracted {len(data)} translation entries; {sum(len(v) if isinstance(v,list) else 1 for v in data.values())} strings.', flush=True)
    # English source values are included so missing translations always have a deterministic fallback.
    for key, value in data.items(): set_path(base['en-US'], key.split('.'), value)
    for locale, target in [('pt-BR','pt'),('es-ES','es')]:
        translated = translate_all(data, terms, target)
        for key, value in translated.items(): set_path(base[locale], key.split('.'), value)
    for locale, tree in base.items():
        out = write_yaml(tree, LOCALES / f'{locale}.yml')
        (LOCALES / f'{locale}.yml').write_text('\n'.join(out) + '\n', encoding='utf-8')
    print('Wrote nested locale YAML files.', flush=True)

if __name__ == '__main__': main()
