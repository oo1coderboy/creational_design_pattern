public class MainClient {
    public static void main(String[] args) {
        EagerSingleton obj1 = EagerSingleton.getInstance();
        EagerSingleton obj2 = EagerSingleton.getInstance();

        System.out.println("First Object: "+obj1);
        System.out.println("Second Object: "+obj2);

        System.out.println("Is both the Objects same? "+obj1.equals(obj2));
    }
}
