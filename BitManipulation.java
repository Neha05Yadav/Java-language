import java.util.*;
public class BitManipulation {
    public static void oddOrEven(int n ){
        int bitMask = 1;
        if((n & bitMask) == 0){
            System.out.println("even number");

        }else{
            System.out.println("odd number");
        }


    public static int getIthBit(int n ,int i){
        int bitMask = 1<<i;
        if((n & bitMask) == 0){
            return 0;
        }else{
            return 1;
        }
    }
    public static int setIthBit(int n , int i){
        int bitMask = 1<<i;
        return n | bitMask;
    }
    public static int clearIthBit(int n ,int i){
        int bitMask = ~(1<<i);
        return n & bitMask;
    }
    public static int updateIthBit(int n ,int i, int newBit){
        if(newBit == 0){
            return clearIthBit(n,i);
        }else{
            return setIthBit(n,i);
        }
    }
    public static int clearIBits(int n, int i){
         int bitMask =(~0)<<i;
         return n & bitMask;
    }
    public static int fastExpo(int a, int n){
        int ans = 1;
        while(n>0){
            if((n & 1) != 0){
               ans = ans * a; 
            }
            a = a * a;
            n = n>>1;
        }
        return ans;
    }
    public static void main(String args[]){
          /*  System.out.println(5 & 6);           // binary AND
            System.out.println(5 | 6);          //binary OR
            System.out.println(5 ^ 6);          // binary XOR
            System.out.println(~0);            //binary ONEs complememnt
            System.out.println(5<<2);         // binary left shift
            System.out.println(6>>2);*/        // binary right shift

           /*  oddOrEven(3);
            oddOrEven(11);
            oddOrEven(14);*/
           // System.out.println(clearIBits(15, 2));
              System.out.println(fastExpo(5, 3));

    }
    
}
