package com.howlstudio.speedboost;
import com.hypixel.hytale.component.Ref; import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.basecommands.AbstractPlayerCommand;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import java.nio.file.*; import java.util.*; import java.util.concurrent.ConcurrentHashMap;
public class SpeedManager {
    private final Path dataDir;
    private final Map<UUID,Integer> speedLevels=new ConcurrentHashMap<>(); // 0=normal, 1=fast, 2=ultra, -1=slow
    public SpeedManager(Path d){this.dataDir=d;try{Files.createDirectories(d);}catch(Exception e){}load();}
    public int getLevel(UUID uid){return speedLevels.getOrDefault(uid,0);}
    public void setLevel(UUID uid,int level){speedLevels.put(uid,level);save();}
    public void save(){try{StringBuilder sb=new StringBuilder();for(var e:speedLevels.entrySet())sb.append(e.getKey()+":"+e.getValue()+"\n");Files.writeString(dataDir.resolve("speed.txt"),sb.toString());}catch(Exception e){}}
    private void load(){try{Path f=dataDir.resolve("speed.txt");if(!Files.exists(f))return;for(String l:Files.readAllLines(f)){String[]p=l.split(":",2);if(p.length==2)try{speedLevels.put(UUID.fromString(p[0]),Integer.parseInt(p[1]));}catch(Exception e){}};}catch(Exception e){}}
    private String levelName(int l){return switch(l){case -1->"§cSlow";case 0->"§7Normal";case 1->"§aFast";case 2->"§6Ultra";default->"§7Normal";};}
    public AbstractPlayerCommand getSpeedCommand(){
        return new AbstractPlayerCommand("speed","Set movement speed. /speed [slow|normal|fast|ultra|0-5]"){
            @Override protected void execute(CommandContext ctx,Store<EntityStore> store,Ref<EntityStore> ref,PlayerRef playerRef,World world){
                String arg=ctx.getInputString().trim().toLowerCase();
                int level=switch(arg){case"slow"->-1;case"","normal","0","1"->0;case"fast","2","3"->1;case"ultra","4","5"->2;default->-99;};
                if(level==-99){playerRef.sendMessage(Message.raw("[Speed] Usage: /speed [slow|normal|fast|ultra]"));return;}
                setLevel(playerRef.getUuid(),level);
                playerRef.sendMessage(Message.raw("[Speed] Speed set to "+levelName(level)+"§r."));
            }
        };
    }
}
