package loyaltypointscheme;

public class LoyaltyCard {

    private int numberOfPoints;

    /// @param amount the amount of money spent
    /// @return a voucher if point total gose over 5000
    /// @throws IllegalArgumentException thrown when `amount` is less than zero
    public String calcPoints(double amount) throws IllegalArgumentException {
        double output;
        if (amount < 0 ) {
            throw new IllegalArgumentException("Amount must greater than or equal to zero to receive points");
        } else if (amount > 100) {
            output =  ((amount - 100) * 2) + 100;
        } else {
            output = Math.floor(amount);
        }

        numberOfPoints += (int) output;
        if (numberOfPoints >= 5000) {
            numberOfPoints -= 5000;
            return "here is a voucher (VOUCHER £50)";
        }
       return "";
    }

    public int getNumberOfPoints() {
        return numberOfPoints;
    }
}
