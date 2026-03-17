package Offline_1_2;

public class FactoryProducer {
    public static AbsServiceFactory getFactory(String factoryType){
        if(factoryType.equalsIgnoreCase("Service")){
            return new ServiceFactory();
        }
        return null;
    }
}
