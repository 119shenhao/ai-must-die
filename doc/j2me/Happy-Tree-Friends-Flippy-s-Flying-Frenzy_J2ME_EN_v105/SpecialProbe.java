import java.lang.reflect.*;
import java.io.*;
import java.util.*;

public final class SpecialProbe {
  static boolean ran;
  static Class<?> E,L,H,C;
  static Object world,actor;
  static Field field(Class<?> c,String n,Class<?> t,boolean stat)throws Exception{
    for(Field f:c.getDeclaredFields())if(f.getName().equals(n)&&f.getType()==t&&Modifier.isStatic(f.getModifiers())==stat){f.setAccessible(true);return f;}
    throw new NoSuchFieldException(c.getName()+"."+n+":"+t);
  }
  static int get(Class<?> c,String n,Object o)throws Exception{return field(c,n,int.class,o==null).getInt(o);}
  static void set(Class<?> c,String n,Object o,int v)throws Exception{field(c,n,int.class,o==null).setInt(o,v);}
  static boolean flag(Class<?> c,String n,Object o)throws Exception{return field(c,n,boolean.class,o==null).getBoolean(o);}
  static void flag(Class<?> c,String n,Object o,boolean v)throws Exception{field(c,n,boolean.class,o==null).setBoolean(o,v);}
  static Object obj(Class<?> c,String n,Class<?> t,Object o)throws Exception{return field(c,n,t,o==null).get(o);}
  static Object call(Class<?> c,String n,Class<?> ret,Object o,Class<?>[] types,Object...args)throws Exception{
    for(Method m:c.getDeclaredMethods())if(m.getName().equals(n)&&m.getReturnType()==ret&&Arrays.equals(m.getParameterTypes(),types)&&Modifier.isStatic(m.getModifiers())==(o==null)){m.setAccessible(true);return m.invoke(o,args);}
    throw new NoSuchMethodException(c.getName()+"."+n);
  }
  static void call0(Class<?> c,String n,Object o)throws Exception{call(c,n,void.class,o,new Class<?>[0]);}
  static void rect(Object c,int x,int y)throws Exception{
    set(C,"a",c,x-get(C,"c",c)/2);set(C,"b",c,y-get(C,"d",c)/2);
  }
  static void place(boolean body,int x,int y)throws Exception{
    int[] b=(int[])obj(H,"d",int[].class,actor),a=(int[])obj(H,"e",int[].class,actor);
    b[0]=body?x:x-500;b[1]=body?y:-500;
    a[0]=body?x-500:x;a[1]=body?-500:y;
    rect(obj(H,"c",C,actor),b[0],b[1]);rect(obj(H,"d",C,actor),a[0],a[1]);
  }
  static int[] point(Object o,boolean body)throws Exception{
    int shape=field(C,"b",byte.class,false).getByte(o);
    int x=get(C,"e",o),y=get(C,"f",o);
    if(shape==1){x+=get(C,"i",o)/2;y+=get(C,"j",o)/2;}
    if(shape==2){
      int x1=get(C,"a",o),y1=get(C,"b",o),x2=get(C,"k",o),y2=get(C,"l",o);
      int mx=(x1+x2)/2,my=(y1+y2)/2;
      for(int dy=-12;dy<=12;dy++)for(int dx=-12;dx<=12;dx++){
        place(body,mx+dx,my+dy);
        if((Boolean)call(L,"a",boolean.class,world,new Class<?>[]{long.class,long.class,C,int.class,boolean.class},(long)(mx+dx),(long)(my+dy),o,body?10:get(H,"f",actor),body))return new int[]{mx+dx,my+dy};
      }
      return new int[]{mx,my};
    }
    return new int[]{x,y};
  }
  static void touch(Object o,boolean body)throws Exception{int[] q=point(o,body);place(body,q[0],q[1]);call0(L,"g",world);}
  static int particleCount()throws Exception{
    int n=0;for(String name:new String[]{"b","c"})for(int[] row:(int[][])obj(L,name,int[][].class,null))if(row[9]!=0)n++;return n;
  }
  static void fixture(int type,int level,boolean body,PrintWriter w)throws Exception{
    call(L,"a",void.class,null,new Class<?>[]{int.class},level);
    call(H,"a",void.class,actor,new Class<?>[]{int.class,int.class,int.class},25,104,5);
    flag(H,"a",actor,false);flag(H,"b",actor,false);flag(H,"d",null,false);set(H,"g",actor,-1);set(H,"h",actor,0);
    set(H,"i",null,0);set(H,"j",null,0);set(H,"l",null,0);set(H,"k",null,5);set(H,"m",null,0);
    set(E,"m",null,0);set(E,"e",null,1000);flag(E,"b",null,false);
    flag(L,"a",null,false);
    Object[] list=(Object[])obj(L,"a",Array.newInstance(C,0).getClass(),null);
    int idx=-1;for(int i=0;i<list.length;i++)if(list[i]!=null&&field(C,"a",byte.class,false).getByte(list[i])==type){idx=i;break;}
    if(idx<0)throw new IllegalStateException("missing reference obstacle");
    Object o=list[idx];set(L,"x",null,idx);set(L,"y",null,1);
    Object view=obj(L,"a",C,null);
    set(C,"a",view,-10000);set(C,"b",view,-10000);set(C,"c",view,20000);set(C,"d",view,20000);
    set(L,"i",null,get(C,"a",o)-60);
    int shape=field(C,"b",byte.class,false).getByte(o),x=get(C,"a",o),y=get(C,"b",o);
    int particles0=particleCount();
    touch(o,body);
    int firstDamage=get(H,"l",null),firstPending=get(H,"j",null),firstCrash=flag(H,"a",actor)?1:0;
    int firstTriggered=flag(C,"c",o)?1:0,firstShape=field(C,"b",byte.class,false).getByte(o),firstTimer=get(C,"n",o);
    int firstParticles=particleCount()-particles0;
    if(body&&type==7){
      for(int t=1;t<=90;t++){set(E,"e",null,1000+t);call0(L,"f",world);touch(o,true);if(get(H,"l",null)>0)break;}
    }else if(body&&type==14){
      set(E,"e",null,1001);touch(o,true);
    }else if(body&&type==19){
      for(int t=1;t<=140;t++){
        set(E,"e",null,1000+t);
        // Advance only the test craft coordinate. The original follow/score update executes.
        place(false,x+4*t,y-60);
        int[] a=(int[])obj(H,"e",int[].class,actor);a[1]=y-60;
        call0(L,"b",world);
      }
    }else if(type==4||type==13||type==16||type==11){
      for(int t=1;t<=8;t++){set(E,"e",null,1000+t);call0(L,"f",world);}
    }
    w.println(type+","+level+","+(body?"body":"craft")+","+shape+","+firstDamage+","+firstPending+","+firstCrash+","+firstTriggered+","+firstShape+","+firstTimer+","+firstParticles+","+get(H,"l",null)+","+get(H,"j",null)+","+get(H,"i",null)+","+(flag(H,"a",actor)?1:0)+","+(flag(C,"a",o)?1:0)+","+(flag(C,"c",o)?1:0)+","+(get(C,"a",o)-x)+","+(get(C,"b",o)-y)+","+field(C,"b",byte.class,false).getByte(o)+","+(flag(L,"f",null)?1:0)+",ok");
  }
  public static void run(Object h){
    if(ran)return;
    try {
      H=h.getClass();ClassLoader loader=H.getClassLoader();
      E=Class.forName("e",false,loader);if(get(E,"m",null)!=0)return;
      ran=true;L=Class.forName("l",false,loader);C=Class.forName("c",false,loader);
      actor=h;world=obj(E,"a",L,null);
      int[] levels={0,8,10,1,11,1,1,9,17,5,3,4,16,2,13,6,15,14,1,18,12,7};
      int errors=0;
      try(PrintWriter w=new PrintWriter(new FileWriter("special.csv"),true)){
        w.println("type,level,actor,shape,first_damage,first_pending,first_crash,first_triggered,first_shape,first_timer,first_particles,final_damage,final_pending,final_score,final_crash,object_active,object_triggered,dx,dy,final_shape,follow,status");
        for(int id=1;id<=21;id++)for(boolean body:new boolean[]{true,false}){
          try{fixture(id,levels[id],body,w);}
          catch(Throwable t){errors++;t.printStackTrace();w.println(id+","+levels[id]+","+(body?"body":"craft")+",,,,,,,,,,,,,,,,,,error");}
        }
      }
      System.out.println("SPECIAL_FIXTURE_FINISHED errors="+errors);
      System.exit(errors==0?0:2);
    }catch(Throwable t){t.printStackTrace();System.exit(3);}
  }
}
