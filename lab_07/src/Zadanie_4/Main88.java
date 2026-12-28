package Zadanie_4;

public class Main88 {
    public static void main(String[] args){
        Vehicle[] vehicles = new Vehicle[] {
                new ElectricCar(1, "Tesla", 80),
                new ElectricCar(2, "BMW", 40)
        };

        for(Vehicle vehicle : vehicles){
            System.out.println(vehicle);
        }

        System.out.println("\nLaczna liczba stworzonych pojazdow: " + Vehicle.getNumberOfVehicles());
    }
}
