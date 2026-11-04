package lk.jiat.model.part_c;

public class LocalStaff extends ComplaintHandler{
    @Override
    public void handleComplaint(Complaint complaint) {
        if (complaint.getSeverity() == Complaint.Severity.LOW) {
            System.out.println("[Local Staff] Resolved Complaint #" + complaint.getId() + ": " + complaint.getDescription());
        } else if (nextHandler != null) {
            System.out.println("[Local Staff] Escalating Complaint #" + complaint.getId() + " to Supervisor...");
            nextHandler.handleComplaint(complaint);
        }
    }

    public static class Supervisor extends ComplaintHandler {
        @Override
        public void handleComplaint(Complaint complaint) {
            if (complaint.getSeverity() == Complaint.Severity.MEDIUM) {
                System.out.println("[Supervisor] Resolved Complaint #" + complaint.getId() + ": " + complaint.getDescription());
            } else if (nextHandler != null) {
                System.out.println("[Supervisor] Escalating Complaint #" + complaint.getId() + " to City Manager...");
                nextHandler.handleComplaint(complaint);
            }
        }
    }

    public static class CityManager extends ComplaintHandler {
        @Override
        public void handleComplaint(Complaint complaint) {
            if (complaint.getSeverity() == Complaint.Severity.HIGH) {
                System.out.println("[City Manager] Resolved Critical Complaint #" + complaint.getId() + ": " + complaint.getDescription());
            } else {
                System.out.println("Complaint #" + complaint.getId() + " cannot be handled.");
            }
        }
    }
}
