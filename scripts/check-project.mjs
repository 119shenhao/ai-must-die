import { readFileSync, readdirSync, existsSync } from 'node:fs';
import { join, dirname, resolve, relative, isAbsolute, extname } from 'node:path';
import { fileURLToPath } from 'node:url';

const root = fileURLToPath(new URL('../', import.meta.url));
const errors = [];
const fail = message => errors.push(message);
const read = p => readFileSync(join(root,p),'utf8');
function files(dir) {
  if (!existsSync(join(root,dir))) { fail('Missing directory: '+dir); return []; }
  return readdirSync(join(root,dir),{withFileTypes:true}).flatMap(e=>{
    const p=join(dir,e.name);
    return e.isDirectory()?files(p):e.isFile()?[p]:[];
  });
}
const required = ['README.md','AGENTS.md','doc/design/GAME_REQUIREMENTS.md',
  'doc/development/ENGINE_ARCHITECTURE.md','doc/development/TECHNICAL_SPECIFICATION.md',
  'doc/development/TESTING_STANDARD.md','doc/management/DEVELOPMENT_ROADMAP.md',
  'doc/management/PROJECT_STATUS.md'];
for (const p of required) if (!existsSync(join(root,p))) fail('Missing required document: '+p);
const designs=files('doc/design').filter(p=>p.endsWith('.md'));
const docs=[...new Set([...required.filter(p=>existsSync(join(root,p))),...designs,
  ...files('doc/development').filter(p=>p.endsWith('.md')),
  ...files('doc/management').filter(p=>p.endsWith('.md'))])];
function links(p) {
  const content=read(p).replace(/^[ \t]*~~~[^\n]*\n[\s\S]*?^[ \t]*~~~[ \t]*$/gm,'')
    .replace(/^[ \t]*\x60{3,}[^\n]*\n[\s\S]*?^[ \t]*\x60{3,}[ \t]*$/gm,'')
    .replace(/\x60[^\n\x60]*\x60/g,'');
  return [...content.matchAll(/\[[^\]\n]*\]\(\s*(<[^>\n]+>|[^)\s]+)(?:\s+"[^"\n]*")?\s*\)/g)]
    .map(m=>m[1].replace(/^<|>$/g,'')).filter(s=>!s.startsWith('#')&&!/^(?:[a-z][a-z\d+.-]*:|\/\/)/i.test(s));
}
function target(p,link) {
  try {
    const part=decodeURIComponent(link.split('#')[0].split('?')[0]);
    if (!part) return resolve(root,p);
    const t=resolve(root,dirname(p),part);
    const rel=relative(root,t);
    if (rel==='..'||rel.startsWith('../')||rel.startsWith('..\\')||isAbsolute(rel)) {
      fail(p+': link escapes repository: '+link); return null;
    }
    return t;
  } catch { fail(p+': invalid link: '+link); return null; }
}
for(const p of docs) for(const link of links(p)) {
  const t=target(p,link);
  if(t&&!existsSync(t)) fail(p+': broken relative link: '+link);
}
const index='doc/design/GAME_REQUIREMENTS.md';
if(existsSync(join(root,index))) {
  const refs=new Set(links(index).map(l=>target(index,l)));
  for(const p of designs) if(p!==index&&!refs.has(resolve(root,p))) fail('Design topic not indexed: '+p);
}
const pkg=JSON.parse(read('package.json'));
for(const key of ['dependencies','optionalDependencies','peerDependencies','bundledDependencies','bundleDependencies']) {
  if(Object.keys(pkg[key]??{}).length) fail('Unapproved runtime dependencies: '+key);
}
for(const name of ['typescript','vite']) if(!pkg.devDependencies?.[name]) fail('Missing agreed development tool: '+name);
for(const p of files('src').filter(p=>['.ts','.tsx','.js','.jsx','.mjs','.cjs'].includes(extname(p)))) {
  const s=read(p);
  if(/\bgetContext\s*\(\s*['"\x60](?:2d|webgl|experimental-webgl|webgpu)['"\x60]/i.test(s)) fail('Non-WebGL2 context detected: '+p);
  for(const m of s.matchAll(/(?:\bfrom\s*|\bimport\s*(?:\(\s*)?|\brequire\s*\(\s*)['"]([^'"\n]+)['"]/g)) {
    if(!/^(?:\.{1,2}\/|\/)/.test(m[1])) fail('Non-relative runtime import in '+p+': '+m[1]);
  }
}
const renderer='src/render/renderer.ts';
if(!existsSync(join(root,renderer))||!/\bgetContext\s*\(\s*['"\x60]webgl2['"\x60]/.test(read(renderer))) fail('Expected native WebGL2 renderer not found');
if(errors.length) { console.error(errors.join('\n')); process.exitCode=1; }
else console.log('Project guard passed: '+docs.length+' active documents, design index, runtime dependency and renderer checks.');
