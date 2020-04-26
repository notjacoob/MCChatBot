package github.notjacobdev.core.events;

public enum EventType {
    PLAYERDEATH(TransferType.M2D, ":skull:"),
    MCMESSAGE(TransferType.M2D, ":speech_left:"),
    PLAYERJOIN(TransferType.M2D, ":heavy_plus_sign:"),
    PLAYERLEAVE(TransferType.M2D, ":heavy_minus_sign:"),
    SERVERSTART(TransferType.M2D, ":white_check_mark:"),
    SERVERSTOP(TransferType.M2D, ":negative_squared_check_mark:"),
    PLAYERACHIEVE(TransferType.M2D, ":trophy:"),
    DISCORDMESSAGE(TransferType.D2M, "");
    public final TransferType transferType;
    public final String emote;
    public static final String pattern = "*blue* *bold* ${pfx} ${emj} ${dsp}: ${msg}";
    EventType(TransferType transfer, String emoji) {
        this.transferType = transfer;
        this.emote = emoji;
    }
}
