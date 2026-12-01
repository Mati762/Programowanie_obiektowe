package Zadanie_9;

public class Eagle extends Bird implements Flyable{
    public Eagle(){
        super("Orzel");
    }

    @Override
    public void fly(){
        System.out.println(getName() + " lata wysoko w chmurach.");
    }
}
