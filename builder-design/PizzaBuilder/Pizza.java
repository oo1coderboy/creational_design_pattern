public class Pizza {
    private String base;
    private String toppings;
    private String sauce;
    private boolean isGarlic; // optional field
    private boolean isExtraCheese; // optional field


    private Pizza(Builder builder){
        this.base = builder.base;
        this.toppings = builder.toppings;
        this.sauce = builder.sauce;
        this.isGarlic = builder.isGarlic;
        this.isExtraCheese = builder.isExtraCheese;
    }

    public static class Builder {
    
        private final String base;
        private final String toppings;
        private final String sauce;
        private boolean isGarlic;
        private boolean isExtraCheese;

        public Builder(String base,String toppings,String sauce) {
            this.base = base;
            this.toppings = toppings;
            this.sauce = sauce;
        }

        public Builder setIsGarlic(boolean isGarlic){
            this.isGarlic = isGarlic;
            return this;
        }

        public Builder setIsExtraCheese(boolean isExtraCheese) {
            this.isExtraCheese = isExtraCheese;
            return this;
        }

        public Pizza build(){
            return new Pizza(this);
        }
    }

    @Override
    public String toString(){
        return base+" - "+toppings+" - Garlic: "+isGarlic+" - ExtraCheese: "+isExtraCheese ;
    }
}
