package fitnessclub.factory;

import fitnessclub.entities.FitnessClass;

public class YogaClass implements FitnessClass {

    @Override
    public String getType() {
        return "Yoga";
    }
}
