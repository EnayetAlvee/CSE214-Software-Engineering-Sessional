package Offline_1_2;

public class Loan implements Service {
    // double Regular_Loan_Rate = 14;
    // double Vip_Loan_Rate = 10;
    // double Premium_Loan_Rate = 12;
    double interestRate;

    @Override
    public void printService() {
        // TODO Auto-generated method stub
        System.out.println("Loan Service");
    }

    public Service getService(String serviceType) {
        if (serviceType.equalsIgnoreCase("Loan")) {
            return this;
        }
        return null;
    }
    public void setInterestRate(String userType) {
        if(userType.equalsIgnoreCase("Regular")){
            interestRate = 14;
        }
        else if(userType.equalsIgnoreCase("Vip")){
            interestRate = 10;
        }
        else if(userType.equalsIgnoreCase("Premium")){
            interestRate = 12;
        }
    }
    public double getInterestRate(){
        return interestRate;
    }
    // public void setRegularLoanRate(double rate){
    //     Regular_Loan_Rate = rate;
    // }
    // public void setVipLoanRate(double rate){
    //     Vip_Loan_Rate = rate;
    // }
    // public void setPremiumLoanRate(double rate){
    //     Premium_Loan_Rate = rate;
    // }
    // public double getRegularLoanRate(){
    //     return Regular_Loan_Rate;
    // }
    // public double getVipLoanRate(){
    //     return Vip_Loan_Rate;
    // }
    // public double getPremiumLoanRate(){
    //     return Premium_Loan_Rate;
    // }
}
