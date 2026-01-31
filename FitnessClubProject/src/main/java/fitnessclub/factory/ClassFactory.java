package fitnessclub.factory;

import fitnessclub.entities.FitnessClass;

public class ClassFactory {

    public static FitnessClass createClass(String type) {

        if (type.equalsIgnoreCase("yoga")) {
            return new YogaClass();
        } else if (type.equalsIgnoreCase("cardio")) {
            return new CardioClass();
        }

        throw new IllegalArgumentException("Unknown class type");
    }
}
