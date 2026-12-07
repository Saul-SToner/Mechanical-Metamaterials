"""Compile/run one original COMSOL Java recipe in a separate output workspace."""
from pathlib import Path
import argparse,json,os,shutil,subprocess,time

def main():
 p=argparse.ArgumentParser(description=__doc__)
 p.add_argument('--study',required=True);p.add_argument('--case',required=True)
 p.add_argument('--output',type=Path,required=True)
 p.add_argument('--timeout',type=int,default=300)
 p.add_argument('--solve',action='store_true',help='Actually dispatch native COMSOL; default is compile only')
 a=p.parse_args();repo=Path(__file__).resolve().parents[1]
 source=(repo/'studies'/a.study/'scripts'/f'{a.case}.java').resolve()
 if not source.is_relative_to(repo/'studies') or not source.is_file():p.error('Unknown recipe')
 bins=Path(os.environ.get('COMSOL_BIN',''))
 compiler=bins/'comsolcompile.exe';batch=bins/'comsolbatch.exe'
 if not compiler.is_file() or not batch.is_file():p.error('Set COMSOL_BIN to the COMSOL6.4 bin/win64 directory')
 root=a.output.resolve()
 if root==repo:p.error('Use a separate output directory, not the repository root')
 stage=root/'studies'/a.study
 for d in ['scripts','models','results','logs']:(stage/d).mkdir(parents=True,exist_ok=True)
 target=stage/'scripts'/source.name
 if (stage/'logs'/f'{a.case}.json').exists():p.error('Case already dispatched here; choose a fresh output directory')
 shutil.copy2(source,target)
 subprocess.run([str(compiler),str(target)],cwd=root,check=True,timeout=120)
 if not a.solve:print('Compiled only; no finite-element solve dispatched.');return
 start=time.monotonic();record={'study':a.study,'case':a.case,'solver':'COMSOL6.4 native Java batch','timeout_s':a.timeout}
 with (stage/'logs'/f'{a.case}.txt').open('wb') as f:
  q=subprocess.Popen([str(batch),'-inputfile',str(target.with_suffix('.class')),'-nosave','-np','2','-batchlog',str(stage/'logs'/f'{a.case}.log')],cwd=root,stdout=f,stderr=subprocess.STDOUT)
  try:record['returncode']=q.wait(timeout=a.timeout)
  except subprocess.TimeoutExpired:
   subprocess.run(['taskkill','/PID',str(q.pid),'/T','/F'],capture_output=True);record['timed_out']=True
 record['elapsed_s']=time.monotonic()-start
 text=(stage/'logs'/f'{a.case}.txt').read_text(encoding='utf8',errors='replace')
 record['export_complete_marker']='MODEL_AND_EXPORT_COMPLETE=true' in text
 record['note']='Exit code alone is not evidence of a complete physical result. Read retained ranges and solver errors.'
 (stage/'logs'/f'{a.case}.json').write_text(json.dumps(record,indent=2))
 print(json.dumps(record,indent=2))
 if record.get('returncode')!=0 or not record['export_complete_marker']:raise SystemExit(1)
if __name__=='__main__':main()
