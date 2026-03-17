package Offline_1_2;

public class ServiceFactory extends AbsServiceFactory{
    public Service getService(String serviceType){
        if(serviceType.equalsIgnoreCase("Loan")){
            return new Loan();
        }
        else if(serviceType.equalsIgnoreCase("Acount")){
            return new Acount();
        }
        return null;
    }
}
