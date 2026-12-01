package Zadanie_3;

public class Company {
    private String name;

    public Company(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public class Department {
        private String name;

        public Department(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }

        public void printNames() {
            System.out.println("Nazwa departamentu: " + this.name);
            System.out.println("Nazwa firmy: " + Company.this.name);
        }
    }
}
