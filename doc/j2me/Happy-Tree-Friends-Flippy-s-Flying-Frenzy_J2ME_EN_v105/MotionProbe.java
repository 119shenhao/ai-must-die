import java.lang.instrument.*;
import java.security.ProtectionDomain;
import java.lang.reflect.*;
import java.io.*;
import jdk.internal.org.objectweb.asm.*;

public final class MotionProbe {
  private static PrintWriter out,events,obstacles;
  private static ClassLoader gameLoader;
  private static Field objects,combo,pending,obsType,obsX,obsY,obsW,obsH,obsCX,obsCY,obsCW,obsCH,obsShape,eventStep,eventMode,eventScore,eventDamage,eventLives,eventCamera;
  private static boolean eventFailed,layoutFailed;
  private static int lastLayout=-10000;
  private static Field nodes,vx,vy,gravity,step,mode,pause,keys,camera,score,damage,lives,body,craft,controller,vertical,crash;
  private static boolean failed;
  private static long start;
  public static void premain(String path, Instrumentation inst) throws Exception {
    out=new PrintWriter(new FileWriter(path),true);
    events=new PrintWriter(new FileWriter(new File(new File(path).getAbsoluteFile().getParentFile(),"hits.csv")),true);
    obstacles=new PrintWriter(new FileWriter(new File(new File(path).getAbsoluteFile().getParentFile(),"obstacles.csv")),true);
    events.println("elapsed_ms,step,phase,index,type,x,y,combo,pending,score,damage,lives,mode,camera");
    obstacles.println("step,index,type,x,y,w,h,cx,cy,cw,ch,shape");
    start=System.nanoTime();
    out.println("elapsed_ms,step,mode,paused,fire,camera_x,vertical_fp,gravity_fp,score,damage,lives,crash,craft_x,craft_y,body_x,body_y,node,x_fp,y_fp,vx_fp,vy_fp");
    inst.addTransformer(new ClassFileTransformer() {
      public byte[] transform(ClassLoader loader,String name,Class<?> cls,ProtectionDomain domain,byte[] bytes) {
        if (!"h".equals(name) && !"l".equals(name)) return null;
        gameLoader=loader;
        final boolean world="l".equals(name);
        ClassReader cr=new ClassReader(bytes);
        ClassWriter cw=new ClassWriter(cr,ClassWriter.COMPUTE_MAXS);
        cr.accept(new ClassVisitor(Opcodes.ASM8,cw) {
          public MethodVisitor visitMethod(int access,String n,String desc,String sig,String[] ex) {
            MethodVisitor mv=super.visitMethod(access,n,desc,sig,ex);
            if (world ? !(n.equals("e") && desc.equals("(I)V") && (access & Opcodes.ACC_STATIC)!=0) : !(n.equals("d") && desc.equals("()V"))) return mv;
            return new MethodVisitor(Opcodes.ASM8,mv) {
              public void visitCode() {
                super.visitCode();
                if(world) { super.visitVarInsn(Opcodes.ILOAD,0); super.visitInsn(Opcodes.ICONST_0); super.visitMethodInsn(Opcodes.INVOKESTATIC,"MotionProbe","hit","(II)V",false); }
              }
              public void visitInsn(int op) {
                if(op==Opcodes.RETURN) {
                  if(world) { super.visitVarInsn(Opcodes.ILOAD,0); super.visitInsn(Opcodes.ICONST_1); super.visitMethodInsn(Opcodes.INVOKESTATIC,"MotionProbe","hit","(II)V",false); }
                  else { super.visitVarInsn(Opcodes.ALOAD,0); super.visitMethodInsn(Opcodes.INVOKESTATIC,"MotionProbe","capture","(Ljava/lang/Object;)V",false); }
                }
                super.visitInsn(op);
              }
            };
          }
        },0);
        System.err.println("MotionProbe: instrumented "+name+" in memory");
        return cw.toByteArray();
      }
    });
  }
  private static Field field(Class<?> c,String n,Class<?> t,boolean stat) throws Exception {
    for(Field f:c.getDeclaredFields()) if(f.getName().equals(n)&&f.getType()==t&&Modifier.isStatic(f.getModifiers())==stat) {f.setAccessible(true);return f;}
    throw new NoSuchFieldException(c.getName()+"."+n+":"+t);
  }
  private static void eventFields() throws Exception {
    if(eventCamera!=null)return;
    Class<?> lc=Class.forName("l",false,gameLoader), cc=Class.forName("c",false,gameLoader), hc=Class.forName("h",false,gameLoader), ec=Class.forName("e",false,gameLoader);
    objects=field(lc,"a",Array.newInstance(cc,0).getClass(),true);
    combo=field(lc,"J",int.class,true);pending=field(hc,"j",int.class,true);
    obsType=field(cc,"a",byte.class,false);obsX=field(cc,"a",int.class,false);obsY=field(cc,"b",int.class,false);obsW=field(cc,"c",int.class,false);obsH=field(cc,"d",int.class,false);
    obsCX=field(cc,"e",int.class,false);obsCY=field(cc,"f",int.class,false);obsCW=field(cc,"i",int.class,false);obsCH=field(cc,"j",int.class,false);obsShape=field(cc,"b",byte.class,false);
    eventStep=field(ec,"e",int.class,true);eventMode=field(ec,"m",int.class,true);eventScore=field(hc,"i",int.class,true);eventDamage=field(hc,"l",int.class,true);eventLives=field(hc,"k",int.class,true);eventCamera=field(lc,"i",int.class,true);
  }
  public static void hit(int index,int phase) {
    if(eventFailed)return;
    try {
      eventFields();
      Object[] a=(Object[])objects.get(null);if(a==null||index<0||index>=a.length||a[index]==null)return;
      Object o=a[index];
      events.println(((System.nanoTime()-start)/1000000)+","+eventStep.getInt(null)+","+phase+","+index+","+obsType.getByte(o)+","+obsX.getInt(o)+","+obsY.getInt(o)+","+combo.getInt(null)+","+pending.getInt(null)+","+eventScore.getInt(null)+","+eventDamage.getInt(null)+","+eventLives.getInt(null)+","+eventMode.getInt(null)+","+eventCamera.getInt(null));
    } catch(Throwable t){eventFailed=true;System.err.println("MotionProbe hit failed");t.printStackTrace();}
  }
  private static void layout() {
    if(layoutFailed)return;
    try {
      eventFields();int s=eventStep.getInt(null);if(s-lastLayout<15&&s>=lastLayout)return;
      lastLayout=s;
      Object[] a=(Object[])objects.get(null);if(a==null)return;
      for(int i=0;i<a.length;i++){Object o=a[i];if(o!=null)obstacles.println(s+","+i+","+obsType.getByte(o)+","+obsX.getInt(o)+","+obsY.getInt(o)+","+obsW.getInt(o)+","+obsH.getInt(o)+","+obsCX.getInt(o)+","+obsCY.getInt(o)+","+obsCW.getInt(o)+","+obsCH.getInt(o)+","+obsShape.getByte(o));}
    } catch(Throwable t){layoutFailed=true;System.err.println("MotionProbe layout failed");t.printStackTrace();}
  }
  public static void capture(Object h) {
    if(failed)return;
    try {
      if(nodes==null) {
        Class<?> hc=h.getClass(); ClassLoader cl=hc.getClassLoader();
        Class<?> ec=Class.forName("e",false,cl),ic=Class.forName("i",false,cl),lc=Class.forName("l",false,cl),mid=Class.forName("FlippysFlyingFrenzy",false,cl);
        nodes=field(hc,"a",int[][].class,false);vx=field(hc,"a",int[].class,false);vy=field(hc,"b",int[].class,false);
        gravity=field(hc,"d",int.class,false);body=field(hc,"d",int[].class,false);craft=field(hc,"e",int[].class,false);
        crash=field(hc,"a",boolean.class,false);score=field(hc,"i",int.class,true);damage=field(hc,"l",int.class,true);lives=field(hc,"k",int.class,true);
        step=field(ec,"e",int.class,true);mode=field(ec,"m",int.class,true);pause=field(ec,"e",boolean.class,true);keys=field(ic,"a",boolean[].class,true);camera=field(lc,"i",int.class,true);
        controller=field(mid,"a",ec,true);vertical=field(ec,"h",int.class,false);
      }
      int[][] p=(int[][])nodes.get(h);int[] u=(int[])vx.get(h),v=(int[])vy.get(h),b=(int[])body.get(h),c=(int[])craft.get(h);
      Object e=controller.get(null);if(p==null||e==null||b==null||c==null)return;
      String prefix=((System.nanoTime()-start)/1000000)+","+step.getInt(null)+","+mode.getInt(null)+","+(pause.getBoolean(null)?1:0)+","+(((boolean[])keys.get(null))[0]?1:0)+","+camera.getInt(null)+","+vertical.getInt(e)+","+gravity.getInt(h)+","+score.getInt(null)+","+damage.getInt(null)+","+lives.getInt(null)+","+(crash.getBoolean(h)?1:0)+","+c[0]+","+c[1]+","+b[0]+","+b[1];
      for(int k=0;k<p.length;k++)out.println(prefix+","+k+","+p[k][0]+","+p[k][1]+","+u[k]+","+v[k]);
      if(mode.getInt(null)==0)layout();
    } catch(Throwable t) {failed=true;t.printStackTrace();}
  }
}
