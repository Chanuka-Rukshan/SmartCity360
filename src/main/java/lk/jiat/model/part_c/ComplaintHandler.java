package lk.jiat.model.part_c;

public abstract class ComplaintHandler {
    protected  ComplaintHandler nextHandler;

    public void setNextHandler(ComplaintHandler nextHandler) {
        this.nextHandler = nextHandler;
    }

    public abstract void handleComplaint(Complaint complaint);
}
