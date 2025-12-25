package Basics ;
public class A13_Prime {

    public static boolean isPrime(int n){  // function to check a prime number 
        boolean isPrime = true;
        // corner case :2 (2 is always prime)
        if(n==2){
            isPrime= true;
        }
        // only for n>2 (if a number is only divisible by 1 and number itself then it is a prime no.)
        // that's why we are not checking for 1 and n , we are checking on n>2 to n-1 
        // till n-1 there would factors a number who will be repeating and ofcourse they are factor of those number
        // they are not prime so we take underroot of n 

        for(int i=2 ; i<=Math.sqrt(n); i++){ 
            if(n%i == 0){
                isPrime = false; 
            }
        }
        return isPrime;
    }
    public static void primesInRange(int n){

        for(int i=2; i<=n; i++){
           if(isPrime(i)){            //  if true then the number is prime and printing it else not
            System.out.println(i);
           } 
        }
    }
public static void main(String[] args) {
       primesInRange(20);                //check prime 1 to 20
    }
}