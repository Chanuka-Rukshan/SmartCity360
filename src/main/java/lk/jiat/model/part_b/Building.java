package lk.jiat.model.part_b;

public class Building implements ZoneComponent {

    private String name;

    public Building(String name) {
        this.name = name;
    }

    @Override
    public void shutdownPower() {
        System.out.println("  [Building] Power gracefully shut down for: " + this.name);
    }

    @Override
    public void reportUsage() {
        System.out.println("  [Building] Usage reported for: " + this.name);
    }
}
