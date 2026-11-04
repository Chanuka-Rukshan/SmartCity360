package lk.jiat.model.part_c;

public class Complaint {
    private int id;
    private String description;
    private Severity severity;

    public enum Severity { LOW, MEDIUM, HIGH }

    public Complaint(int id, String description, Severity severity) {
        this.id = id;
        this.description = description;
        this.severity = severity;
    }

    public int getId() { return id; }
    public String getDescription() { return description; }
    public Severity getSeverity() { return severity; }
}
