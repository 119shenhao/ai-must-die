import java.io.*;
import java.lang.reflect.*;
import java.util.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;

/** Original engine update/render, accelerated clock, independent practice starts.
 * Only input flags written after initial level setup; no position/score/collision bypass. */
public final class TraversalProbe extends SpecialProbe {
  static boolean done;
  static Class<?> I,MID,IMG,GFX;
  static Object engine,im,graphics;
  static Method update,draw;
  static Field mode,step,level,cam,finish,life,points,damage,crash,nodes,vert,craft,objects;
  static Field type,shape,ox,oy,ow,oh,cx,cy,cw,ch,x2,y2;
  static boolean[] held,edges;
  static Object[] obs;
  static int fieldInt(Field f,Object o)throws Exception{return f.getInt(o);}
  static Method meth(Class<?> c,String n,Class<?> ret,Class<?>...ts)throws Exception{
    for(Method m:c.getDeclaredMethods())if(m.getName().equals(n)&&m.getReturnType()==ret&&Arrays.equals(m.getParameterTypes(),ts)&&!Modifier.isStatic(m.getModifiers())){m.setAccessible(true);return m;}
    throw new NoSuchMethodException(c.getName()+"."+n);
  }
  static void init(Object h)throws Exception{
    H=h.getClass();ClassLoader cl=H.getClassLoader();
    E=Class.forName("e",false,cl);L=Class.forName("l",false,cl);C=Class.forName("c",false,cl);I=Class.forName("i",false,cl);
    MID=Class.forName("FlippysFlyingFrenzy",false,cl);
    IMG=Class.forName("javax.microedition.lcdui.Image",false,cl);GFX=Class.forName("javax.microedition.lcdui.Graphics",false,cl);
    engine=obj(MID,"a",E,null);actor=h;world=obj(E,"a",L,null);
    mode=field(E,"m",int.class,true);step=field(E,"e",int.class,true);level=field(E,"c",int.class,true);
    cam=field(L,"i",int.class,true);finish=field(L,"h",int.class,true);life=field(H,"k",int.class,true);points=field(H,"i",int.class,true);damage=field(H,"l",int.class,true);
    crash=field(H,"a",boolean.class,false);nodes=field(H,"a",int[][].class,false);vert=field(E,"h",int.class,false);craft=field(H,"e",int[].class,false);
    objects=field(L,"a",Array.newInstance(C,0).getClass(),true);
    type=field(C,"a",byte.class,false);shape=field(C,"b",byte.class,false);
    ox=field(C,"a",int.class,false);oy=field(C,"b",int.class,false);ow=field(C,"c",int.class,false);oh=field(C,"d",int.class,false);
    cx=field(C,"e",int.class,false);cy=field(C,"f",int.class,false);cw=field(C,"i",int.class,false);ch=field(C,"j",int.class,false);x2=field(C,"k",int.class,false);y2=field(C,"l",int.class,false);
    held=(boolean[])obj(I,"a",boolean[].class,null);edges=(boolean[])obj(I,"b",boolean[].class,null);
    im=IMG.getMethod("createImage",int.class,int.class).invoke(null,176,208);graphics=IMG.getMethod("getGraphics").invoke(im);
    update=meth(E,"g",void.class);draw=meth(E,"a",void.class,GFX);
  }
  static void frame()throws Exception{update.invoke(engine);draw.invoke(engine,graphics);}
  static void start(int n)throws Exception{
    // Fixture setup only: select the original practice level and reset session counters.
    set(E,"c",null,n-1);set(E,"d",null,1);set(E,"m",null,200);
    set(E,"h",engine,0);set(E,"g",engine,0);
    flag(E,"e",null,false);flag(E,"b",null,false);
    set(H,"i",null,0);set(H,"j",null,0);set(H,"l",null,0);set(H,"k",null,5);
    set(H,"g",actor,-1);set(H,"h",actor,0);
    Arrays.fill(held,false);Arrays.fill(edges,false);
    frame();
    if(mode.getInt(null)!=5)throw new AssertionError("expected ready: "+mode.getInt(null));
    obs=(Object[])objects.get(null);
    edges[1]=true;frame();
  }
  static double target(double anchor,int policy)throws Exception{
    int[] a=(int[])craft.get(actor);double craftOffset=Math.max(-25,Math.min(0,a[1]-anchor));
    int x=a[0];double best=1e99,answer=45;int preferred=policy==0?42:policy==1?75:105;
    for(int y=28;y<=150;y+=4){
      double v=Math.abs(y-preferred)*.13+Math.abs(y-anchor)*.1;
      for(Object o:obs){
        if(o==null)continue;int t=type.getByte(o),s=shape.getByte(o);
        if(t<1||t>21||t==2||t==7||t==11||t==17||t==19)continue;
        double left,right,top,bottom;
        if(s==0){double rad=cw.getInt(o)/2.0;left=cx.getInt(o)-rad;right=cx.getInt(o)+rad;top=cy.getInt(o)-rad;bottom=cy.getInt(o)+rad;}
        else if(s==2){left=Math.min(ox.getInt(o),x2.getInt(o));right=Math.max(ox.getInt(o),x2.getInt(o));top=Math.min(oy.getInt(o),y2.getInt(o));bottom=Math.max(oy.getInt(o),y2.getInt(o));}
        else{left=cx.getInt(o);right=left+cw.getInt(o);top=cy.getInt(o);bottom=top+ch.getInt(o);}
        if(right<x-30||left>x+130)continue;
        double yy=y+craftOffset, gap=Math.max(top-yy,yy-bottom);
        double near=Math.max(0,left-x);
        double weight=1.0/(1.0+near/30.0);
        if(gap<30)v+=(30-gap)*5*weight;
      }
      if(v<best){best=v;answer=y;}
    }
    return answer;
  }
  static void screenshot(String name)throws Exception{
    Object platform=IMG.getField("platformImage").get(im);
    BufferedImage bi=(BufferedImage)platform.getClass().getMethod("getCanvas").invoke(platform);
    ImageIO.write(bi,"png",new File(name+".png"));
  }
  static boolean attempt(int n,int policy,PrintWriter report,PrintWriter trace)throws Exception{
    start(n);int goal=finish.getInt(null),max=0,ticks=0,retries=0,prevLives=5;boolean success=false;
    int expected=n==1?4000:n==2?5000:5500;
    if(goal!=expected)throw new AssertionError("wrong loaded level "+n+" goal "+goal);
    for(ticks=0;ticks<6500;ticks++){
      int m=mode.getInt(null),l=life.getInt(null),x=cam.getInt(null);max=Math.max(x,max);
      if(l<prevLives)retries+=prevLives-l;prevLives=l;
      if(m==2){success=x>=goal;break;}
      if(l<=0||m>=100)break;
      Arrays.fill(held,false);Arrays.fill(edges,false);
      double y=((int[][])nodes.get(actor))[0][1]/256.0,v=vert.getInt(engine)/256.0,desired=-1;
      if(m==1)edges[1]=true;
      else if(m==0&&!crash.getBoolean(actor)){
        desired=target(y,policy);held[0]=y+4*v>desired;
      }
      if(ticks%50==0)trace.println(n+","+policy+","+ticks+","+m+","+x+","+y+","+v+","+desired+","+held[0]+","+l+","+points.getInt(null));
      frame();
    }
    screenshot("level-"+n+"-policy-"+policy+"-end");
    report.println(n+","+policy+","+goal+","+max+","+ticks+","+life.getInt(null)+","+retries+","+points.getInt(null)+","+damage.getInt(null)+","+mode.getInt(null)+","+success);
    System.out.println("TRAVERSAL level="+n+" policy="+policy+" reached="+max+"/"+goal+" completed="+success);
    return success;
  }
  public static void run(Object h){
    if(done)return;
    try{
      Class<?> ec=Class.forName("e",false,h.getClass().getClassLoader());
      if(field(ec,"m",int.class,true).getInt(null)!=0)return;
      done=true;init(h);
      int first=Integer.getInteger("traversal.first"),last=Integer.getInteger("traversal.last"),passed=0;
      try(PrintWriter report=new PrintWriter(new FileWriter("traversal.csv"),true);PrintWriter trace=new PrintWriter(new FileWriter("traversal-trace.csv"),true)){
        report.println("level,policy,goal,max_camera,ticks,lives,retries,score,damage,mode,completed");
        trace.println("level,policy,tick,mode,camera,anchor_y,vertical,target,fire,lives,score");
        for(int n=first;n<=last;n++){
          boolean ok=false;
          for(int p=0;p<3&&!ok;p++)ok=attempt(n,p,report,trace);
          if(ok)passed++;
        }
      }
      System.out.println("TRAVERSAL_FINISHED passed="+passed+"/"+(last-first+1));
      System.exit(passed==last-first+1?0:2);
    }catch(Throwable t){t.printStackTrace();System.exit(3);}
  }
}
