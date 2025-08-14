public class Main {

    public static void main(String[] args) {
        // creating the instance of LazySingleton class
        LazySingleton obj1 = LazySingleton.getInstance();
        System.out.println(obj1);

        LazySingleton obj2 = LazySingleton.getInstance();
        System.out.println(obj2);
    }
}