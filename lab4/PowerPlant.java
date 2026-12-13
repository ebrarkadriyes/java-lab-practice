package lab4;

public abstract class PowerPlant {
    int plantID;
    int currentOutput;

    //constructor
    public PowerPlant(int plantID, int currentOutput){
        this.plantID = plantID;
        this.currentOutput = currentOutput;
    }

    //methods
    public abstract void generateEnergy(int hours);
    public void showStatus(){
        System.out.println("Plant ID: " + this.plantID);
        System.out.println("Current Output (kW): " + this.currentOutput);
    }
}
