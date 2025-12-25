package Basics ;
import java.util.*;
class A9_while_loop{
    public static void main(String[] args) {
    
        Scanner sc = new Scanner(System.in);

        // hello world 10 times using  while loop

      int counter = 0 ;   
        while(counter <=  10){
            System.out.println("hello world");
            counter++;
        }

        // printing 0 to 10 numbers using while loop

        int i=0;
        while (i<=10){
            System.out.println(i);
            i++;
        } 

        // printing 1 to n numbers using while loop 

       int counter2 = 1;
        System.out.println("enter the value of last number :");
       
        int num = sc.nextInt(); 
        while (counter2 <= num){
            System.out.println(counter2);
            counter2++;
        }

        // printing 10 to 0 numbers using while loop

         int a = 10 ;
            while (a>=0){
            System.out.println(a);
            a--;
        }

        // printing the sum of first n numbers
        
        int sum = 0;
        int counter3 = 0;
        System.out.println("enter the value of n :");
        int n =sc.nextInt();

        while(counter3 <= n){
            sum = sum+counter3;
            counter3++;
        }
        System.out.println(sum);
    }
}