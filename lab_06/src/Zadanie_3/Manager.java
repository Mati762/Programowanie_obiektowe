package Zadanie_3;

public class Manager extends Employee{
    private double managmentBonus;

    public Manager(String name, double baseSalary, double managmentBonus){
        super(name, baseSalary);
        this.managmentBonus = managmentBonus;
    }

    public double getManagmentBonus(){
        return managmentBonus;
    }

    @Override
    public double calculateSalary(){
        return getBaseSalary() + managmentBonus;
    }

}
