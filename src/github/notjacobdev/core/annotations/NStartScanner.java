package github.notjacobdev.core.annotations;

import org.reflections.Reflections;

import java.lang.reflect.InvocationTargetException;
import java.util.Set;

public class NStartScanner {

    public void scan() throws IllegalAccessException, InvocationTargetException, InstantiationException {
        Reflections ref = new Reflections();
        Set<Class<?>> classes = ref.getTypesAnnotatedWith(NewInstanceOnStart.class);
        for (Class<?> c : classes) {
            if (c.getDeclaredConstructors()[0] == null) {
                c.getConstructors()[0].newInstance(null);
            } else {
                c.getDeclaredConstructors()[0].newInstance(null);
            }
        }
    }

}
