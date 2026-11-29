#!/usr/bin/env python3
import json,re,time,urllib.parse,urllib.request
from pathlib import Path
ROOT=Path(__file__).resolve().parents[1]
ARCANA=ROOT.parent/'arcana/src/main/java/arcana/px/enchants'
LOCALES=ROOT/'src/main/resources/lang'

def extract():
    data={}
    for path in sorted(ARCANA.glob('*.java')):
        if path.name=='Enchants.java': continue
        src=path.read_text(encoding='utf-8')
        match=re.search(r'EnchantInfo\.of\("([^\"]+)",\s*"((?:\\.|[^"\\])*)"',src)
        if not match: continue
        eid=match.group(1); name=json.loads('"'+match.group(2)+'"')
        data[f'enchantments.{eid}.name']=name
        desc=re.search(r'\.describe\((.*?)\)\s*;',src,re.S)
        if desc:
            lines=[json.loads('"'+x+'"') for x in re.findall(r'"((?:\\.|[^"\\])*)"',desc.group(1))]
            if lines: data[f'enchantments.{eid}.description']=lines
    return data

def protect(text):
    masks={}
    def repl(m):
        token=f'ZZQENCH{len(masks):04d}QZZ'; masks[token]=m.group(0); return token
    text=re.sub(r'\$[A-Za-z_][A-Za-z0-9_]*|\{[A-Za-z_][A-Za-z0-9_]*\}|§[0-9a-fk-or]',repl,text)
    for term in ['Minecraft','Arcana','Ender Dragon','Wither','Sculk','TNT','PvP']:
        text=re.sub(r'(?<![\w])'+re.escape(term)+r'(?![\w])',repl,text)
    return text,masks

def translate_batch(texts,target):
    sep='ZXQENCHSEP000QXZ'
    q=f'\n{sep}\n'.join(texts)
    params=urllib.parse.urlencode({'client':'gtx','sl':'en','tl':target,'dt':'t','q':q})
    req=urllib.request.Request('https://translate.googleapis.com/translate_a/single?'+params,headers={'User-Agent':'Mozilla/5.0'})
    with urllib.request.urlopen(req,timeout=45) as response: payload=json.load(response)
    joined=''.join(x[0] for x in payload[0] if x and x[0])
    parts=[x.strip('\n') for x in joined.split(sep)]
    if len(parts)!=len(texts): raise RuntimeError(f'Expected {len(texts)} outputs, got {len(parts)}')
    return parts

def translate(data,target):
    keys=[]; originals=[]; masks=[]
    for key,value in data.items():
        vals=value if isinstance(value,list) else [value]
        for item in vals:
            text,table=protect(str(item)); keys.append(key); originals.append(text); masks.append(table)
    out=[]; i=0
    while i<len(originals):
        batch=[]; chars=0
        while i<len(originals) and (not batch or chars+len(originals[i])<3600) and len(batch)<80:
            batch.append(originals[i]); chars+=len(originals[i]); i+=1
        out.extend(translate_batch(batch,target)); print(f'{target}: {len(out)}/{len(originals)}',flush=True); time.sleep(.35)
    translated={}; index=0
    for key,value in data.items():
        vals=value if isinstance(value,list) else [value]
        converted=[]
        for _ in vals:
            text=out[index]
            for token,original in masks[index].items(): text=text.replace(token,original)
            converted.append(text); index+=1
        translated[key]=converted if isinstance(value,list) else converted[0]
    return translated

def yaml_value(value): return json.dumps(value,ensure_ascii=False)
def main():
    for locale in ('en-US','pt-BR','es-ES'):
        if '\nenchantments:\n' in (LOCALES/f'{locale}.yml').read_text(encoding='utf-8'):
            raise SystemExit('Enchantment locale section already exists; refusing to append duplicates.')
    data=extract(); print(f'Extracted {len(data)} Arcana entries.',flush=True)
    translations={'en-US':data,'pt-BR':translate(data,'pt'),'es-ES':translate(data,'es')}
    for locale,entries in translations.items():
        p=LOCALES/f'{locale}.yml'
        with p.open('a',encoding='utf-8') as f:
            f.write('\nenchantments:\n')
            ids=sorted({key.split('.')[1] for key in entries})
            for eid in ids:
                f.write(f'  {eid}:\n')
                name=entries.get(f'enchantments.{eid}.name')
                if name is not None: f.write(f'    name: {yaml_value(name)}\n')
                desc=entries.get(f'enchantments.{eid}.description')
                if desc is not None:
                    f.write('    description:\n')
                    for line in desc: f.write(f'      - {yaml_value(line)}\n')
    print('Wrote Arcana enchantment locale sections.',flush=True)
if __name__=='__main__': main()
