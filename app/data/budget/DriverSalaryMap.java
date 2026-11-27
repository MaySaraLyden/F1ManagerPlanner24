package app.data.budget;

import java.util.HashMap;

public class DriverSalaryMap extends CostMap{
    
    public DriverSalaryMap() {
    }

    public DriverSalaryMap(HashMap<String, Integer> costs) {
        super(costs);
    }

    public DriverSalaryMap(String[] names) {
        super(names);
    }

    public void addSalary(String name, int cost) throws Exception {
        if (costs.containsKey(name)){
            throw new Exception("Salary already exists, use updateSalary");
        } else {
            costs.put(name, cost);
        }
    }

    public void updateSalary(String name, int cost) throws Exception {
        super.updateCost(name, cost);
    }

    public void removeSalary(String name) throws Exception {
        if (costs.containsKey(name)){
            costs.remove(name);
        } else {
            throw new Exception("No salary with that name");
        }
    }
    
}
