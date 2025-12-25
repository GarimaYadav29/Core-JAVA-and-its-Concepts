package Basics ;
import java.util.*;
public class A2_Datatypes_and_var_assingment {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // question 1 

        System.out.print("enter first number : ");
        int num1 = sc.nextInt();
        System.out.print("enter second number : ");  
        int num2 =sc.nextInt();
        System.out.print("enter third number : ");    
        int num3 = sc.nextInt();

        int avg = (num1+num2+num3)/3 ;
        System.out.println("average = "+ avg);

        // question 2 

        System.out.print("enter the value of side of square :");
        int side = sc.nextInt();
        int area = side*side;
        System.out.println("area of square= " + area);

        // question 3 
        
        System.out.print("enter the price of pencil :");
        float pencil = sc.nextFloat();
        System.out.print("enter the price of eraser :");
        float eraser = sc.nextFloat();
        System.out.print("enter the price of pen :");
        float pen = sc.nextFloat();

        float bill = pencil + eraser + pen ;
        System.out.println(" total bill= "+ bill +  0.18f);
    }
}