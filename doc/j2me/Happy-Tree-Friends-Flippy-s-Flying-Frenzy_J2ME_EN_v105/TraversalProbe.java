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
    update=meth(E,"g",void.class);draw=meth(E,"a",void.class,GFX);plannerFields();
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
  static final int HORIZON=48, CHUNK=5, V_BINS=48, Y_BINS=96, SIZE=V_BINS*Y_BINS;
  static final double INF=1e50;
  static int commandMask=0,commandRemaining=0;
  static ArrayList<double[]> failures=new ArrayList<>();
  static Field active,triggered,stamp,phase,baseX,baseY;
  static void plannerFields()throws Exception{
    active=field(C,"a",boolean.class,false);triggered=field(C,"c",boolean.class,false);stamp=field(C,"n",int.class,false);
    phase=field(C,"m",int.class,false);baseX=field(C,"g",int.class,false);baseY=field(C,"h",int.class,false);
  }
  static final int[] WAVE={0,1,2,3,2,1,0,-1,-2,-3,-2,-1};
  static class Hazard{
    int t,s,x,y,w,h,ax,ay,bx,by,phase,origX,origY;boolean active,trigger;
  }
  static ArrayList<Hazard> hazards(int x)throws Exception{
    ArrayList<Hazard> list=new ArrayList<>();
    for(Object o:obs){
      if(o==null)continue;int t=type.getByte(o),s=shape.getByte(o);
      if(t<1||t>21||t==2||t==7||t==11||t==17||t==19)continue;
      if(t==13&&!active.getBoolean(o)||t==16&&triggered.getBoolean(o))continue;
      if(t==14&&(s==2||step.getInt(null)-stamp.getInt(o)>=10))continue;
      Hazard z=new Hazard();z.t=t;z.s=s;z.x=cx.getInt(o);z.y=cy.getInt(o);z.w=cw.getInt(o);z.h=ch.getInt(o);z.ax=ox.getInt(o);z.ay=oy.getInt(o);z.bx=x2.getInt(o);z.by=y2.getInt(o);z.phase=phase.getInt(o);z.origX=baseX.getInt(o);z.origY=baseY.getInt(o);z.active=active.getBoolean(o);z.trigger=field(C,"b",boolean.class,false).getBoolean(o);
      if(Math.max(z.x+z.w,Math.max(z.ax,z.s==2?z.bx:z.ax))<x-75||Math.min(z.x,z.ax)>x+HORIZON*4+180)continue;
      list.add(z);
    }
    return list;
  }
  static double collisionCost(Hazard z,int x,int y,int tick,int baseStep,int camera,int radius,int policy){
    int hx=z.x,hy=z.y;int margin=policy==0?6:policy==1?3:9;
    if(z.t==13){
      int futureStart=Math.max(0,(z.ax-camera-176)/4);
      int n=Math.max(0,tick-futureStart);
      hx-=2*n;
      if(z.phase!=0){for(int j=futureStart;j<tick;j++)hy-=WAVE[Math.floorMod(baseStep+j+z.phase,WAVE.length)];}
      else margin+=3;
    }
    if(z.t==4){
      // Predict the swinging object's original per-step displacement using its activation time.
      int first=z.trigger?0:Math.max(0,(z.ax-camera-226)/4);
      if(tick>=first){
        int act=z.trigger?z.phase:baseStep+first;
        int xx=z.trigger?z.ax:z.origX+80;
        for(int j=first;j<tick;j++)xx-=(baseStep+j-act)/2;
        hx=xx-z.w/2;
        hy=z.origY+(int)(Math.sin(Math.toRadians(z.origX+80-xx))*51.0)-z.h/2;
      }
      margin+=4;
    }
    double gap;
    if(z.s==0){gap=Math.hypot(x-hx,y-hy)-(z.w/2+radius);}
    else if(z.s==1){
      double dx=Math.max(hx-(x+22),(x-22)-(hx+z.w)),dy=Math.max(hy-(y+20),(y-20)-(hy+z.h));
      gap=Math.max(dx,dy);
    }else{
      int mnx=Math.min(z.ax,z.bx)-radius/2,mny=Math.min(z.ay,z.by)-radius/2,mxx=Math.max(z.ax,z.bx),mxy=Math.max(z.ay,z.by);
      double rectGap=Math.max(Math.max(mnx-x,x-mxx),Math.max(mny-y,y-mxy));
      // Approximate original line test, including its bounding rectangle and integer slope.
      long dx=Math.abs(z.bx-z.ax),dy=Math.abs(z.by-z.ay);
      if(dx==0)return 0;
      long xx=x-Math.min(z.ax,z.bx),yy=y-(z.bx<z.ax?-z.by:z.ay);
      if(yy>0)yy=-yy;
      long slope=-(dy<<16)/dx;
      double lineGap=Math.abs((slope*xx-(yy<<16))>>16)/Math.sqrt((slope>>16)*(slope>>16)+1)-radius;
      gap=Math.max(rectGap,lineGap);
      margin+=4;
    }
    if(gap<0)return 2500+(-gap)*90;
    if(gap<margin)return (margin-gap)*(margin-gap)*1.2;
    return 0;
  }
  static int idx(int y,int v){int a=Math.max(0,Math.min(Y_BINS-1,y>>9));int b=Math.max(0,Math.min(V_BINS-1,(v+2048)>>7));return a*V_BINS+b;}
  static boolean plan(int policy)throws Exception{
    int y0=((int[][])nodes.get(actor))[0][1],v0=vert.getInt(engine);
    int[] xy=(int[])craft.get(actor);
    int startX=xy[0],camera=cam.getInt(null),baseStep=step.getInt(null),radius=get(H,"f",actor);
    ArrayList<Hazard> list=hazards(startX);
    double[][] risk=new double[HORIZON][189];
    for(int t=0;t<HORIZON;t++){
      int x=startX+4*(t+1);
      for(int y=3;y<185;y++){
        double c=(y<22?(22-y)*2:y>166?(y-166)*2:0)+Math.abs(y-(policy==0?90:policy==1?110:70))*.012;
        for(Hazard z:list)c+=collisionCost(z,x,y-14,t+1,baseStep,camera,radius,policy);
        for(double[] f:failures){
          double dx=Math.abs(x-f[0]),dy=Math.abs(y-14-f[1]);
          if(dx<45&&dy<30)c+=(45-dx)*(30-dy)*.35;
        }
        risk[t][y]=c;
      }
    }
    double[] ca=new double[SIZE],cb=new double[SIZE];Arrays.fill(ca,INF);
    int[] ya=new int[SIZE],yb=new int[SIZE],va=new int[SIZE],vb=new int[SIZE],ma=new int[SIZE],mb=new int[SIZE];
    int id=idx(y0,v0);ca[id]=0;ya[id]=y0;va[id]=v0;
    for(int t=0;t<HORIZON;t++){
      Arrays.fill(cb,INF);
      for(int j=0;j<SIZE;j++)if(ca[j]<INF){
        for(int fire=0;fire<=1;fire++){
          int v=va[j],a=Math.abs(v);
          if(fire==1){if((v>>8)>-4)v-=a/2+100;}
          else{if((v>>8)<10)v+=100+a/16;if((v>>8)>10)v=2560;}
          int y=ya[j]+v,py=y>>8;
          if(py<3||py>=185)continue;
          double cost=ca[j]+risk[t][py]+Math.abs(v)*.0002;
          int k=idx(y,v);
          if(cost<cb[k]){cb[k]=cost;yb[k]=y;vb[k]=v;mb[k]=ma[j]|(t<CHUNK?fire<<t:0);}
        }
      }
      double[] ct=ca;ca=cb;cb=ct;int[] it=ya;ya=yb;yb=it;it=va;va=vb;vb=it;it=ma;ma=mb;mb=it;
    }
    int best=-1;double cost=INF;
    for(int j=0;j<SIZE;j++)if(ca[j]<cost){cost=ca[j];best=j;}
    if(best<0){commandMask=y0>95*256?31:0;}else commandMask=ma[best];
    commandRemaining=CHUNK;
    return true;
  }
  static boolean input(int policy)throws Exception{
    if(commandRemaining==0)plan(policy);
    boolean on=(commandMask&1)!=0;commandMask>>=1;commandRemaining--;return on;
  }
  static void screenshot(String name)throws Exception{
    Object platform=IMG.getField("platformImage").get(im);
    BufferedImage bi=(BufferedImage)platform.getClass().getMethod("getCanvas").invoke(platform);
    ImageIO.write(bi,"png",new File(name+".png"));
  }
  static boolean attempt(int n,int policy,PrintWriter report,PrintWriter trace)throws Exception{
    start(n);commandRemaining=0;boolean wasCrash=false;int goal=finish.getInt(null),max=0,ticks=0,retries=0,prevLives=5;boolean success=false;
    int expected=n==1?4000:n==2?5000:5500;
    if(goal!=expected)throw new AssertionError("wrong loaded level "+n+" goal "+goal);
    for(ticks=0;ticks<6500;ticks++){
      int m=mode.getInt(null),l=life.getInt(null),x=cam.getInt(null);max=Math.max(x,max);
      if(l<prevLives)retries+=prevLives-l;prevLives=l;
      if(m==2){success=x>=goal;break;}
      if(l<=0||m>=100)break;
      Arrays.fill(held,false);Arrays.fill(edges,false);
      double y=((int[][])nodes.get(actor))[0][1]/256.0,v=vert.getInt(engine)/256.0,desired=-1;
      boolean broken=crash.getBoolean(actor);
      if(broken&&!wasCrash){
        int[] xy=(int[])craft.get(actor);failures.add(new double[]{xy[0],xy[1]});
        trace.println(n+","+policy+","+ticks+",CRASH,"+x+","+y+","+v+",-1,false,"+l+","+points.getInt(null));
        commandRemaining=0;
      }
      if(m==1){edges[1]=true;commandRemaining=0;}
      else if(m==0&&!broken)held[0]=input(policy);
      wasCrash=broken;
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
          boolean ok=false;failures.clear();
          for(int p=0;p<3&&!ok;p++)ok=attempt(n,p,report,trace);
          if(ok)passed++;
        }
      }
      System.out.println("TRAVERSAL_FINISHED passed="+passed+"/"+(last-first+1));
      System.exit(passed==last-first+1?0:2);
    }catch(Throwable t){t.printStackTrace();System.exit(3);}
  }
}
