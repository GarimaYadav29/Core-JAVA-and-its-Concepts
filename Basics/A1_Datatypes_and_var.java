package Basics ;
public class A1_Datatypes_and_var{
    public static void main(String[] args) {

        // defining data types and variables 
        char ch ='a';
        boolean b = true;
        int num = 2;
        int num2 = 4;
        float f = 0.1f ; /*  default value of float is 0.0f 
                         so we have to append f while defining float otherwise it save as double.*/
        
        System.out.println("--------printing the value of all the variable defined initially----------");
        System.out.println("ch = " + ch);
        System.out.println( "b = " + b);
        System.out.println("num = "+ num);
        System.out.println("num2 = " +num2);
        System.out.println("f = " + f);

        // changing the values of variables 
        ch ='h';
        b= false;
        num = 3;
        num2 = 5;
        f= 0.9f;

        // here value of num will also be to given num2  
        // means value of num will be copied to num2 variable
        num2=num;
        System.out.println("--------printing the value of all the variable after changing there values ----------");
        System.out.println("ch = " + ch);
        System.out.println( "b = " + b);
        System.out.println("num = "+ num);
        System.out.println("num2 = " +num2);
        System.out.println("f = " + f);

        System.out.println("---------printing the value of variable after giving value of num to num2----------");
        System.out.println( "num = " + num);    // here both will give same output i.e 3
        System.out.println("num2 = "+ num2);
    }   
}