package Basics ;
import java.util.*;
public class A7_Cond_stt_assingment {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        // question 1

        System.out.print("enter the number to be checked : ");
        int number = sc.nextInt();
        if(number>0){
            System.out.println("its a positive number !");
        }
        else{
            System.out.println("its a negative number !");
        }

        // question 2 
        System.out.println("enter the temrature : ");
        double temp = sc.nextDouble();
        if(temp>100){
            System.out.println("You have a fever !");
        }else{
            System.out.println("You don't have a fever :)");
        }

        //question 3 

        System.out.println("Enter week number(1-7): ");
        int week=sc.nextInt();
        switch(week){
            case 1:System.out.println("Monday");
            break;
            case 2:System.out.println("Tuesday");
            break;
            case 3:System.out.println("Wednesday");
            break;
            case 4:System.out.println("Thursday");
            break;
            case 5:System.out.println("Friday");
            break;
            case 6:System.out.println("Saturday");
            break;
            case 7:System.out.println("Sunday");
            break;
            default:System.out.println("!! error !! enter a valid day number !! ");
        }

        // question 5 

        System.out.print("Input the year: ");
        int year=sc.nextInt();
        boolean x = (year%4) ==0;
        boolean y = (year%100) !=0;
        boolean z = ((year%100==0) && (year%400==0));
        if(x && (y||z)) {
            System.out.println(year+" is a leap year");
        }else{
            System.out.println(year+" is not a leap year");
        }

        // my code for question 5 
        
        System.err.print("enter the year :- ");
        int years = sc.nextInt();

        if(year%4 == 0){

            if(year%100 == 0){

                if(year%400 == 0){
                    System.err.println("its a leap year !!");
                }else{
                    System.err.println("not a leap year :/");
                }
            }else{
                System.err.println("its a leap year !!");
            }
        }else{
            System.err.println("not a leap year :/ ");
        }
    }
}