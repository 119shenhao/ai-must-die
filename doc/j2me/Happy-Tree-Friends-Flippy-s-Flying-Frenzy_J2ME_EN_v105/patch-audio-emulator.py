#!/usr/bin/env python3
"""Temporary FreeJ2ME audio adapter, for research only. The game JAR is untouched."""
from pathlib import Path
import sys
root=Path(sys.argv[1])
p=root/'src/org/recompile/mobile/PlatformPlayer.java'
s=p.read_text()
needle='player = new midiPlayer(stream);'
assert s.count(needle)==1
s=s.replace(needle,'player = new researchAudioPlayer(stream, true);',1)
needle='else if(type.equalsIgnoreCase("audio/x-wav") || type.equalsIgnoreCase("audio/wav"))'
assert needle in s
s=s.replace(needle,'else if(type.equalsIgnoreCase("audio/AMR")) { player = new researchAudioPlayer(stream, false); }\n\t\t\t'+needle,1)
needle='private class midiPlayer extends audioplayer'
assert needle in s
s=s.replace(needle, r'''private class researchAudioPlayer extends audioplayer
    {
        private java.io.File wav;
        private Process process;
        private String id = "";
        private long started;
        private boolean endLogged;
        private void event(String kind, String extra) {
            System.out.println("RESEARCH_AUDIO,"+System.currentTimeMillis()+","+kind+","+id+","+contentType+","+extra);
        }
        private void command(String... args) throws Exception {
            Process p = new ProcessBuilder(args).redirectErrorStream(true).redirectOutput(ProcessBuilder.Redirect.INHERIT).start();
            if(p.waitFor()!=0) throw new java.io.IOException("decoder failed");
        }
        researchAudioPlayer(InputStream stream, boolean midi) {
            try {
                java.io.ByteArrayOutputStream data=new java.io.ByteArrayOutputStream();
                byte[] buf=new byte[4096]; int n;
                while((n=stream.read(buf))!=-1) data.write(buf,0,n);
                byte[] raw=data.toByteArray();
                StringBuilder hex=new StringBuilder();
                for(byte v:java.security.MessageDigest.getInstance("SHA-256").digest(raw)) hex.append(String.format("%02x",v&255));
                id=hex.toString();
                java.io.File src=java.io.File.createTempFile("j2me-original-",midi?".mid":".amr");
                src.deleteOnExit(); java.nio.file.Files.write(src.toPath(),raw);
                wav=java.io.File.createTempFile("j2me-pcm-",".wav"); wav.deleteOnExit();
                if(midi) {
                    java.io.File tmp=java.io.File.createTempFile("j2me-midi-",".wav");tmp.deleteOnExit();
                    command("timidity",src.getAbsolutePath(),"-Ow","-o",tmp.getAbsolutePath());
                    command("ffmpeg","-v","error","-y","-i",tmp.getAbsolutePath(),"-ac","1","-ar","16000","-c:a","pcm_s16le",wav.getAbsolutePath());
                } else command("ffmpeg","-v","error","-y","-i",src.getAbsolutePath(),"-ac","1","-ar","16000","-c:a","pcm_s16le",wav.getAbsolutePath());
                state=Player.PREFETCHED;event("load",Long.toString(wav.length()));
            } catch(Exception e) {event("error",e.toString());wav=null;}
        }
        public void start() {
            if(wav==null||isRunning())return;
            try {
                process=new ProcessBuilder("paplay","--device=research","--latency-msec=20",wav.getAbsolutePath()).redirectErrorStream(true).redirectOutput(ProcessBuilder.Redirect.INHERIT).start();
                started=System.currentTimeMillis();endLogged=false;state=Player.STARTED;event("start","");
                notifyListeners(PlayerListener.STARTED,0L);
            }catch(Exception e){event("error",e.toString());}
        }
        public boolean isRunning() {
            if(process==null)return false;
            if(process.isAlive())return true;
            if(!endLogged){endLogged=true;event("end",Integer.toString(process.exitValue()));}
            return false;
        }
        public void stop(){
            if(isRunning()){process.destroy();event("stop","");}
            process=null;state=Player.PREFETCHED;
        }
        public void deallocate(){stop();if(wav!=null)wav.delete();}
        public long getMediaTime(){return started==0?0:(System.currentTimeMillis()-started)*1000;}
    }

    '''+needle,1)
p.write_text(s)
