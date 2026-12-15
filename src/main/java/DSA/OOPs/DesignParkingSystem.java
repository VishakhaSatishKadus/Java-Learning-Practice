
package DSA.OOPs;

class ParkingSystem {

    // Private variables (Encapsulation)
    private int big;
    private int medium;
    private int small;

    // Constructor
    public ParkingSystem(int big, int medium, int small) {
        this.big = big;
        this.medium = medium;
        this.small = small;
    }

    // Method to add a car
    public boolean addCar(int carType) {

        if (carType == 1 && big > 0) {
            big--;
            return true;
        }

        if (carType == 2 && medium > 0) {
            medium--;
            return true;
        }

        if (carType == 3 && small > 0) {
            small--;
            return true;
        }

        return false;
    }
}


public class DesignParkingSystem {

    public static void main(String[] args) {


        ParkingSystem parkingSystem =
                new ParkingSystem(1, 1, 0);


        System.out.println(parkingSystem.addCar(1));
        System.out.println(parkingSystem.addCar(2));
        System.out.println(parkingSystem.addCar(3));
        System.out.println(parkingSystem.addCar(1));
    }
}
