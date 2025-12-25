package Basics ;
import java.util.*;
public class A12_Loops_assingment {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner (System.in);

        // question 2 

        System.out.print(" enter the total numbers of integers : ");
        int set = sc.nextInt();
        int even_sum= 0;
        int odd_sum= 0;
        for(int i= 0; i<set; i++){
            System.out.println("enter the number : ");
            int num = sc.nextInt();
            if(num%2 == 0){
                even_sum = even_sum + num;
            }
            else 
                odd_sum = odd_sum +num;
        }
        System.out.println("sum of even integers is : "+ even_sum);
        System.out.println("sum of odd integers is :  "+ odd_sum+"\n");

        // question 3 

        System.out.println("enter the number for calculating factorial : ");
        int number = sc.nextInt();
        int fact = 1;
        for( int i=1; i<=number; i++){
            fact = fact*i;
        }
        System.out.println( "factorial of "+ number + " = "+ fact);

        //question 4 

        System.out.print("enter the number for multiplication table : ");
        int n = sc.nextInt();
            for( int i= 1; i<=10; i++){
                System.out.println(n + "*"+ i + " = "+ n*i);
            }
    }
}