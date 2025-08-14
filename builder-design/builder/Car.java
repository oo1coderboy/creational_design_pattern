

public class Car {
    private final String brand;
    private final String color;
    private final boolean airbags;
    private final String engineType;

    private Car(Builder builder){
        this.brand = builder.brand;
        this.color = builder.color;
        this.airbags = builder.airbags;
        this.engineType = builder.engineType;
    }

    public static class Builder {
    
        private final String brand; // required field
        private String color;
        private boolean airbags;
        private String engineType;


        public Builder(String brand) {
            this.brand = brand;
        }

        public Builder setColor(String color){
            this.color = color;
            return this;
        }

        public Builder setAirbags(boolean airbags) {
            this.airbags = airbags;
            return this;
        }

        public Builder setEngineType(String engineType) {
            this.engineType = engineType;
            return this;
        }

        public Car build(){
            return new Car(this);
        }

    }

    @Override
    public String toString(){
        return brand+" - "+color+" - "+engineType+" - Airbags: "+airbags;
    }
}
