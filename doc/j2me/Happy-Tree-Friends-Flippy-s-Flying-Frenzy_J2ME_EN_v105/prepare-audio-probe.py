#!/usr/bin/env python3
"""Create an instrumented temporary copy of the previously validated MotionProbe."""
from pathlib import Path
import sys
p=Path(sys.argv[1]);s=p.read_text()
def change(a,b):
    global s
    assert a in s,a
    s=s.replace(a,b,1)
change('private static PrintWriter out,events,obstacles;','private static PrintWriter out,events,obstacles,audio,frames;')
change('start=System.nanoTime();','''audio=new PrintWriter(new FileWriter("audio-requests.csv"),true);
    frames=new PrintWriter(new FileWriter("render-timing.csv"),true);
    audio.println("epoch_ms,elapsed_ms,step,slot,phase,accepted");
    frames.println("epoch_ms,elapsed_ms,step,mode");
    start=System.nanoTime();''')
change('if (!"h".equals(name) && !"l".equals(name)) return null;', 'if (!"h".equals(name) && !"l".equals(name) && !"b".equals(name) && !"e".equals(name) && !"k".equals(name)) return null;')
change('final boolean world="l".equals(name);','final boolean world="l".equals(name), sound="b".equals(name), render="e".equals(name), vibration="k".equals(name);')
change('if (world ? !(n.equals("e")', '''if(sound && n.equals("a") && desc.equals("(I)Z") && (access & Opcodes.ACC_STATIC)!=0) return new MethodVisitor(Opcodes.ASM8,mv) {
              public void visitCode(){super.visitCode();super.visitVarInsn(Opcodes.ILOAD,0);super.visitMethodInsn(Opcodes.INVOKESTATIC,"MotionProbe","soundRequest","(I)V",false);}
              public void visitInsn(int op){if(op==Opcodes.IRETURN){super.visitInsn(Opcodes.DUP);super.visitVarInsn(Opcodes.ILOAD,0);super.visitMethodInsn(Opcodes.INVOKESTATIC,"MotionProbe","soundResult","(ZI)V",false);}super.visitInsn(op);}
            };
            if(render && n.equals("a") && desc.equals("(Ljavax/microedition/lcdui/Graphics;)V") && (access & Opcodes.ACC_STATIC)==0) return new MethodVisitor(Opcodes.ASM8,mv) {
              public void visitInsn(int op){if(op==Opcodes.RETURN)super.visitMethodInsn(Opcodes.INVOKESTATIC,"MotionProbe","rendered","()V",false);super.visitInsn(op);}
            };
            if(vibration && n.equals("a") && desc.equals("(II)V") && (access & Opcodes.ACC_STATIC)!=0) return new MethodVisitor(Opcodes.ASM8,mv) {
              public void visitCode(){super.visitCode();super.visitVarInsn(Opcodes.ILOAD,0);super.visitVarInsn(Opcodes.ILOAD,1);super.visitMethodInsn(Opcodes.INVOKESTATIC,"MotionProbe","vibration","(II)V",false);}
            };
            if(sound||render||vibration)return mv;
            if (world ? !(n.equals("e")''')
change('  private static Field field(','''  public static void soundRequest(int slot){soundRow(slot,"request","");}
  public static void soundResult(boolean ok,int slot){soundRow(slot,"return",Boolean.toString(ok));}
  private static void soundRow(int slot,String phase,String ok){
    try{int s=eventStep==null?-1:eventStep.getInt(null);audio.println(System.currentTimeMillis()+","+((System.nanoTime()-start)/1000000)+","+s+","+slot+","+phase+","+ok);}catch(Throwable t){}
  }
  public static void vibration(int duration,int s){
    audio.println(System.currentTimeMillis()+","+((System.nanoTime()-start)/1000000)+","+s+","+duration+",vibration_request,");
  }
  public static void rendered(){
    try{if(eventStep!=null)frames.println(System.currentTimeMillis()+","+((System.nanoTime()-start)/1000000)+","+eventStep.getInt(null)+","+eventMode.getInt(null));}catch(Throwable t){}
  }
  private static Field field(''')
p.write_text(s)
