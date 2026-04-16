package Bridge.Challenge_2;

public class CheckboxButton extends Button {

    public CheckboxButton(ButtonSize size) {
        super(size);
    }

    @Override
    void draw() {
        size.setSize();
        System.out.println("Checkbox Button");
    }
}
