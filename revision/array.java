//  Write a Java program that uses an array to store a set of numbers entered by the user. The program should display all the numbers stored in the array, determine and display the minimum number, and calculate and display the sum of all the numbers in the array. 

import java.util.Scanner;
public class array {

public  static void main(String [] args){
    Scanner input = new Scanner(System.in);

    System.out.println("Enter the number of elements: ");
    int size = input.nextInt();
    //input.nextInt() is to get the integer from the user
    //input.nextDouble() is for double
    // input.next() is for single String
    // input.nextLine() is full sentence
    // input.nextBoolean() is for a boolean

    double[] numbers = new double[size];
    double sum = 0;
    
    for (int i = 0; i<size; i++){
        System.out.println("Enter a number " + (i+1) + ": ");
        numbers[i] = input.nextDouble();
    }

    double minimum = numbers[0];

    for (int i = 0; i<size; i++){
        System.out.println(numbers[i]);
        sum = sum + numbers[i];

        if (numbers[i]<minimum){
            minimum = numbers[i];
        }

    }

    System.out.println("Sum: " +sum);
    System.out.println("Minimum: "+minimum);
    input.close();



}

}
