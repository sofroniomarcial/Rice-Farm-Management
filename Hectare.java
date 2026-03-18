public class Hectare {

    private int hectareNumber;
    private int plantingMonth;

    public Hectare(int hectareNumber, int plantingMonth) {
        this.hectareNumber = hectareNumber;
        this.plantingMonth = plantingMonth;
    }

    public String getStage(int currentMonth) {

        int monthsPassed = currentMonth - plantingMonth;

        if (monthsPassed < 1)
            return "Seeded";
        else if (monthsPassed < 4)
            return "Growing";
        else
            return "Harvest Ready";
    }

    public void displayStage(int currentMonth) {

        System.out.println("Hectare " + hectareNumber);
        System.out.println("Planted Month: " + plantingMonth);
        System.out.println("Current Stage: " + getStage(currentMonth));
        System.out.println();
    }
}