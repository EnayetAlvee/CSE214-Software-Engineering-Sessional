package Offline_1_2;

public class CustomerFactory {
    public static User getCustomer(String customerType) {
        switch (customerType) {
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

}
