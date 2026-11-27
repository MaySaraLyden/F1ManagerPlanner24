package app.data;

import java.util.HashMap;

public class CarDevelopmentCosts extends CostMap{

    public CarDevelopmentCosts() {
    }

    public CarDevelopmentCosts(HashMap<String, Integer> costs){
        super(costs);
    }

    public CarDevelopmentCosts(String[] names) {
        super(names);
    }
}
