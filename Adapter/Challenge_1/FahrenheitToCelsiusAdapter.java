package Adapter.Challenge_1;

public class FahrenheitToCelsiusAdapter implements TemperatureProvider {

    private final FahrenheitService service;

    public FahrenheitToCelsiusAdapter(FahrenheitService service) {
        this.service = service;
    }

    @Override
    public double getTemperature(String city) {
        double tempF = service.getTemperatureFahrenheit(city);
        return (tempF - 32) * 5 / 9;
    }
}