package lab1;

import java.util.Scanner;

public class TrafficLights {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int mStreet;
        int sStreet;
        boolean rush;
        System.out.println("Enter cars on Main Street: ");
        mStreet = input.nextInt();
        System.out.println("Enter cars on Side Street: ");
        sStreet = input.nextInt();
        System.out.println("Is it rush hour? (true/false): ");
        rush = input.nextBoolean();
        int time;

        if (mStreet >= sStreet) {
            time = calculateDuration(mStreet, rush);
            System.out.println("Main Street gets the green light for " + time + " seconds.");
        } else {
            time = calculateDuration(sStreet, rush);
            System.out.println("Side Street gets the green light for " + time + " seconds.");
        }

    }
    public static int calculateDuration(int carnum, boolean rush){
            int result = 30;
            if (carnum > 20) {
                result += 15;
            }
            if (rush) {
                result += 20;
            }
            return result;
        }
}
