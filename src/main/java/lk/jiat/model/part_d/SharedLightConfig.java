package lk.jiat.model.part_d;

public class SharedLightConfig {
    private String color;
    private int wattage;
    private String behavior;

    public SharedLightConfig(String behavior, int wattage, String color) {
        this.behavior = behavior;
        this.wattage = wattage;
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public int getWattage() {
        return wattage;
    }

    public String getBehavior() {
        return behavior;
    }
}
