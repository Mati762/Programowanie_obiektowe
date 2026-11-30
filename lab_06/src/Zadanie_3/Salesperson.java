package Zadanie_3;

public class Salesperson extends Employee {
    private double salesBonus;

    public Salesperson(String name, double baseSalary, double salesBonus){
        super(name, baseSalary);
        this.salesBonus = salesBonus;
    }

    public double getSalesBonus(){
        return salesBonus;
    }

    @Override
    public double calculateSalary(){
        return getBaseSalary() + salesBonus;
    }
}
