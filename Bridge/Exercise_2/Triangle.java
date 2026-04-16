package Bridge.Exercise_2;

public class Triangle extends Shape{
    public Triangle(Color color){
        super(color);
    }
    @Override
    void draw() {
        System.out.println("Drawing Triangle with");
        color.applyColor();
    }
}
