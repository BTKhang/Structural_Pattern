package Bridge.Challenge_2;

public class RadioButton extends Button {

    public RadioButton(ButtonSize size) {
        super(size);
    }

    @Override
    void draw() {
        size.setSize();
        System.out.println("Radio Button");
    }
}
