package lk.jiat.model.part_e;

public class CityContext {
    private int currentNoiseLevel;
    private boolean isParkingTime;

    public CityContext(int currentNoiseLevel, boolean isParkingTime) {
        this.currentNoiseLevel = currentNoiseLevel;
        this.isParkingTime = isParkingTime;
    }

    public int getCurrentNoiseLevel() {
        return currentNoiseLevel;
    }

    public boolean isParkingTime() {
        return isParkingTime;
    }
}
