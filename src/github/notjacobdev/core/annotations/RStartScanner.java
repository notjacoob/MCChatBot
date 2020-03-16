package github.notjacobdev.core.annotations;

import github.notjacobdev.core.Constants;
import org.reflections.Reflections;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Set;

public class RStartScanner {

    public void scan() throws IllegalAccessException, InvocationTargetException, InstantiationException {
        Reflections ref = new Reflections();
        Set<Method> classes = ref.getMethodsAnnotatedWith(RunOnStart.class);
        for (Method c : classes) {
            c.invoke(Constants.EVENT_BUS, null);
        }
    }

}
