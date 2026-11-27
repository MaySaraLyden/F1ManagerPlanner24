package app.data.budget;

public class Budget {
    
    // Balance
    private int currentBalance;
    
    // Income
    private int boardPayments;
    private SponsorPackage sponsorPackage;
    private int incomeTourCentre;

    // Expenses
    private int entryFee;
    private CostMap facilityCosts;
    private CostMap salariesTechStaff;
    private DriverSalaryMap salariesDrivers;
    private CarDevelopmentCosts carDevelopment;

    public Budget() {

        this.currentBalance = 0;

        this.boardPayments = 0;
        this.sponsorPackage = new SponsorPackage();
        this.incomeTourCentre = 0;
        
        this.entryFee = 1_113_018;

        String[] facilityList = {
            "Design Centre",
            "Factory",
            "Wind Tunnel",
            "CFD",
            "Suspension",
            "Car Part Test",
            "Race Simulator",
            "Scouting Department",
            "Weather Centre",
            "Memorabilia Room",
            "Hospitality Area"
        };
        this.facilityCosts = new CostMap(facilityList);
        
        String[] staffList = {
            "Technical Chief", 
            "Head of Aerodynamics", 
            "Race Engineer 1", 
            "Race Engineer 2", 
            "Sporting Director"
        };
        this.salariesTechStaff = new CostMap(staffList);

        String[] driverList = {
            "Driver 1",
            "Driver 2"
        };
        this.salariesDrivers = new DriverSalaryMap(driverList);

        String[] carDevelopmentList = {
            "Design Cost",
            "Manufacture Cost",
            "Research Cost",
            "Emergency Purchases"
        };
        this.carDevelopment = new CarDevelopmentCosts(carDevelopmentList);

    }

    public int getTotalIncome() {
        return boardPayments + sponsorPackage.getSponsorTotal() + incomeTourCentre;
    }

    public int getMaxIncome() {
        return boardPayments + sponsorPackage.getSponsorMax() + incomeTourCentre;
    }

    public int getTotalCost() {
        return entryFee + facilityCosts.getTotalCost() + salariesTechStaff.getTotalCost() + salariesDrivers.getTotalCost() + carDevelopment.getTotalCost();
    }

}
