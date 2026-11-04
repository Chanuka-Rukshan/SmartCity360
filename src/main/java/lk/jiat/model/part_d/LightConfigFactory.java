package lk.jiat.model.part_d;

import java.util.HashMap;
import java.util.Map;

public class LightConfigFactory {
    private static Map<String, SharedLightConfig> configMap = new HashMap<>();

    public static SharedLightConfig getConfig(String color, int wattage, String behavior) {
        String key = color + "_" + wattage;

        if (!configMap.containsKey(key)) {
            System.out.println("Creating new SharedLightConfig for: " + key);
            configMap.put(key, new SharedLightConfig(color, wattage, behavior));
        }
        return configMap.get(key);
    }

    public static int getSharedConfigCount() {
        return configMap.size();
    }
}
