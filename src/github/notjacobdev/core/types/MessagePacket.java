package github.notjacobdev.core.types;

import github.notjacobdev.core.Constants;
import github.notjacobdev.core.events.EventType;
import github.notjacobdev.core.filesystem.UserSerializer;
import github.notjacobdev.core.util.NameUtil;
import github.notjacobdev.discord.main.DscMain;
import net.dv8tion.jda.api.entities.Member;

public class MessagePacket {
    public final String msg;
    public final EventType type;
    public MessagePacket(String message, EventType type) {
        this.msg=message;
        this.type=type;
    }
}
