package Bridge.Exercise_2;

public class main {
    public static void main(String[] args) {

        Shape redCircle = new Circle(new Red());
        Shape blueTriangle = new Triangle(new Blue());

        redCircle.draw();
        blueTriangle.draw();
    }
}
