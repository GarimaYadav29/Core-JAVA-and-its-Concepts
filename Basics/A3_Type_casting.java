package Basics ;
public class A3_Type_casting {

    // type casting between char and integer
    public static void main(String[] args){

        char a ='{';
        char b ='/';
        System.out.println((int)a);
        System.out.println((int)b);
        char c = (char)(a-b);
        System.out.println(c);
    }
    
}