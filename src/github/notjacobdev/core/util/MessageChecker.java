package github.notjacobdev.core.util;

import java.util.Arrays;

public class MessageChecker {

    public static String check(String msg) {
        return msg.contains("@everyone") || msg.contains("@here") ? (!msg.contains("@everyone") && msg.contains("@here") ? msg.replace("@here", "(@)here") : (msg.contains("@everyone") && !msg.contains("@here") ? msg.replace("@everyone", "(@)everyone") : msg.replace("@everyone", "(@)everyone").replace("@here", "(@)here"))) : msg;
    }

}
