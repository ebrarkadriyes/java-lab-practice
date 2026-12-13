package lab4;

public class EnergyGrid {
    public static void main(String[] args) {
        SolarPlant s1 = new SolarPlant(501, 100, 4);
        s1.generateEnergy(3);
        WindPlant w1 = new WindPlant(602, 200, 20);
        w1.generateEnergy(2);
        s1.showStatus();
        w1.showStatus();

    }
}
