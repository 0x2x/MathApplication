package org.yearup;

public class Main {
    static void main() {
        int bobSalary = 422;
        int garySalary = 500;
        int moreMoney = Math.max(bobSalary, garySalary);
        System.out.println("The highest salary is..." + moreMoney);

        int carPrice = 25_000; // setting variable for 25,000
        int truckPrice = 15_000; // setting variable for 15,000
        int smallestAmount = Math.min(carPrice, truckPrice);
        System.out.println("The smallest amount is " + smallestAmount);
        //        int carRadius = Math



        // get square root with powers
        double DistancePoint =  Math.sqrt(Math.pow(5 - 85,2) + Math.pow(10 -50, 2));
        System.out.println("Distance between points (5,10) and (85,50): " + DistancePoint);


        // random varaible between 0 and 1
        // convert double to int to remove decimals.
        int randomNumber = (int) Math.round(Math.random());
        System.out.println("Random number is " + randomNumber);
    }
}
