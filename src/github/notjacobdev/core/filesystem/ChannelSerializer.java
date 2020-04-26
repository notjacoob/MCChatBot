package github.notjacobdev.core.filesystem;

import net.dv8tion.jda.api.entities.MessageChannel;

public final class ChannelSerializer {

    private ChannelSerializer() {
        throw new UnsupportedOperationException();
    }

   public static String serialize(MessageChannel ch) {
       return "UID:" + ch.getId() + "&NAME:" + ch.getName();
   }

}
