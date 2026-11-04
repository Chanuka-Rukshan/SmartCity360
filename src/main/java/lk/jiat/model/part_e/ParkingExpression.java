package lk.jiat.model.part_e;

public class ParkingExpression implements PolicyExpression {
    private boolean requiresParkingTime;

    public ParkingExpression(boolean requiresParkingTime) {
        this.requiresParkingTime = requiresParkingTime;
    }

    @Override
    public boolean interpret(CityContext context) {
        return context.isParkingTime() == requiresParkingTime;
    }
}