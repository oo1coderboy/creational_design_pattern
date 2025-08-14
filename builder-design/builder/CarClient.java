public class CarClient {
    public static void main(String[] args) {
        Car car = new Car.Builder("Tesla").setColor("black").setAirbags(true).setEngineType("Electric").build();

        System.out.println(car);
    }
}
