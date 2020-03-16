package github.notjacobdev.core.types;

public class DiscordVerification {

    private final String nameWithTag;
    private final String tag;
    private final String name;
    private final String id;
    private final String rawserial;
    public DiscordVerification(String serial) {
        nameWithTag = serial.split("&")[1];
        tag = serial.split("&")[1].split("#")[1];
        name = serial.split("&")[1].split("#")[0];
        id = serial.split("&")[0];
        rawserial = serial;
    }
    public String getNameWithTag() {
        return nameWithTag;
    }
    public String getTag() {
        return tag;
    }
    public String getName() {
        return name;
    }
    public String getId() {
        return id;
    }
    public String getSerialized() {
        return rawserial;
    }

}
