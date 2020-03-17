package github.notjacobdev.core.util;

import java.util.Arrays;

public class MessageChecker {

    public static String check(String msg) {
        return msg.replace("@everyone", "(@)everyone").replace("@here", "(@)here");
    }

}
