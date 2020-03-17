package github.notjacobdev.core.filesystem;

import net.dv8tion.jda.api.entities.Member;

public class UserSerializer {

    public static String serialize(Member m) {
        return m.getId() + "&" + m.getUser().getAsTag();
    }


}
