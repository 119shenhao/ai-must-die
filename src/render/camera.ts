export function cameraView(landscape:boolean,width:number,height:number):{width:number;left:number}{
 if(!landscape)return {width:400,left:0};
 const logicalWidth=width>0&&height>0?720*width/height:1280;
 return {width:logicalWidth,left:100-logicalWidth*.25};
}
