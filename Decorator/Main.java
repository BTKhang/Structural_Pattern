package Decorator;

public class Main {
    public static void main(String[] args) {

        Component circle1 = new Circle();
        circle1.draw();

        System.out.println("----");

        Component circle2 = new RedBorderDecorator(new Circle());
        circle2.draw();
    }
}
