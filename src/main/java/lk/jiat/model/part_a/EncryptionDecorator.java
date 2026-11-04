package lk.jiat.model.part_a;

public class EncryptionDecorator extends StreamDecorator{
    public EncryptionDecorator(DataStream wrappee) {
        super(wrappee);
    }

    @Override
    public void writeData(String data) {
        System.out.println("Encrypting data...");
        String encryptedData = "Encrypted(" + data + ")";
        super.writeData(encryptedData);
    }
}
