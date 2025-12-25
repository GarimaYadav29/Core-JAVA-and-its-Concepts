package Basics ;
import java.util.*;
public class A8_Continue_break {

    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);

// break keyword : display number entered by user till multiple of 10 comes,at multiple of 10 loop ends (break)
       do{
            System.out.print("enter any number : ");
            int number = sc.nextInt();
                if(number%10 == 0){
                    System.out.println("you have entered multiple of 10 !! loop ends!! ");
                    break;
                }
            System.out.println(number);
       }while( true);
       System.out.println("\n");

// continue keyword : display number entered by user except multiple of 10 (loop will skip multiple of 10)

        do{
            System.out.print("enter any number : ");
            int num = sc.nextInt();
                if(num%10 == 0){
                    System.out.println("you entred multiple of 10 !! skip it !!");
                    continue;
                }
            System.out.println(num);
        }while(true);
    }
}