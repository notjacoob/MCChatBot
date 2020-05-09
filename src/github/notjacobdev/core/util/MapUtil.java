package github.notjacobdev.core.util;

import java.util.Map;

public class MapUtil {
    public static <K, V> void replaceIf(Map<K, V> map, K key, V value) {
        if (map.get(key) == null) {
            map.put(key, value);
        } else {
            map.replace(key, value);
        }
    }
}
