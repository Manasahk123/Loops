import java.util.*;
public class rangeofprime {


public static void prime(int n){
 
        for(int i=2;i<=n;i++){
            if(isPrime(i)){
        System.out.print(i+" ");
        
            }
           
        }
        System.out.println();
       
    }
    public static void main(String[] args) {
       
    prime(20);
    }
}

