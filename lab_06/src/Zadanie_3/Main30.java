package Zadanie_3;

public class Main30 {
    public static void main(String[] args){
        Employee[] employees = {
                new Developer("Jan", 8000, 2000),
                new Manager("Anna", 12000, 4000),
                new Salesperson("Piotr", 5000, 3000)
        };

        for (Employee emp : employees){
            emp.printPayslip();
        }
    }
}
