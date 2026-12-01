package Zadanie_9;

public abstract class Bird {
    private String name;

    protected Bird(String name) {
        this.name = name;
    }

    public String getName(){
        return name;
    }

    public void eat(){
        System.out.println(name + " je ziarno/ryby.");
    }
}