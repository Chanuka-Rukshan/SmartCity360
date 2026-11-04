package lk.jiat.model.part_e;

public class NoiseLimitExpression implements PolicyExpression {
    private int allowedLimit;

    public NoiseLimitExpression(int allowedLimit) {
        this.allowedLimit = allowedLimit;
    }

    @Override
    public boolean interpret(CityContext context) {
        return context.getCurrentNoiseLevel() <= allowedLimit;
    }
}