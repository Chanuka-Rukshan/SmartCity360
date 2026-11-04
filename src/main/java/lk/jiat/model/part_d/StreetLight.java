package lk.jiat.model.part_d;

public class StreetLight {
    private String lightId;
    private double latitude;
    private double longitude;
    private SharedLightConfig config;

    public StreetLight(String lightId, double latitude, double longitude, SharedLightConfig config) {
        this.lightId = lightId;
        this.latitude = latitude;
        this.longitude = longitude;
        this.config = config;
    }

    public void displayInfo() {
        System.out.println("Light ID: " + lightId + " at [" + latitude + ", " + longitude + "] " +
                "| Color: " + config.getColor() + ", Wattage: " + config.getWattage() +
                "W, Behavior: " + config.getBehavior());
    }
}
