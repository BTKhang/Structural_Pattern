package Decorator;

public class RedBorderDecorator extends ComponentDecorator {

    public RedBorderDecorator(Component component) {
        super(component);
    }

    @Override
    public void draw() {
        component.draw();
        setRedBorder();
    }

    private void setRedBorder() {
        System.out.println(" -> Adding Red Border");
    }
}
