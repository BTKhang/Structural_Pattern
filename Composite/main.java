package Composite;

public class main {
    public static void main(String[] args) {

        Manager m1 = new Manager("Alice");
        Salesperson s1 = new Salesperson("Bob");
        Salesperson s2 = new Salesperson("Charlie");

        SalesTeam team = new SalesTeam();
        team.addMembers(m1, s1, s2);

        team.payExpenses(1000);
    }
}
