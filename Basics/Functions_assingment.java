package Basics ;
import java.util.*;

public class Functions_assingment{

        //question 1 
    public static void calavg(int a , int b, int c){
        int avg= 0;
        avg = (a+b+c)/3;
        System.out.println("average is : "+ avg);
    }

       // question 2 
    public static Boolean isEven (int num ){
        if(num%2==0){
           return true;
        }
        else{
            return false ;
        }
    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a ,b,c;
        calavg(4,5,6); // question 1 

        System.out.print("enter the number to even/odd : ");    // question 2 
        int num = sc.nextInt();
            if(isEven(num)) {
                System.out.println("Number is even");
            }
            else{
            System.out.println("Number is odd");
            }   
    }
}