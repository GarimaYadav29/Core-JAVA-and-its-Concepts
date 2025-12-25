package Basics ;
public class A14_Basic_patterns {
    public static void main(String[] args) {
            
        for(int lines = 1; lines <= 4; lines++){
            for(int stars = 1; stars <= lines; stars++){
                System.out.print("*");
            }
            System.out.println();
        }
        
        // inverted star pattern 

        for(int line= 4; line >= 1; line--){
            for( int star= 1; star <= line; star++){
                System.out.print("*");
            }
            System.out.println();
        }

        // half pyramid pattern (numerical)

        for(int l= 1; l<=4; l++){
            for(int num= 1; num<=l; num++){
                System.out.print(num);
            }
        System.out.println();    
        }

        // character pattern 

        char ch= 'A';
        for(int linee= 1; linee<= 4; linee++){
             for(  int chars =1; chars<= linee; chars++ ){
                 System.out.print(ch);
                 ch++;
             }
             System.out.println();
        }
    }
}