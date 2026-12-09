import java.lang.instrument.*;
import java.security.ProtectionDomain;
import java.lang.reflect.*;
import java.io.*;
import jdk.internal.org.objectweb.asm.*;

public final class MotionProbe {
  private static PrintWriter out;
  private static Field nodes,vx,vy,gravity,step,mode,pause,keys,camera,score,damage,lives,body,craft,controller,vertical,crash;
  private static boolean failed;
  private static long start;
  public static void premain(String path, Instrumentation inst) throws Exception {
    out=new PrintWriter(new FileWriter(path),true);
    start=System.nanoTime();
    out.println("elapsed_ms,step,mode,paused,fire,camera_x,vertical_fp,gravity_fp,score,damage,lives,crash,craft_x,craft_y,body_x,body_y,node,x_fp,y_fp,vx_fp,vy_fp");
    inst.addTransformer(new ClassFileTransformer() {
      public byte[] transform(ClassLoader loader,String name,Class<?> cls,ProtectionDomain domain,byte[] bytes) {
        if (!"h".equals(name)) return null;
        ClassReader cr=new ClassReader(bytes);
        ClassWriter cw=new ClassWriter(cr,ClassWriter.COMPUTE_MAXS);
        cr.accept(new ClassVisitor(Opcodes.ASM8,cw) {
          public MethodVisitor visitMethod(int access,String n,String desc,String sig,String[] ex) {
            MethodVisitor mv=super.visitMethod(access,n,desc,sig,ex);
            if (!n.equals("d") || !desc.equals("()V")) return mv;
            return new MethodVisitor(Opcodes.ASM8,mv) {
              public void visitInsn(int op) {
                if(op==Opcodes.RETURN) {
                  super.visitVarInsn(Opcodes.ALOAD,0);
                  super.visitMethodInsn(Opcodes.INVOKESTATIC,"MotionProbe","capture","(Ljava/lang/Object;)V",false);
                }
                super.visitInsn(op);
              }
            };
          }
        },0);
        System.err.println("MotionProbe: instrumented h.d() in memory");
        return cw.toByteArray();
      }
    });
  }
  private static Field field(Class<?> c,String n,Class<?> t,boolean stat) throws Exception {
    for(Field f:c.getDeclaredFields()) if(f.getName().equals(n)&&f.getType()==t&&Modifier.isStatic(f.getModifiers())==stat) {f.setAccessible(true);return f;}
    throw new NoSuchFieldException(c.getName()+"."+n+":"+t);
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
    } catch(Throwable t) {failed=true;t.printStackTrace();}
  }
}
