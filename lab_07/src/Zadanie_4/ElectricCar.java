package Zadanie_4;

public class ElectricCar extends Vehicle implements Electric{
    private int poziomBateri;

    public ElectricCar(int id, String model, int poziomBateri){
        super(id, model);
        this.poziomBateri = poziomBateri;
    }

    public int getPoziomBateri() {
        return poziomBateri;
    }

    @Override
    public void charge() {
        System.out.println("Elektryk ładuje się...");
    }

    @Override
    public double getMaxSpeed() {
        return 180.0;
    }
}
