package Basics ;
import java.util.Scanner;
public class A16_Function_2 {

    public static int Factorial(int n){ 
        int fact = 1;
        for(int i=1; i<=n; i++){
            fact = fact*i;
        }
        return fact;
    }

    public static int bincoff(int n , int r){
      int n_fact = Factorial(n);
      int r_fact = Factorial(r);
      int n_minus_r_fact = Factorial(n-r);
      int bincoff = n_fact / (r_fact*n_minus_r_fact);
      return bincoff;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // to calculate factorial of n 

        System.err.print("enter the number to calculate factorial : ");
        int num = sc.nextInt();
        System.err.println("the factorial of "+ num +" is " + Factorial(num));

        // to calculate binomial cofficient (NcR value in PnC)

        System.err.print("enter the value of n : ");
        int n = sc.nextInt();
        System.err.print("enter the value of r : ");
        int r = sc.nextInt();
        System.err.println("the value of " +n+"C"+r+ " is "+bincoff(n,r));
    }
}
   
