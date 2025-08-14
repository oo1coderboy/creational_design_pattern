public class LazySingleton {
    private static final LazySingleton lazySingleton = new LazySingleton();

    private LazySingleton(){}

    public static LazySingleton getInstance(){
        return lazySingleton;
    }
}
