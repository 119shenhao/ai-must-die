import java.lang.reflect.*;
import java.util.*;
import java.io.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;

public final class FlowProbe extends SpecialProbe {
  static boolean done;
  static Class<?> K,D,J,I,MID,SPR,IMG,GFX;
  static Object engine;
  static PrintWriter log;
  static int width,height;
  static void check(String label, boolean ok)throws Exception{
    log.println(label+","+ok);
    if(!ok)throw new AssertionError(label);
  }
  static void init(Object h)throws Exception{
    H=h.getClass(); ClassLoader cl=H.getClassLoader();
    E=Class.forName("e",false,cl); L=Class.forName("l",false,cl); C=Class.forName("c",false,cl);
    K=Class.forName("k",false,cl); D=Class.forName("d",false,cl); J=Class.forName("j",false,cl); I=Class.forName("i",false,cl);
    MID=Class.forName("FlippysFlyingFrenzy",false,cl); SPR=Class.forName("a",false,cl);
    IMG=Class.forName("javax.microedition.lcdui.Image",false,cl);GFX=Class.forName("javax.microedition.lcdui.Graphics",false,cl);
    actor=h;world=obj(E,"a",L,null);engine=obj(MID,"a",E,null);
    width=get(MID,"a",null);height=get(MID,"b",null);
  }
  static void put(String key,int value)throws Exception{call(D,"a",void.class,null,new Class<?>[]{String.class,int.class},key,value);}
  static int read(String key)throws Exception{return (Integer)call(D,"a",int.class,null,new Class<?>[]{String.class},key);}
  static void save(String key)throws Exception{call(D,"a",void.class,null,new Class<?>[]{String.class},key);}
  static void image(String name,boolean whole)throws Exception{
    Object im=IMG.getMethod("createImage",int.class,int.class).invoke(null,width,height);
    Object g=IMG.getMethod("getGraphics").invoke(im);
    call(whole?E:H,"a",void.class,whole?engine:actor,new Class<?>[]{GFX},g);
    Object platform=IMG.getField("platformImage").get(im);
    BufferedImage bi=(BufferedImage)platform.getClass().getMethod("getCanvas").invoke(platform);
    ImageIO.write(bi,"png",new File(name+".png"));
  }
  static void reset(int ch)throws Exception{
    set(E,"x",null,ch);
    call(K,"a",void.class,null,new Class<?>[]{int.class},1);
    call0(H,"b",null);
    call(L,"a",void.class,null,new Class<?>[]{int.class},1);
    call(H,"a",void.class,actor,new Class<?>[]{int.class,int.class,int.class},25,104,5);
    set(H,"g",actor,-1);set(H,"h",actor,0);
    flag(H,"d",null,false);flag(H,"a",actor,false);flag(H,"b",actor,false);
    set(H,"i",null,0);set(H,"j",null,0);set(H,"l",null,0);set(H,"k",null,5);
    set(E,"m",null,0);flag(E,"b",null,false);flag(E,"e",null,false);
    set(E,"e",null,1000);
  }
  static int rock()throws Exception{
    Object[] list=(Object[])obj(L,"a",Array.newInstance(C,0).getClass(),null);
    for(int i=0;i<list.length;i++)if(list[i]!=null&&field(C,"a",byte.class,false).getByte(list[i])==5)return i;
    throw new IllegalStateException("rock missing");
  }
  static void hit(int idx)throws Exception{call(L,"e",void.class,null,new Class<?>[]{int.class},idx);}
  static void soft()throws Exception{
    boolean[] b=(boolean[])obj(I,"b",boolean[].class,null);
    Arrays.fill(b,false);b[1]=true;call0(E,"m",engine);
  }
  static void characters()throws Exception{
    String baseline=null;
    try(PrintWriter w=new PrintWriter("character-motion.csv")){
      w.println("character,step,node,x_fp,y_fp,vx_fp,vy_fp,gravity_fp,body_w,body_h,craft_w,craft_h");
      for(int ch=0;ch<3;ch++){
        reset(ch);
        StringBuilder sig=new StringBuilder();
        for(int s=0;s<60;s++){
          set(E,"e",null,1000+s);
          call(H,"b",void.class,actor,new Class<?>[]{int.class,int.class,int.class},4,0,(s%20<10?-256:256));
          call0(H,"d",actor);
          int[][] n=(int[][])obj(H,"a",int[][].class,actor);
          int[] vx=(int[])obj(H,"a",int[].class,actor),vy=(int[])obj(H,"b",int[].class,actor);
          Object body=obj(H,"c",C,actor),craft=obj(H,"d",C,actor);
          for(int i=0;i<n.length;i++){
            String row=s+","+i+","+n[i][0]+","+n[i][1]+","+vx[i]+","+vy[i]+","+get(H,"d",actor)+","+get(C,"c",body)+","+get(C,"d",body)+","+get(C,"c",craft)+","+get(C,"d",craft);
            sig.append(row).append("\n");w.println(ch+","+row);
          }
        }
        if(ch==0)baseline=sig.toString();else check("character_"+ch+"_identical_motion",baseline.equals(sig.toString()));
        set(L,"i",null,60*4);
        image("character-"+ch,true);
      }
    }
  }
  static void stages()throws Exception{
    reset(1);int idx=rock();
    int[] targets={0,200,201,700,701,1333,1334,1833,1834,2666,2667,3499,3500};
    int[] expected={0,0,1,1,2,2,3,3,3,3,3,3,3};
    try(PrintWriter w=new PrintWriter(new FileWriter("damage-stages.csv"),true)){
      w.println("damage,stage,special,score,pending");
      for(int i=0;i<targets.length;i++){
        while(get(H,"l",null)<targets[i])hit(idx);
        int stage=get(H,"m",null);boolean special=flag(H,"d",null);
        w.println(get(H,"l",null)+","+stage+","+special+","+get(H,"i",null)+","+get(H,"j",null));
        check("damage_"+targets[i],stage==expected[i]&&special==(targets[i]>=3500));
        if(i==0||i==2||i==4||i==6||i==12)image("damage-"+targets[i],false);
      }
    }
    check("damage_does_not_cost_lives",get(H,"k",null)==5);
  }
  static void progression()throws Exception{
    reset(1);put("levellock1",0);save("levellock1");
    set(E,"c",null,0);set(E,"d",null,0);set(H,"i",null,1234);
    set(H,"l",null,200);set(H,"k",null,3);
    call0(E,"c",null);
    check("normal_completion_mode",get(E,"m",null)==2);
    check("next_level_unlocked",get(E,"c",null)==1&&read("levellock1")==1);
    soft();check("next_level_loading",get(E,"m",null)==200);
    call0(E,"k",engine);
    check("new_level_notice",get(E,"m",null)==3);
    check("damage_reset_score_preserved",get(H,"l",null)==0&&get(H,"i",null)==1234);
    soft();check("two_bonus_lives",get(E,"m",null)==4&&get(H,"k",null)==5);
    soft();check("ready_mode",get(E,"m",null)==5);
    soft();check("gameplay_resumed",get(E,"m",null)==0);
    image("level-2",true);
    // Clear crash and prove pause state prevents logical movement.
    flag(H,"a",actor,false);flag(E,"e",null,false);
    call0(E,"e",null);check("pause_enabled",flag(E,"e",null));
    int[][] nodes=(int[][])obj(H,"a",int[][].class,actor);String pos=Arrays.deepToString(nodes);
    int camera=get(L,"i",null);
    call0(E,"l",engine);check("pause_freezes_motion",pos.equals(Arrays.deepToString(nodes))&&camera==get(L,"i",null));
    // Use same original Fire snapshot as the resume menu.
    boolean[] b=(boolean[])obj(I,"b",boolean[].class,null);Arrays.fill(b,false);b[0]=true;
    call0(E,"m",engine);check("pause_resume",!flag(E,"e",null));
    reset(1);set(E,"c",null,0);set(E,"d",null,1);put("levellock1",0);save("levellock1");
    call0(E,"c",null);check("practice_no_unlock",get(E,"m",null)==2&&get(E,"c",null)==0&&read("levellock1")==0);
    soft();check("practice_returns_menu",get(E,"m",null)==100);
    reset(1);set(E,"c",null,17);set(E,"d",null,0);set(H,"i",null,12345);
    call0(E,"c",null);check("final_completion_state",get(E,"m",null)==110);
    soft();check("final_highscore_entry",get(E,"m",null)==109);
    // Write a disposable test leaderboard record using the real writer.
    Object j=J.getConstructor().newInstance();
    // First process starts with clean RMS.
    call(J,"a",void.class,null,new Class<?>[]{String.class,int.class},"TESTAI",12345);
    check("leaderboard_write",(Boolean)call(J,"a",boolean.class,j,new Class<?>[0]));
    put("levellock1",1);save("levellock1");put("sound",0);save("sound");put("vibra",1);save("vibra");
  }
  public static void restart(Object e){
    if(!Boolean.getBoolean("flow.restart"))return;
    try{
      ClassLoader cl=e.getClass().getClassLoader();D=Class.forName("d",false,cl);J=Class.forName("j",false,cl);
      try(PrintWriter w=new PrintWriter(new FileWriter("restart.csv"),true)){
        java.util.Vector<?> keys=(java.util.Vector<?>)obj(D,"a",java.util.Vector.class,null);
        boolean unlock=keys.contains("levellock1")&&read("levellock1")==1,sound=keys.contains("sound")&&read("sound")==0,vibra=keys.contains("vibra")&&read("vibra")==1;
        String[] names=(String[])obj(J,"a",String[].class,null),scores=(String[])obj(J,"b",String[].class,null);
        boolean rank=names[0].equals("TESTAI")&&scores[0].equals("12345");
        w.println("unlock,"+unlock);w.println("sound,"+sound);w.println("vibration,"+vibra);w.println("leaderboard,"+rank);
        if(!(unlock&&sound&&vibra&&rank))throw new AssertionError("restart persistence");
      }
      System.exit(0);
    }catch(Throwable t){t.printStackTrace();System.exit(3);}
  }
  public static void run(Object h){
    if(done)return;
    try{
      init(h);if(get(E,"m",null)!=0)return;done=true;
      try(PrintWriter w=new PrintWriter(new FileWriter("flow.csv"),true)){
        log=w;
        w.println("check,passed");
        check("logical_screen",width==Integer.getInteger("flow.width")&&height==Integer.getInteger("flow.height"));
        characters();stages();progression();
      }
      System.out.println("FLOW_FIXTURE_FINISHED");System.exit(0);
    }catch(Throwable t){t.printStackTrace();System.exit(2);}
  }
}
