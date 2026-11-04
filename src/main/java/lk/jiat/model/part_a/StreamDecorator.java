package lk.jiat.model.part_a;

public abstract class StreamDecorator implements DataStream{

    protected DataStream wrappee;

    public StreamDecorator(DataStream wrappee) {
        this.wrappee = wrappee;
    }

    @Override
    public void writeData(String data) {
        wrappee.writeData(data);
    }

    @Override
    public String readData() {
        return wrappee.readData();
    }
}
