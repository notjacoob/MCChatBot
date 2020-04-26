package github.notjacobdev.core.events;

import github.notjacobdev.core.types.MessagePacket;

public class EventTest implements EventListener {

    @SubEvent
    public void on (MessagePacket msgp) {
        if (msgp.type.transferType == TransferType.D2M) {
            System.out.println("Saw message in listener!");
        }
    }

}
