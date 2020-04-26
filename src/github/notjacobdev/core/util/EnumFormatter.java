package github.notjacobdev.core.util;

import github.notjacobdev.core.events.TransferType;

public class EnumFormatter {
    //pfx: prefix (eg [DISCORD])
    //emj: emoji (eg :joy:)
    //dsp: displayname (eg [notjacob#4249] dripswag
    //msg: message (eg hi guys im)
    public void format(String pattern, TransferType tr, String prefix, String emoji, String displayname, String msg) {
        String[] fin = new String[]{};
        String[] nodes = pattern.split(" ");
        for (String s : nodes) {
           if (s.startsWith("$")) {
               if (s.equals("${pfx}") && prefix != null) {
                    fin[fin.length + 1] = prefix;
               } else if (s.equals("${emj}") && emoji != null) {
                   fin[fin.length + 1] = emoji;
               } else if (s.equals("${dsp}") && displayname != null) {
                   fin[fin.length + 1] = displayname;
               } else if (s.equals("${msg}") && msg != null) {
                   fin[fin.length + 1] = msg;
               }
           } else if (s.startsWith("*") && s.endsWith("*")) {
               if (s.equals("*bold*")) {
                   if (tr == TransferType.D2M) {
                       fin[fin.length + 1] = "**" + fin[fin.length + 1] + "**";
                   } else {
                       fin[fin.length + 1] = "&l" + fin[fin.length + 1];
                   }
               }
           }
        } //TODO
    }
}
