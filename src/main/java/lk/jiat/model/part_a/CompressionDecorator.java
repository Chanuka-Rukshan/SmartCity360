package lk.jiat.model.part_a;

public class CompressionDecorator extends StreamDecorator {
    public CompressionDecorator(DataStream wrapper) {
        super(wrapper);
    }

    @Override
    public void writeData(String data) {
        System.out.println("Compressing data...");
        String compressedData = "Compressed{" + data + "}";
        super.writeData(compressedData);
    }
}
