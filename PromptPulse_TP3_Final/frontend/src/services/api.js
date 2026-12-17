const API = import.meta.env.VITE_API_URL || "http://localhost:8080";
export async function get(path){const r=await fetch(API+path);if(!r.ok)throw new Error(await r.text());return r.json();}
export async function post(path,data){const r=await fetch(API+path,{method:"POST",headers:{"Content-Type":"application/json"},body:JSON.stringify(data)});if(!r.ok)throw new Error(await r.text());return r.status===204?null:r.json();}
export {API};
