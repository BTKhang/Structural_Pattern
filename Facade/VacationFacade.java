package Facade;

public class VacationFacade {

    private FlightBooking flight = new FlightBooking();
    private HotelBooking hotel = new HotelBooking();
    private CarRental car = new CarRental();

    public void bookVacation() {
        flight.bookFlight();
        hotel.bookHotel();
        car.rentCar();
        System.out.println("Vacation fully booked!");
    }
}
