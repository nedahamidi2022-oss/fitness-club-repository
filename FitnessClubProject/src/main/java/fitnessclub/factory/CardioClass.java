package fitnessclub.factory;

import fitnessclub.entities.FitnessClass;

public class CardioClass implements FitnessClass {

    @Override
    public String getType() {
        return "Cardio";
    }
}
