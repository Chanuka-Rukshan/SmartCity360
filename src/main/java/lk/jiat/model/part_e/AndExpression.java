package lk.jiat.model.part_e;

public class AndExpression implements PolicyExpression {
    private PolicyExpression expr1;
    private PolicyExpression expr2;

    public AndExpression(PolicyExpression expr1, PolicyExpression expr2) {
        this.expr1 = expr1;
        this.expr2 = expr2;
    }

    @Override
    public boolean interpret(CityContext context) {
        return expr1.interpret(context) && expr2.interpret(context);
    }
}