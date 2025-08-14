public class SyncMain {
    public static void main(String[] args) {
        SynchronizedSingleton obj1 = SynchronizedSingleton.getInstance();
        System.out.println(obj1);
        SynchronizedSingleton obj2 = SynchronizedSingleton.getInstance();
        System.out.println(obj2);

        System.out.println("Equal check: "+obj1.equals(obj2));
    }
}
