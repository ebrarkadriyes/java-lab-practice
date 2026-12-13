package lab4;

public class WindPlant extends PowerPlant {
    int windSpeed;

    //constructor
    public WindPlant(int plantID, int currentOutput, int windSpeed){
        super(plantID, currentOutput);
        this.windSpeed = windSpeed;
    }

    //methods
    @Override
    public void generateEnergy(int hours){
        this.currentOutput += hours*windSpeed*5;
    }
    @Override
    public void showStatus(){
        System.out.println("=== Wind Plant ===");
        super.showStatus();
        System.out.println("Wind Speed (km/h): " + this.windSpeed);
    }
}
