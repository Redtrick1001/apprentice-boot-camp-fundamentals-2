package loyaltypointscheme;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LoyaltyCard {

    private int numberOfPoints;
    private final Map<LocalDate, List<Integer>> log = new HashMap<>();

    /// @param amount the amount of money spent
    /// @return a voucher if point total gose over 5000
    /// @throws IllegalArgumentException thrown when `amount` is less than zero
    public String updatePoints(double amount) throws IllegalArgumentException {
        double output;
        if (amount < 0 ) {
            throw new IllegalArgumentException("Amount must greater than or equal to zero to receive points");
        } else if (amount > 100) {
            output =  ((amount - 100) * 2) + 100;
        } else {
            output = Math.floor(amount);
        }

        addLog(LocalDate.now(), (int) output);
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

    public Map<LocalDate, List<Integer>> getLog() {
        return Map.copyOf(log);
    }

    public void removePointsByDate(LocalDate date) {
        log.remove(date);
    }

    private void addLog(LocalDate date, int numberOfPoints) {
        if (log.containsKey(date)) {
            log.get(date).add(numberOfPoints);
        } else {
            List<Integer> logValues = new ArrayList<>();
            logValues.add(numberOfPoints);
            log.put(date, logValues);
        }
    }


}
