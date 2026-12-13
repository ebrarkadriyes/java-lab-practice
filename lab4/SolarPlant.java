package lab4;

public class SolarPlant extends PowerPlant {
    int sunIntensity;

    //constructor
    public SolarPlant (int plantID, int currentOutput, int sunIntensity){
        super(plantID, currentOutput);
        this.sunIntensity = sunIntensity;
    }

    //methods
    @Override
    public void generateEnergy(int hours){
        this.currentOutput += hours*sunIntensity*10;
    }
    @Override
    public void showStatus(){
        System.out.println("=== Solar Plant ===");
        super.showStatus();
        System.out.println("Sun Intensity: " + this.sunIntensity);
    }
}
