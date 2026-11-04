package lk.jiat.model;

import lk.jiat.model.part_e.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- SmartCity360 : City Policy Interpreter ---");

        // 1. නීති (Rules) නිර්මාණය කිරීම
        // Rule: "ශබ්දය 50dB ට අඩු විය යුතුයි" සහ "මෙය පාකින් වේලාවක් විය යුතුයි"
        PolicyExpression noiseRule = new NoiseLimitExpression(50);
        PolicyExpression parkingRule = new ParkingExpression(true);
        PolicyExpression cityPolicy = new AndExpression(noiseRule, parkingRule); // නීති දෙක සම්බන්ධ කිරීම

        // 2. නගරයේ අවස්ථා (Contexts) දීලා Test කිරීම
        System.out.println("Rule to Evaluate: NOISE <= 50 AND PARKING == TRUE\n");

        // අවස්ථාව 1: ශබ්දය 40dB, පාකින් වෙලාව = true
        CityContext context1 = new CityContext(40, true);
        System.out.println("Scenario 1 [Noise=40, Parking=True] -> Policy Pass? : " + cityPolicy.interpret(context1));

        // අවස්ථාව 2: ශබ්දය 60dB (ඝෝෂාකාරී), පාකින් වෙලාව = true
        CityContext context2 = new CityContext(60, true);
        System.out.println("Scenario 2 [Noise=60, Parking=True] -> Policy Pass? : " + cityPolicy.interpret(context2));

        // අවස්ථාව 3: ශබ්දය 30dB, හැබැයි පාකින් වෙලාව නෙවෙයි (false)
        CityContext context3 = new CityContext(30, false);
        System.out.println("Scenario 3 [Noise=30, Parking=False] -> Policy Pass? : " + cityPolicy.interpret(context3));
    }
}