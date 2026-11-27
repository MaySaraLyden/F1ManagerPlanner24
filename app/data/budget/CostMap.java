package app.data.budget;

import java.util.HashMap;

public class CostMap{
    
    protected HashMap<String, Integer> costs;

    public CostMap() {
        this.costs = new HashMap<>();
    }

    public CostMap(HashMap<String, Integer> costs) {
        this.costs = costs;
    }

    public CostMap(String[] names){
        this.costs = new HashMap<>();
        for (String name: names){
            costs.put(name, 0);
        }
    }

    public void updateCost(String name, int newCost) throws Exception{
        if (costs.containsKey(name)){
            costs.put(name, newCost);
        } else {
            throw new Exception("No cost with name "+name);
        }
    }

    public HashMap<String, Integer> getCost() {
        return costs;
    }

    public int getTotalCost() {
        int totalCost = 0;
        for (Integer cost: costs.values()){
            totalCost += cost;
        }
        return totalCost;
    }
}
