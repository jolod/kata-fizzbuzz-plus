package se.jolod;

import java.util.stream.IntStream;

public class Main {
    public static void main(String[] args) {
        IntStream.rangeClosed(1, 105).forEach(i -> System.out.println(Fizzbuzz.fizzbuzz(i)));
    }
}
