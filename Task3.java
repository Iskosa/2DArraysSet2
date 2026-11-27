package D2ArraysSet2;

import java.util.Scanner;

public class Task3 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        int count = 0;
        int [] numbers = new int[8];
        for(int i = 0;i<numbers.length;i++){
            System.out.println("Enter a number №" + (i+1)+": ");
            numbers[i] = scanner.nextInt();
        }
        for(int el : numbers){
            if(el>=10 && el<=20){
                count++;
            }
        }
        System.out.println(count);
    }
}