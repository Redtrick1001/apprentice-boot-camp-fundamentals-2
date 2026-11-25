package cartrader;

public class Billing {
    private final int DEALER_RATE = 50;
    private final int PRIVATE_RATE = 20;
    private final int ADDITIONAL_MODS_RATE = 10;

    public double calculateBill(int numberOfAds, int numberOfMods, SellerType sellerType){
        return switch (sellerType) {
            case DEALER -> (numberOfAds * DEALER_RATE) + (numberOfMods * ADDITIONAL_MODS_RATE);
            case PRIVATE -> (numberOfAds * PRIVATE_RATE) + (numberOfMods * ADDITIONAL_MODS_RATE);
        };
    }
}
