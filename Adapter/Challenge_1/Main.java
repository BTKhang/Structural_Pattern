package Adapter.Challenge_1;

public class Main {
    public static void main(String[] args) {

        TemperatureProvider celsius = new CelsiusTemperatureProvider();
        System.out.println("Hanoi: " + celsius.getTemperature("Hanoi") + " °C");

        FahrenheitService fahrenheitService = new FahrenheitService();
        TemperatureProvider adapter = new FahrenheitToCelsiusAdapter(fahrenheitService);

        System.out.println("New York: " + adapter.getTemperature("New York") + " °C");
    }
}
