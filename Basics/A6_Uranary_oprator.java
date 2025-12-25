package Basics ;
public class A6_Uranary_oprator {
    public static void main(String[] args) {

            // pre increment : first value will be changed then used 

        System.out.println("\nThe initial value is 10 , below are the values after pre, post increment and decrement  \n");

        int a=10;
        int b = ++a;
        System.out.println("value of pre increment " + b);

            // post increment : first value will be used then changed 

        int c = 10 ;
        int d= c++;
        System.out.println( "value of post increment " + d);

            // pre decrement 
        
        int e = 10;
        int f = --e;
        System.out.println( "value of pre decrement " + f);

            // post decrement 

        int g =10;
        int h = g--;
        System.out.println( "value of post decrement " + h +" \n");
    }
}