import {cameraView,nearCameraView} from './camera.js';
type Color=readonly [number,number,number,number];
export class Renderer {
  private gl:WebGL2RenderingContext;private program:WebGLProgram;private buffer:WebGLBuffer;private vao:WebGLVertexArrayObject;
  private data:number[]=[];
  private cameraUniform:WebGLUniformLocation;
  viewWidth=400;viewLeft=0;viewHeight=720;viewTop=0;
  constructor(readonly canvas:HTMLCanvasElement,readonly landscape=false,readonly near=false){
    const gl=canvas.getContext('webgl2',{alpha:false,antialias:true});
    if(!gl)throw new Error('WebGL 2 is required');
    this.gl=gl;
    const shader=(type:number,source:string)=>{
      const s=gl.createShader(type);if(!s)throw new Error('Shader allocation failed');
      gl.shaderSource(s,source);gl.compileShader(s);
      if(!gl.getShaderParameter(s,gl.COMPILE_STATUS))throw new Error(gl.getShaderInfoLog(s)||'Shader compilation failed');
      return s;
    };
    const vs=shader(gl.VERTEX_SHADER,`#version 300 es
in vec2 aPosition;in vec4 aColor;out vec4 vColor;uniform vec4 uCamera;
void main(){gl_Position=vec4((aPosition-uCamera.xy)/vec2(uCamera.z*0.5,-uCamera.w*0.5)+vec2(-1.0,1.0),0.0,1.0);vColor=aColor;}`);
    const fs=shader(gl.FRAGMENT_SHADER,`#version 300 es
precision mediump float;in vec4 vColor;out vec4 color;void main(){color=vColor;}`);
    const p=gl.createProgram(),b=gl.createBuffer(),vao=gl.createVertexArray();
    if(!p||!b||!vao)throw new Error('GPU allocation failed');
    gl.attachShader(p,vs);gl.attachShader(p,fs);gl.linkProgram(p);gl.deleteShader(vs);gl.deleteShader(fs);
    if(!gl.getProgramParameter(p,gl.LINK_STATUS))throw new Error(gl.getProgramInfoLog(p)||'Program link failed');
    this.program=p;this.buffer=b;this.vao=vao;
    const cameraUniform=gl.getUniformLocation(p,'uCamera');if(cameraUniform===null)throw new Error('Camera uniform unavailable');this.cameraUniform=cameraUniform;
    gl.bindVertexArray(vao);gl.bindBuffer(gl.ARRAY_BUFFER,b);
    const pos=gl.getAttribLocation(p,'aPosition'),col=gl.getAttribLocation(p,'aColor');
    gl.enableVertexAttribArray(pos);gl.vertexAttribPointer(pos,2,gl.FLOAT,false,24,0);
    gl.enableVertexAttribArray(col);gl.vertexAttribPointer(col,4,gl.FLOAT,false,24,8);
  }
  begin(rigTop=0,rigBottom=720){
    const gl=this.gl,dpr=Math.min(devicePixelRatio||1,2.5);
    const w=Math.max(1,Math.round(this.canvas.clientWidth*dpr)),h=Math.max(1,Math.round(this.canvas.clientHeight*dpr));
    if(this.canvas.width!==w||this.canvas.height!==h){this.canvas.width=w;this.canvas.height=h;}
    const camera=this.near?nearCameraView(w,h,rigTop,rigBottom):{...cameraView(this.landscape,w,h),height:720,top:0};
    this.viewWidth=camera.width;this.viewLeft=camera.left;this.viewHeight=camera.height;this.viewTop=camera.top;
    gl.viewport(0,0,w,h);gl.clearColor(.065,.1,.14,1);gl.clear(gl.COLOR_BUFFER_BIT);this.data.length=0;
  }
  private vertex(x:number,y:number,c:Color){this.data.push(x,y,...c);}
  private quad(ax:number,ay:number,bx:number,by:number,cx:number,cy:number,dx:number,dy:number,c:Color){
    this.vertex(ax,ay,c);this.vertex(bx,by,c);this.vertex(cx,cy,c);this.vertex(ax,ay,c);this.vertex(cx,cy,c);this.vertex(dx,dy,c);
  }
  rect(x:number,y:number,w:number,h:number,c:Color){this.quad(x,y,x+w,y,x+w,y+h,x,y+h,c);}
  line(x:number,y:number,xx:number,yy:number,width:number,c:Color){
    const dx=xx-x,dy=yy-y,d=Math.hypot(dx,dy);if(d<1e-6)return;
    const a=-dy/d*width/2,b=dx/d*width/2;
    this.quad(x+a,y+b,xx+a,yy+b,xx-a,yy-b,x-a,y-b,c);
  }
  polygon(points:readonly (readonly [number,number])[],c:Color){
    for(let i=1;i+1<points.length;i++){const a=points[0],b=points[i],d=points[i+1];this.vertex(a[0],a[1],c);this.vertex(b[0],b[1],c);this.vertex(d[0],d[1],c);}
  }
  end(){const gl=this.gl;gl.useProgram(this.program);gl.uniform4f(this.cameraUniform,this.viewLeft,this.viewTop,this.viewWidth,this.viewHeight);gl.bindVertexArray(this.vao);gl.bindBuffer(gl.ARRAY_BUFFER,this.buffer);gl.bufferData(gl.ARRAY_BUFFER,new Float32Array(this.data),gl.DYNAMIC_DRAW);gl.drawArrays(gl.TRIANGLES,0,this.data.length/6);}
}
