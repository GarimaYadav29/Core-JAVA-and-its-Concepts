package Basics ;
public class A5_Operators_assingment {
    public static void main(String[] args) {
            
           // question 1 

          int x1 = 2, y1 = 5;
            int exp1 = (x1 * y1 / x1);
            int exp2 = (x1 * (y1 / x1));
            System.out.println(exp1);
            System.out.println(exp2);

            // question 2 
    
            int x2 = 200, y2 = 50, z2 = 100;
            if(x2 > y2 && y2 > z2){
                System.out.println("Hello");
            }
            if(z2 > y2 && z2 < x2){
                System.out.println("Java");
            }
            if((y2+200) < x2 && (y2+150) < z2){
                System.out.println("Hello Java");
            }

            //question 3 
    
            int x3, y3, z3;
            x3 = y3 = z3 = 2;
            x3 += y3;
            y3 -= z3;
            z3 /= (x3 + y3);
            System.out.println(x3 + " " + y3 + " " + z3); 

            // question 4 
    
           int x4 = 9, y4 = 12;
            int a4 = 2, b4 = 4, c4 = 6;
            int exp = 4/3 * (x4 + 34) + 9 * (a4 + b4 * c4) + (3 + y4 * (2 + a4)) / (a4 + b4*y4);
            System.out.println(exp); 
        }
}