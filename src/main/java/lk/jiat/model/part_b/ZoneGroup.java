package lk.jiat.model.part_b;

import java.util.ArrayList;
import java.util.List;

public class ZoneGroup implements ZoneComponent {
    private String name;
    private String type;
    private List<ZoneComponent> components = new ArrayList<>();

    public ZoneGroup(String type, String name) {
        this.type = type;
        this.name = name;
    }

    public void add(ZoneComponent component) {
        components.add(component);
    }

    public void remove(ZoneComponent component) {
        components.remove(component);
    }

    @Override
    public void shutdownPower() {
        System.out.println("\n[" + type + "] Executing Power Shutdown for: " + name);
        for (ZoneComponent component : components) {
            component.shutdownPower();
        }
    }

    @Override
    public void reportUsage() {
        System.out.println("\n[" + type + "] Collecting Usage Report for: " + name);
        for (ZoneComponent component : components) {
            component.reportUsage();
        }
    }
}
