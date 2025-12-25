package Basics ;
import java.util.*;
public class A10_Do_while_loop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // pring messag n times using do-while loop

        int n = sc.nextInt();
        int counter=0;
        do{
            System.out.println("hello world");
            counter++;
        } while(counter < n);
    }
}
// in do while loop if enter the counter= 0 and n= 0 then also mesaage would be printed once 
// in do-while loop work is done at-least once 