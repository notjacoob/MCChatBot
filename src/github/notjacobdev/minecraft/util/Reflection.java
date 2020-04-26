package github.notjacobdev.minecraft.util;

import github.notjacobdev.core.events.EventListener;
import github.notjacobdev.core.events.SubEvent;
import github.notjacobdev.core.types.MessagePacket;
import org.reflections.Reflections;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public final class Reflection {

    private Reflection() {
        throw new UnsupportedOperationException();
    }

    public static void findEventSubs(Consumer<Map<?extends EventListener, Method>> exec) {
        CompletableFuture.supplyAsync(() -> {
            Reflections ref = new Reflections();
            Set<Class<? extends EventListener>> valid = ref.getSubTypesOf(EventListener.class);
            Map<EventListener, Method> found = new HashMap<>();
            valid.forEach(c -> Arrays.asList(c.getDeclaredMethods()).forEach(m -> {
                EventListener instance = null;
                try {
                    instance = (EventListener) c.getConstructors()[0].newInstance(null);
                } catch (InstantiationException | IllegalAccessException | InvocationTargetException ignored) {
                }
                if (m.isAnnotationPresent(SubEvent.class) && Arrays.asList(m.getParameterTypes()).contains(MessagePacket.class)) {
                    found.put(instance, m);
                }
            }));
            exec.accept(found);
            return null;
        });
    }

}
