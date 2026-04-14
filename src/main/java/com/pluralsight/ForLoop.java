package com.pluralsight;

public class ForLoop {
    public static void main(String[] args) throws InterruptedException {
        for (int counter = 0; counter <= 10; counter++) {
            Thread.sleep(1000);
            System.out.println(counter);
        }
        System.out.println("Launch!!\uD83D\uDE80");
    }
}
