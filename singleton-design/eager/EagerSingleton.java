public class EagerSingleton {
    private static EagerSingleton eagerSingleton;

    private EagerSingleton(){}

    public static EagerSingleton getInstance(){
        if(eagerSingleton==null){
            eagerSingleton = new EagerSingleton();
        }
        return eagerSingleton;
    }
}
