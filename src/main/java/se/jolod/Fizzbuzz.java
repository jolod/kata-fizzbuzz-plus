package se.jolod;

public class Fizzbuzz {
    public static String fizzbuzz(int input) {
        if (input % 3 == 0) {
            if (input % 5 == 0) {
                return "Fizzbuzz";
            }
            else {
                return "Fizz";
            }
        }
        else if (input % 5 == 0) {
            return "Buzz";
        }

        return String.valueOf(input);
    }
}
