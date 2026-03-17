package Offline_1_2;

public interface Service {
    //String serviceType=new String();
    public Service getService(String serviceType);
    public void printService();
    public double getInterestRate();
    public void setInterestRate(String userType);
}
