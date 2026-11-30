package Zadanie_3;

public class Developer extends Employee{
    private double bonus;

    public Developer(String name, double baseSalary, double bonus){
        super(name, baseSalary);
        this.bonus = bonus;
    }

    public double getBonus(){
        return bonus;
    }

    @Override
    public double calculateSalary(){
        return getBaseSalary() + bonus;
    }

}
