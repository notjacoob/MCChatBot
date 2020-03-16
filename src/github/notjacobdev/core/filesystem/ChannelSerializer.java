package github.notjacobdev.core.filesystem;

import net.dv8tion.jda.api.entities.MessageChannel;

public class ChannelSerializer {

   public static String serialize(MessageChannel ch) {
       return "UID:" + ch.getId() + "&NAME:" + ch.getName();
   }

}
