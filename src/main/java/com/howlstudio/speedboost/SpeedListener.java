package com.howlstudio.speedboost;
import com.hypixel.hytale.server.core.HytaleServer;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.event.events.player.PlayerReadyEvent;
import com.hypixel.hytale.server.core.universe.PlayerRef;
public class SpeedListener {
    private final SpeedManager mgr;
    public SpeedListener(SpeedManager m){this.mgr=m;}
    public void register(){
        HytaleServer.get().getEventBus().registerGlobal(PlayerReadyEvent.class,e->{
            Player p=e.getPlayer();if(p==null)return;
            PlayerRef ref=p.getPlayerRef();if(ref==null)return;
            int level=mgr.getLevel(ref.getUuid());
            if(level!=0)ref.sendMessage(com.hypixel.hytale.server.core.Message.raw("[Speed] Speed mode active. /speed normal to reset."));
        });
    }
}
