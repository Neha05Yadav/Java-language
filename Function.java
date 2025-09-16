import java.util.*;
public class Function {
    public static void printHelloWorld(){
        System.out.println("Hello World");
        System.out.println("Hello World");
        System.out.println("Hello World");
        return;
    }
    public static void calculateSum(int a, int b ){             // parameters or formal parameters
        int sum =a + b;                                            // sum of two numbers
        System.out.println("sum is :" + sum);
    }

    public static void swap(int a, int b){
        int temp = a;
        a = b;
        b = temp;
        System.out.println(a);


    }
    public static int multiply(int a,int b){               // product of two numbers
        int product = a*b;
        return product;

    }
    public static int factorial(int n){           // factorial of number
        int f =1;

        for(int i=1; i<=n; i++){
            f =f*i;
        }
        return f;
    }

    public static int binCoeff(int n ,int r){              // binomial coefficient nCr =n!/r!(n-r)!
        int fact_n = factorial(n);
        int fact_r=factorial(r);
        int fact_nmr =factorial(n-r);

        int bincoeff = fact_n / (fact_r * fact_nmr);
        return bincoeff ;
    }

    public static int sum(int a ,int b){           // function overloading
        return a+b;
    }
    public static int sum(int a,int b, int c){
        return a+b+c;
    }

    public static boolean isPrime(int n){       // prime numbers
        boolean isPrime = true;
        for(int i=2; i<=n;i++){
            if(n % i==0){
                isPrime = false;
                break;
            }
        }
        return isPrime;
    }

    public static void binToDec(int binNum){              // decimal no 
        int myNum = binNum;
        int pow = 0;
        int decNum = 0;

        while(binNum > 0){
            int lastDigit = binNum % 10;
            decNum = decNum + (lastDigit *(int)Math.pow(2,pow));

            pow++;
            binNum = binNum/10;

        }
        System.out.println("decimal of" + myNum +" =" + decNum);

    }

    

    public static void main(String agrs[]){
       /*  Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

       printHelloWorld();             // function call
        calculateSum(a,b);*/             // arguments or actual parameters
         //swap 
        /*  int a = 5;
         int b = 4;
         swap(a, b);*/

         /*int prod = multiply(3,8);
         System.out.println(prod);
         prod = multiply(10,10);
         System.out.println(prod);
           
         System.out.println(factorial(4));*/

        // System.out.println(binCoeff(5,2));
         /*System.out.println(sum(2,4));
         System.out.println(sum(3,4));*/
         //System.out.println(isPrime(5));

         binToDec(101);


    }
}
