public class PizzaClient {
    public static void main(String[] args) {
        Pizza pizza = new Pizza.Builder("thin", "olives", "tomato")
                        .setIsGarlic(true)
                        .setIsExtraCheese(true)
                        .build();

        System.out.println(pizza);                
    }
}
