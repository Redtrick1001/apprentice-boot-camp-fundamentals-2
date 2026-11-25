public class Main {
    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_RED = "\u001B[31m";
    public static final String ANSI_GREEN = "\u001B[32m";

    public boolean isEligibleToVote(int age) {
        return age >= 18;
    }

    static void main() {
        // arrange
        Main main = new Main();
        int testAge = 20;
        boolean expected = true;
        // act
        boolean result = main.isEligibleToVote(testAge);
        // assert
        if (expected == result) {
            System.out.println(ANSI_GREEN + "Test passed" + ANSI_RESET);
        } else {
            System.out.println(ANSI_RED + "Test failed: Expected <%s> but got <%s>".formatted(expected, result) + ANSI_RESET);
        }
    }
}