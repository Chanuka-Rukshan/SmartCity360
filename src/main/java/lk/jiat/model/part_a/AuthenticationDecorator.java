package lk.jiat.model.part_a;

public class AuthenticationDecorator extends StreamDecorator {
    public AuthenticationDecorator(DataStream wrappee) {
        super(wrappee);
    }

    @Override
    public void writeData(String data) {
        System.out.println("Authenticating Stream...");
        String authenticatedData = "AuthPassed[" + data + "]";
        super.writeData(authenticatedData);
    }
}
