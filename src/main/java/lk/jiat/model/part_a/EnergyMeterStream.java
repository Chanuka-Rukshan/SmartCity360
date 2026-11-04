package lk.jiat.model.part_a;

public class EnergyMeterStream implements DataStream{

    private String Data;

    @Override
    public void writeData(String data) {
        this.Data = data;
        System.out.println("Writing raw data: " + data);
    }

    @Override
    public String readData() {
        return this.Data;
    }
}
