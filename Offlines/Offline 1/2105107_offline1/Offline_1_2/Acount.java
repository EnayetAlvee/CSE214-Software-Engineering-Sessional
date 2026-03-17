package Offline_1_2;

public class Acount implements Service {
    double interestRate;
    // double Regular_Acount_Rate = 2.5;
    // double Vip_Acount_Rate = 3.5;
    // double Premium_Acount_Rate = 5;

    @Override
    public void printService() {
        // TODO Auto-generated method stub
        System.out.println("Acount Service");
    }

    public Service getService(String serviceType) {
        if (serviceType.equalsIgnoreCase("Acount")) {
            return this;
        }
        return null;
    }


    public void setInterestRate(String userType) {
        if(userType.equalsIgnoreCase("Regular")){
            interestRate = 2.5;
        }
        else if(userType.equalsIgnoreCase("Vip")){
            interestRate = 5;
        }
        else if(userType.equalsIgnoreCase("Premium")){
            interestRate = 3.5;
        }
    }
    public double getInterestRate(){
        return interestRate;
    }

    // public void setRegularAcountRate(int rate) {
    //     Regular_Acount_Rate = rate;
    // }

    // public void setVipAcountRate(int rate) {
    //     Vip_Acount_Rate = rate;
    // }

    // public void setPremiumAcountRate(int rate) {
    //     Premium_Acount_Rate = rate;
    // }

    // public double getRegularAcountRate() {
    //     return Regular_Acount_Rate;
    // }

    // public double getVipAcountRate() {
    //     return Vip_Acount_Rate;
    // }

    // public double getPremiumAcountRate() {
    //     return Premium_Acount_Rate;
    // }
}
