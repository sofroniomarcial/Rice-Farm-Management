public class riceCrop extends Crop {

    //rice specific costs
    private double seedCost;
    private double fertilizerCost;
    private double pesticideCost;
    private double waterCost;
    private double laborCost;
    private double equipmentCost;
    private double pricePerKg;

    //constructor
    public riceCrop(String farmName, String location, double totalArea, String ownerName, String Month,
                    String riceType, double areaPlanted, double expectedYield,
                    double seedCost, double fertilizerCost, double pesticideCost, double waterCost,
                    double laborCost, double equipmentCost, double pricePerKg) {
        super(farmName, location, totalArea, ownerName, Month, riceType, areaPlanted, expectedYield);

        //check if planted area is over
        if (areaPlanted > totalArea) {
            System.out.println("Error: Exceed total area of available planting space.");
            System.exit(0);
        }

        this.seedCost = seedCost;
        this.fertilizerCost = fertilizerCost;
        this.pesticideCost = pesticideCost;
        this.waterCost = waterCost;
        this.laborCost = laborCost;
        this.equipmentCost = equipmentCost;
        this.pricePerKg = pricePerKg;
    }

    //calculate overall total production cost
    public double calculateProductionCost() {
        return seedCost + fertilizerCost + pesticideCost + waterCost + laborCost + equipmentCost;
    }

    //calculate revenue
    public double calculateRevenue() {
        return expectedYield * pricePerKg;
    }

    //calculate the profit
    public double calculateProfit() {
        return calculateRevenue() - calculateProductionCost();
    }

    //calculate cost per hectare
    public double calculateCostPerHectare() {
        return calculateProductionCost() / areaPlanted;
    }

    //calculate yields per hectare
    public double calculateYieldPerHectare() {
        return expectedYield / areaPlanted;
    }

    
        
        
    public void displayRiceCropReport() {
    System.out.println("");
    
        displayFarmInfo();
        displayCropInfo();
        
        System.out.println("\n=== Cost Breakdown ===");
        System.out.println("Seed Cost: " + seedCost);
        System.out.println("Fertilizer Cost: " + fertilizerCost);
        System.out.println("Pesticide Cost: " + pesticideCost);
        System.out.println("Water/Irrigation Cost: " + waterCost);
        System.out.println("Labor Cost: " + laborCost);
        System.out.println("Equipment Cost: " + equipmentCost);

        System.out.println("\n=== Summary ===");
        System.out.println("Total Production Cost: " + calculateProductionCost());
        System.out.println("Cost per Hectare: " + calculateCostPerHectare());
        System.out.println("Price per Kg: " + pricePerKg);
        System.out.println("Expected Yield: " + expectedYield + " kg");
        System.out.println("Yield per Hectare: " + calculateYieldPerHectare() + " kg/ha");
        System.out.println("Expected Revenue: " + calculateRevenue());
        System.out.println("Expected Profit: " + calculateProfit());
    }
}