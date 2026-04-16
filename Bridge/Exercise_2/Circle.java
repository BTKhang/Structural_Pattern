package Bridge.Exercise_2;

public class Circle extends Shape{

    public Circle(Color color){
        super(color);
    }
    @Override
    void draw() {
        System.out.println("Drawing Circle with");
        color.applyColor();
    }
}
