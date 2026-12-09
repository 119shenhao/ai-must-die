import java.io.*;
import java.lang.reflect.*;
import java.nio.file.*;
import java.util.*;

public final class AudioCoverageProbe {
  static boolean done;
  static Class<?> B,D,K,P;
  static Method method(Class<?> c,String n,Class<?> ret,Class<?>...types)throws Exception{
    for(Method m:c.getDeclaredMethods())if(m.getName().equals(n)&&m.getReturnType()==ret&&Arrays.equals(m.getParameterTypes(),types)&&Modifier.isStatic(m.getModifiers())){m.setAccessible(true);return m;}
    throw new NoSuchMethodException(c.getName()+"."+n);
  }
  static Field field(Class<?> c,String n,Class<?> type)throws Exception{
    for(Field f:c.getDeclaredFields())if(f.getName().equals(n)&&f.getType()==type&&Modifier.isStatic(f.getModifiers())){f.setAccessible(true);return f;}
    throw new NoSuchFieldException(c.getName()+"."+n);
  }
  static void put(String key,int value)throws Exception{method(D,"a",void.class,String.class,int.class).invoke(null,key,value);}
  static boolean play(int slot)throws Exception{return (Boolean)method(B,"a",boolean.class,int.class).invoke(null,slot);}
  static Object current()throws Exception{return field(B,"a",P).get(null);}
  static boolean running()throws Exception{Object x=current();return x!=null&&(Integer)P.getMethod("getState").invoke(x)==400;}
  static void waitIdle(int max)throws Exception{
    long end=System.nanoTime()+max*1000000L;
    while(running()){if(System.nanoTime()>end)throw new AssertionError("player did not finish");Thread.sleep(20);}
  }
  static void check(PrintWriter w,String name,boolean ok)throws Exception{
    w.println(name+","+ok);if(!ok)throw new AssertionError(name);
  }
  static void sample(PrintWriter w,PrintWriter checks,String name,int slot,boolean gate)throws Exception{
    waitIdle(35000);
    Path raw=Files.createTempFile("research-pcm-",".raw");
    Process rec=new ProcessBuilder("parec","--device=research.monitor","--raw","--format=s16le","--rate=16000","--channels=1","--latency-msec=20").redirectOutput(raw.toFile()).redirectError(ProcessBuilder.Redirect.INHERIT).start();
    long start=0,end=0;
    boolean accepted=false;
    try{
      Thread.sleep(350);
      if(!rec.isAlive())throw new AssertionError("monitor stopped");
      start=System.currentTimeMillis();
      accepted=play(slot);
      check(checks,name+"_accepted",accepted&&running());
      if(gate)check(checks,"busy_channel_rejects_other_sound",!play(1));
      waitIdle(35000);
      end=System.currentTimeMillis();
      Thread.sleep(400);
    }finally{
      rec.destroy();if(!rec.waitFor(2,java.util.concurrent.TimeUnit.SECONDS))rec.destroyForcibly().waitFor();
    }
    byte[] pcm=Files.readAllBytes(raw);Files.deleteIfExists(raw);
    int peak=0,blocks=0,nonSilent=0;double sum=0;
    for(int i=0;i+1<pcm.length;i+=2){
      int v=(short)((pcm[i]&255)|((pcm[i+1]&255)<<8));
      peak=Math.max(peak,Math.abs(v));sum+=(double)v*v;blocks++;
      if(blocks==320){if(Math.sqrt(sum/blocks)>20)nonSilent++;sum=0;blocks=0;}
    }
    w.println(name+","+slot+","+start+","+end+","+accepted+","+pcm.length/2+","+peak+","+nonSilent);
    check(checks,name+"_monitor_non_silent",peak>20&&nonSilent>0);
  }
  static void vibration(PrintWriter w)throws Exception{
    Field last=field(K,"a",int.class);Method m=method(K,"a",void.class,int.class,int.class);
    last.setInt(null,1000);put("vibra",1);
    m.invoke(null,100,1008);check(w,"vibration_gap_8_rejected",last.getInt(null)==1000);
    m.invoke(null,100,1009);check(w,"vibration_gap_9_accepted",last.getInt(null)==1009);
    m.invoke(null,100,1017);check(w,"vibration_second_gap_8_rejected",last.getInt(null)==1009);
    put("vibra",0);m.invoke(null,100,1018);check(w,"vibration_disabled_rejected",last.getInt(null)==1009);
    put("vibra",1);m.invoke(null,100,1018);check(w,"vibration_reenabled_accepted",last.getInt(null)==1018);
  }
  public static void run(Object h){
    if(done)return;
    try{
      ClassLoader cl=h.getClass().getClassLoader();Class<?> E=Class.forName("e",false,cl);
      if(field(E,"m",int.class).getInt(null)!=0)return;
      done=true;
      B=Class.forName("b",false,cl);D=Class.forName("d",false,cl);K=Class.forName("k",false,cl);
      P=Class.forName("javax.microedition.media.Player",false,cl);
      try(PrintWriter w=new PrintWriter(new FileWriter("audio-coverage.csv"),true);PrintWriter checks=new PrintWriter(new FileWriter("coverage-checks.csv"),true)){
        w.println("file,slot,start_ms,end_ms,accepted,pcm_samples,peak,non_silent_blocks");
        checks.println("check,passed");
        put("sound",1);
        String[] names={"trap.amr","metal01.amr","splash.amr","smash01.amr","oooaaahh.amr","giggle02.amr","explosion.amr","pling2.amr","Electric.amr"};
        for(int i=0;i<names.length;i++)sample(w,checks,names[i],i,i==6);
        put("sound",0);check(checks,"mute_rejects_request",!play(1)&&!running());
        put("sound",1);
        // Restore original title slot by calling the actual original sound loader.
        check(checks,"original_title_loader",(Boolean)method(B,"a",boolean.class).invoke(null));
        sample(w,checks,"title.mid",0,false);
        vibration(checks);
      }
      System.out.println("AUDIO_COVERAGE_FINISHED");System.exit(0);
    }catch(Throwable t){t.printStackTrace();System.exit(2);}
  }
}
