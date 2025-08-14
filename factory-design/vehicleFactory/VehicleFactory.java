public class VehicleFactory {
    public static Vehicle getVehicleType(String type){
        switch (type.toUpperCase()) {
            case "BIKE":
                return new Bike();
                break;
            
            case "CAR":
                return new Car();
                break;    
        
            default:
                throw new IllegalArgumentException("Unknown vehicle type exception."+type);
                break;
        }
    }
}
