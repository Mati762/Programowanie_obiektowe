package Zadanie_4;

public abstract class Vehicle {
    private static int numberOfVehicles = 0;
    private int id;
    private String model;

    public Vehicle(int id, String model) {
        if(id <= 0){
            throw new IllegalArgumentException("Błędne id");
        } else if (model == null || model.isBlank()) {
            throw new IllegalArgumentException("Model nie moze byc pusty!");
        }
        this.id = id;
        this.model = model;
        numberOfVehicles++;
    }

    public int getId() {
        return id;
    }

    public String getModel() {
        return model;
    }

    public static int getNumberOfVehicles() {
        return numberOfVehicles;
    }

    public abstract double getMaxSpeed();

    @Override
    public String toString() {
        return getClass().getSimpleName() + " " + model + " - Vmax: " + getMaxSpeed() + " km/h";
    }
}
