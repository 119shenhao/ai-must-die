// Browser baseline. Native billing and ads must be added through explicit adapters.
export interface Platform {load(key:string):string|null;save(key:string,value:string):boolean}
export const webPlatform:Platform={
  load(key){try{return localStorage.getItem('amd:'+key);}catch{return null;}},
  save(key,value){try{localStorage.setItem('amd:'+key,value);return true;}catch{return false;}}
};
