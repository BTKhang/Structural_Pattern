package Adapter.Challenge_1;

public class CelsiusTemperatureProvider implements TemperatureProvider{
    @Override
    public double getTemperature(String city) {
        return 30.0;
    }
}
