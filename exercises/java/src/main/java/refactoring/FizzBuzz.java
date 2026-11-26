package refactoring;

public class FizzBuzz {

    private int fizzCounter;
    private int buzzCounter;

    public String doFizzBuzz() {
        StringBuilder output = new StringBuilder();
        final int MAX_VALUE = 100;
        for (int i = 0; i < MAX_VALUE; i++) {
            output.append(checkNumber(i)).append(" ");
        }
        return output.substring(0, output.length() - 1);
    }

    private String checkNumber(int number) {
        fizzCounter++;
        buzzCounter++;
        final int FIZZ = 3;
        final int BUZZ = 5;
        boolean countedThreeTimes = fizzCounter == FIZZ;
        boolean countedFiveTimes = buzzCounter == BUZZ;
        String output = countedThreeTimes || countedFiveTimes ?
                "" :
                String.valueOf(number + 1);
        if (countedThreeTimes) {
            output += fizz();
        }
        if (countedFiveTimes) {
            output += buzz();
        }
        return output;
    }

    private String buzz() {
        buzzCounter = 0;
        return "Buzz";
    }

    private String fizz() {
        fizzCounter = 0;
        return "Fizz";
    }
}
