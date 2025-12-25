package Basics;

public class A15_Function_1 {

    public static void swap(int a, int b, int temp) { // copies of arguments (parameers or formal parameters)

        temp = b;
        b = a;
        a = temp;
        System.out.println("new value (after swap) of a : " + a); // swapped values will be printed
        System.out.println("new value (after swap) of b : " + b);

    }

    public static void main(String[] args) {
        int a = 5;
        int b = 4;
        int temp = 0;
        System.out.println("initial value of a : " + a);
        System.out.println("initial value of b : " + b);
        System.out.println();
        swap(a, b, temp); // (arguments or actual parameters)
        System.out.println();
        System.out.println("real value of a : " + a);
        System.out.println("real value of b : " + b);

        /*
         * call by value : the copies of actual parameter are given to the function , so
         * any change/operation
         * which is performed on the actual parameters remain in that function not in
         * the main function. above is an
         * example of call by value . in java function call is based on call by value
         * not on call by refrence .
         */

    }
}
