public class FactoryMain {
    public static void main(String[] args) {
        Car car = VehicleFactory.getVehicleType("CAR");
        car.start();

        Bike bike = VehicleFactory.getVehicleType("BIKE");
        bike.start();
    }
}
