public class farm{
//Attributes
    protected String fName;
    protected String fLocation;
    protected double totalArea;
    protected String ownerName;
    protected String Month;
//Constructor
    public farm(String fName, String fLocation, double totalArea, String ownerName, String Month) {
        this.fName = fName;
        this.fLocation = fLocation;
        this.totalArea = totalArea;
        this.ownerName = ownerName;
        this.Month = Month;
    } // Season Method
    public void startSeason(){
        System.out.println("========================================================");
        System.out.println("Farming season started on " + Month);
    }
    public void displayFarmInfo(){
        System.out.print("");
        System.out.println("-------- Rice Crop Information --------");
        System.out.println("Farm Name: " + fName);
        System.out.println("Location: " + fLocation);
        System.out.println("Total Area: " + totalArea + " hectares");
        System.out.println("Owner Name: " + ownerName);
    }
}
