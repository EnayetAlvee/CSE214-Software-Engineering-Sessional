package Offline_1_2;

public class BankDemo {
    public static void main(String[] args) {
        AbsServiceFactory serviceFactory = FactoryProducer.getFactory("Service");
        Service service1 = serviceFactory.getService("Loan");
        service1.printService();
        Service service2 = serviceFactory.getService("Account");
        //service2.printService();
        String userType=new String();
        String serviceType=new String();
        
        String username="John Doe";
        double principal=1000;
        double time=1.5;

        Customer customer1=new Customer(username,principal,time);
        //taking input a string from user
        userType="Regular";
        serviceType="Loan";

        // if(userType.equalsIgnoreCase("Regular")){
        //     customer1.set\\\
        //     customer1.userClass=new RegularUser();
        // }
        // else if(userType.equalsIgnoreCase("VIP")){
        //     customer1.userClass=new VipUser();
        // }
        // else if(userType.equalsIgnoreCase("Premium")){
        //     customer1.userClass=new PremiumUser();
        // }
        // else{
        //     System.out.println("Invalid input");
        // }
        customer1.setUserType(userType);


        if(serviceType.equalsIgnoreCase("Loan")){
            customer1.setServiceType("Loan");
        }
        else if(serviceType.equalsIgnoreCase("Account")){
            customer1.setServiceType("Account");
        }
        else{
            System.out.println("Invalid input");
        }
        customer1.printCustomer();
    }
}