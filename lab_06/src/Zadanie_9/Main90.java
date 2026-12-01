package Zadanie_9;

public class Main90 {
    public static void main(String[] args) {
        Bird[] birds = { new Eagle(), new Sparrow(), new Penguin() };

        System.out.println("--- Karmienie ptakow ---");
        for (Bird bird : birds) {
            bird.eat();
        }

        System.out.println("\n--- Latac moga tylko niektore ptaki ---");
        for (Bird bird : birds) {
            if (bird instanceof Flyable flyableBird) {
                flyableBird.fly();
            } else {
                System.out.println(bird.getName() + " nie potrafi latac!");
            }
        }
    }
}