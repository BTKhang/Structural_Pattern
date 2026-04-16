package Adapter.Exercise_1;

public class Main {
    public static void main(String[] args){
        PriceCalculator car = new CarPriceCalculator();
        PriceCalculator truck = new TruckPriceCalculator();

        System.out.println("Car price: " + car.calculatePrice());
        System.out.println("Truck price: " + truck.calculatePrice());

        UKCarPriceCalculator ukCar = new UKCarPriceCalculator();
        PriceCalculator adapter = new UKCarPriceAdapter(ukCar);

        System.out.println("UK Car price (USB): "+ adapter.calculatePrice());
    }
}
