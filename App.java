package com.example;

public class App {
    public static void main(String[] args) {
        System.out.println("Hello Kubernetes! CI/CD Pipeline Working!");
        System.out.println("Largest three numbers: " + getLargestThree());
    }
    
    public static String getLargestThree() {
        int[] numbers = {10, 4, 3, 50, 23, 90};
        for (int i = 0; i < numbers.length; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] < numbers[j]) {
                    int temp = numbers[i];
                    numbers[i] = numbers[j];
                    numbers[j] = temp;
                }
            }
        }
        return "[" + numbers[0] + ", " + numbers[1] + ", " + numbers[2] + "]";
    }
}