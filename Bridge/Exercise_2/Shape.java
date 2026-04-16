package Bridge.Exercise_2;

public abstract class Shape {
    protected Color color;
    public Shape(Color color){
        this.color = color;
    }

    abstract void draw();
}
