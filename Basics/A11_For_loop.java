package Basics ;
import java.util.*;
public class A11_For_loop {
    public static void main(String[] args) {

         Scanner sc = new Scanner(System.in);

        // printing message n number of times  

        System.out.print("enter value of n :");
        int n = sc.nextInt();
        for(int i =1; i<=n ; i++){
            System.out.println("hello world");
        }

        // printing square patterns 

        System.out.println("enter the number of stars for star length :");
        int s = sc.nextInt();
        for(int i =1; i<=s; i++){
            System.out.println("****");
        }

        // printing reverse of a number (not storing it)

        System.out.println("the number is : 10899");
        System.out.print("the reverse of number is : ");
        int num = 10899;
        while(num>0){
            int lastdigit = num%10;
            System.out.print(lastdigit);
            num = num/10; //num/=10;
        }
        System.out.println("\n");

        // printing reverse using for loop 

        System.out.print("printing reverse using for loop !! \n");
        System.out.print("the reverse of the above number is : ");
        for( int number = 10899   ; number >0 ; number/=10){
            int ld = number%10;
            System.out.print(ld);
        }
        System.out.println("\n");

        // method 2 : reverse of a number and storing it in a new variable

        System.out.println("printing revesrse using 2nd method !!");
        int numm = 10899;
        int rev = 0 ; 
        while(numm>0){
            int lasttdigit = numm%10;
            rev = (rev*10) + lasttdigit;
            numm/=10;
        }
        System.out.print("the reverse of the above number is : ");
        System.out.println(rev);
    }
}

/*  n%10 gives the last digit of n 
    n/10 gives the number after removing the last digit
     rev= rev*10+lastdigit means shifting the previously entered number by one place
    i.e ones to tens...and in subsiquent iteration new digit is entered at the ones place and 
    previously entered digit would be shiffted by one place */