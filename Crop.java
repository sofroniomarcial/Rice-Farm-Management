public class Crop extends farm {
//Attributes
    protected String riceType;
    protected double areaPlanted;
    protected double expectedYield;
//Constructor
    public Crop(String fName, String fLocation, double totalArea, String ownerName, String Month, String riceType, double areaPlanted, double expectedYield) {
        super(fName, fLocation, totalArea, ownerName, Month);
        this.riceType = riceType;
        this.areaPlanted = areaPlanted;
        this.expectedYield = expectedYield;
    }
    //Firstmethod
    public void plantCrop() {
        System.out.println("Planting " + riceType + " on " + areaPlanted + " hectares.");
    }
    //2nd method
    public void displayCropInfo() {
        System.out.println("Rice Type: " + riceType);
        System.out.println("Area Planted: " + areaPlanted + " hectares");
        System.out.println("Expected Yield: " + expectedYield + " kg");
    }
    
}