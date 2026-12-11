export function cameraView(landscape:boolean,width:number,height:number):{width:number;left:number}{
 if(!landscape)return {width:400,left:0};
 const logicalWidth=width>0&&height>0?720*width/height:1280;
 return {width:logicalWidth,left:100-logicalWidth*.25};
}

// Experimental close camera: uniform scale, with vertical framing of the whole rig.
export function nearCameraView(width:number,height:number,rigTop:number,rigBottom:number){
 const logicalHeight=540;
 const logicalWidth=width>0&&height>0?logicalHeight*width/height:960;
 const limit=Math.max(720-logicalHeight,rigBottom+24-logicalHeight);
 const top=Math.max(0,Math.min(limit,(rigTop+rigBottom-logicalHeight)/2));
 return {width:logicalWidth,left:100-logicalWidth*.25,height:logicalHeight,top};
}
