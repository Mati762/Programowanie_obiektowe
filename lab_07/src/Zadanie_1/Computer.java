package Zadanie_1;

public class Computer {
    private String model;

    public Computer(String model){
        this.model = model;
    }

    public static class Specifications {
        private int ramGb;
        private int diskGb;
        private String processor;

        public Specifications(int ramGb, int diskGb, String processor){
            this.ramGb = ramGb;
            this.diskGb = diskGb;
            this.processor = processor;
        }

        public void print(){
            System.out.println("RAM: " + ramGb + "GB, Dysk: " + diskGb + "GB, Procesor: " + processor);        }

    }
}
