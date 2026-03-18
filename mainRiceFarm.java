import java.util.Scanner;

public class mainRiceFarm {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("==========================================================");
        System.out.println("=============== Rice Farm Management System ==============");
        System.err.println("");

        System.out.print("Enter Farm Name: ");
        String fName = scanner.nextLine();

        System.out.print("Enter Farm Location: ");
        String fLocation = scanner.nextLine();

        System.out.print("Enter Farm Area (hectares): ");
        double totalArea = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Enter Owner Name: ");
        String ownerName = scanner.nextLine();

        System.out.print("Enter Planting Month (example: JANUARY): ");
        String Month = scanner.nextLine().toUpperCase();

        System.out.print("Enter the type of rice: ");
        String riceType = scanner.nextLine();

        System.out.print("Enter Area Planted (Hectares): ");
        double areaPlanted = scanner.nextDouble();


        System.out.print("Enter Expected Yield (kg): ");
        double expectedYield = scanner.nextDouble();
        System.out.println("");

        System.out.println("=== Enter Cost Details for Rice Crop ===");

        System.out.print("Enter Seed Cost: ");
        double seedCost = scanner.nextDouble();

        System.out.print("Enter Fertilizer Cost: ");
        double fertilizerCost = scanner.nextDouble();

        System.out.print("Enter Pesticide Cost: ");
        double pesticideCost = scanner.nextDouble();

        System.out.print("Enter Water Cost: ");
        double waterCost = scanner.nextDouble();

        System.out.print("Enter Labor Cost: ");
        double laborCost = scanner.nextDouble();

        System.out.print("Enter Equipment Cost: ");
        double equipmentCost = scanner.nextDouble();
        System.out.println("");

        System.out.println("============================");
        System.out.print("Enter Market Price per kg: ");
        double pricePerKg = scanner.nextDouble();
        System.out.println("");

        //riceCrop Object
        riceCrop rice = new riceCrop( fName, fLocation, totalArea, ownerName, Month, riceType, areaPlanted, expectedYield, seedCost, fertilizerCost, pesticideCost, waterCost, laborCost, equipmentCost, pricePerKg);
        rice.startSeason();
        rice.displayRiceCropReport();

        System.out.println("\n=== Hectare Planting Schedule ===");

        System.out.print("Enter number of hectares to track: ");
        int hectares = scanner.nextInt();
        if (hectares > totalArea) {
            System.out.println("Error: Cannot exceed total farm area.");
            return;
        }

Hectare[] farmLand = new Hectare[hectares];

for(int i = 0; i < hectares; i++){

    System.out.print("Enter planting month for hectare " + (i+1) + " (1-12): ");
    int month = scanner.nextInt();

    farmLand[i] = new Hectare(i+1, month);
}

    System.out.print("\nEnter current month (1-12): ");
    int currentMonth = scanner.nextInt();

    System.out.println("\n=== Crop Stages Per Hectare ===");

    for(int i = 0; i < hectares; i++){
    farmLand[i].displayStage(currentMonth);
}
        
    }
}