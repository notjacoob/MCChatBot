package github.notjacobdev.core.util;

import java.util.Arrays;

public class MessageChecker {

    public static String check(String msg) {
        if (msg.contains("@everyone") && !msg.contains("@here")) {
            return msg.replace("@everyone", "(@)everyone");
        }
        else if (msg.contains("@here") && !msg.contains("@everyone")) {
            return msg.replace("@here", "(@)here");
        } else if (msg.contains("@here") && msg.contains("@everyone")) {
            return msg.replace("@everyone", "(@)everyone").replace("@here", "(@)here");
        } else {
            return msg;
        }
    }

}
