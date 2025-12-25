package Basics ;
public class A4_Type_conversion {
    public static void main(String[] args) {
        
        long num = 5678;
      //  int num2 = num; // this will give error of lossy conversion 

      int num3 = 4567;    // this wont give any error , as size of long is more than int 
      long num4 = num3;

      System.out.println(num4);

    }
}
