"""Lightweight checks for links, data syntax and accidental local/private files."""
from pathlib import Path
import csv,json,re
R=Path(__file__).resolve().parents[1]
issues=[];empty_diagnostic_tables=[];counts={'json':0,'csv':0,'markdown_links':0}
for p in R.rglob('*'):
 if not p.is_file() or '.git' in p.parts:continue
 if p.suffix.lower() in ['.mph','.class','.key','.pem'] or p.name.startswith('.env'):issues.append('Excluded file: '+str(p.relative_to(R)))
 if p.suffix in ['.md','.json','.csv','.txt','.py','.java','.yml','.cff']:
  s=p.read_text(encoding='utf8')
  # Drive-root paths, user profile paths and common token formats must not be committed.
  if re.search(r'(?<![A-Za-z])[A-Za-z]:[/\\]|/(?:Users|home)/|gh[pousr]_[A-Za-z0-9]{20,}|github_pat_[A-Za-z0-9_]{20,}',s):issues.append('Sensitive/path pattern: '+str(p.relative_to(R)))
 if p.suffix=='.json':json.loads(s);counts['json']+=1
 if p.suffix=='.csv':
  rows=list(csv.reader(s.splitlines()));counts['csv']+=1
  if len(rows)<2:empty_diagnostic_tables.append(str(p.relative_to(R)))
 if p.suffix=='.md':
  for target in re.findall(r'\]\(([^)]+)\)',s):
   if '://' in target or target.startswith('#'):continue
   counts['markdown_links']+=1
   if not (p.parent/target.split('#')[0]).exists():issues.append('Broken link: '+str(p.relative_to(R))+' -> '+target)
print(json.dumps({'counts':counts,'empty_diagnostic_tables':empty_diagnostic_tables,'issues':issues},indent=2))
if issues:raise SystemExit(1)
