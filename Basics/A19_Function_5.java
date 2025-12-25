// primitive datatypes are always passed by values user defined data types are always pass by refernce 

package Basics;

public class A19_Function_5 {
    static int modifyPrimitive(int num) {
        num = 20;
        System.out.println("printing the changed value using print satement i.e   " + num);
        return num;
    }

    public static void main(String[] args) {
        int x = 10; // Original variable
        System.out.println("Before modifyPrimitive: x = " + x);

        // Call modifyPrimitive and capture the returned value
        int modifiedNum = modifyPrimitive(x);

        System.out.println("Value of num (modified) returned to main: " + modifiedNum);
        System.out.println("After modifyPrimitive: x = " + x); // x remains unchanged
    }
}