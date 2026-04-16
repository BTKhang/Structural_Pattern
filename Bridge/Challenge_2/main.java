package Bridge.Challenge_2;

public class main {
    public static void main(String[] args) {

        Button btn1 = new CheckboxButton(new Small());
        Button btn2 = new RadioButton(new Large());

        btn1.draw();
        btn2.draw();
    }
}