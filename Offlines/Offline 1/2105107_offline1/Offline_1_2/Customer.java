package Offline_1_2;

public class Customer {
    String customerName=new String();
    String DateOfBirth=new String();
    String Address=new String();
    String Email=new String();
    String PhoneNumber=new String();
    String AccountType=new String();
    double time;
    double principal;
    
    User userClass;
    String userType=new String();
    
    double Balance;
    double InterestRate;

    String serviceType=new String();
    Service service;


    double totallinterest;
    double totallMoneywithInterest;

    public Customer(String name){
        this.customerName=name;

    }
    public Customer(String customername,double principal,double time){
        this.customerName=customername;
        this.principal=principal;
        this.time=time;
    }
    public Customer(String customerName, String dateOfBirth, String address, String email, String phoneNumber,double principalbalance, String userType,double Time) {
        this.customerName = customerName;
        this.DateOfBirth = dateOfBirth;
        this.Address = address;
        this.Email = email;
        this.PhoneNumber = phoneNumber;
        this.principal = principalbalance;
        this.userType = userType;
        this.time=Time;
        this.userType=userType;
        this.userClass=makeUserClass();
    }

    public Customer(String customerName,double principalbalance, String userType,double Time){
        this.customerName = customerName;
        this.principal = principalbalance;
        this.userType = userType;
        this.time=Time;
        this.userClass=makeUserClass();
    }

    public void setCustomerName(String customerName){
        this.customerName=customerName;
    }
    public String getCustomerName(){
        return customerName;
    }
    public void setPrincipal(double principal){
        this.principal=principal;
    }
    public double getPrincipal(){
        return principal;
    }



    User makeUserClass(){
        switch (userType) {
            case "Regular":
                return new RegularUser();
            case "Premium":
                return new PremiumUser();
            case "VIP":
                return new VipUser();
            default:
                throw new IllegalArgumentException("Unknown customer type");
        }
    }
    public void setUserType(String userType){
        this.userType=userType;
        this.userClass=makeUserClass();
    }
    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
        if(serviceType.equals("Loan")){
            this.service=new Loan();
        }
        else if(serviceType.equals("Account")){
           this.service=new Acount();
        }
        else{
            System.out.println("Invalid input");
        }
    }
    public String getServiceType(){
        //System.out.println(serviceType);
        return serviceType;
    }
    // public void setInterestRate(){
    //     if(serviceType.equals("Loan")){
    //        switch (userType) {
    //         case "Regular":
    //             this.InterestRate=
                
    //             break;
           
    //         default:
    //             break;
    //        }
    //     }
    //     else if(serviceType.equals("Account")){
    //         InterestRate=userClass.calculateAccountInterest(principal, (int) time);
    //     }
    // }
    public double getInterest(){
        
        this.service.printService();
        this.userClass.printUser();
        this.calculateInterest();
        return this.totallinterest;
        
    }
    public double calculateInterest(){
        this.service.setInterestRate(userType);
        InterestRate=this.service.getInterestRate();

        totallinterest=principal*InterestRate*time/100;
        return totallinterest;
    }
    public double calculateTotalMoneyWithInterest(){
        calculateInterest();
        totallMoneywithInterest=principal+totallinterest;
        return totallMoneywithInterest;
    }
    public void printCustomer(){
        calculateTotalMoneyWithInterest();
        System.out.println("Customer Name: "+customerName);
        // System.out.println("Date of Birth: "+DateOfBirth);
        // System.out.println("Address: "+Address);
        // System.out.println("Email: "+Email);
        // System.out.println("Phone Number: "+PhoneNumber);
        //System.out.println("Account Type: "+AccountType);
        System.out.println("Principal: "+principal);
        System.out.println("Time: "+time);
        System.out.println("User Type: "+userType);
        System.out.println("Service Type: "+serviceType);
        System.out.println("Interest Rate: "+InterestRate);
        System.out.println("Total Interest: "+totallinterest);
        System.out.println("Total Money with Interest: "+totallMoneywithInterest);
    }
}
