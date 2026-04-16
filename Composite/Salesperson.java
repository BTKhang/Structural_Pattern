package Composite;

public class Salesperson implements Payee {

    private String name;

    public Salesperson(String name) {
        this.name = name;
    }

    @Override
    public void payExpenses(int amount) {
        System.out.println(name + " was paid " + amount + " dollars");
    }
}
