import java.util.*;
public class loops {
    public static void main(String args[]){
       Scanner sc = new Scanner(System.in);
        /*  int counter = 0;                               // while loops basic
       while(counter < 100){
        System.out.println("hello world");
        counter++;
       }

       System.out.println("printed hello world 100x");*/
       
       
       
        /*  int counter = 1;                  // print number from 1 to 10
        while(counter <= 10){
            System.out.println(counter);
            counter++;
        }*/


       /*  int n = sc.nextInt();                   // print number from 1 to n 
        int counter = 1;
        while(counter <= n){
            System.out.println(counter + " ");
            counter++;                           // ydi ye line hta dw to infinite loop bn jayegi
        System.out.println();
        }*/


       /*  int n = sc.nextInt() ;                  // print sum of first n natural numbers
        int sum = 0;
        int i = 1;
        while(i <= n){
          sum += i;
          i++;  
        }
        System.out.println(sum);*/ 
        
        


                          // for loops

       /*  for(int i=1;i<=10;i++ ){
            System.out.println("hello world");
        }*/

                        // print square pattern

       /*  for(int line=1; line<= 4; line++ ){                     
            System.out.println("* * * *");
        }*/


                          // print reverse of a number
       /* int n = 10899;
        while(n > 0){
            int lastdigit = n % 10;
            System.out.println(lastdigit);
            n = n / 10;
        }
        System.out.println();*/
        
        
                    // reverse the given number
        
       /*int n = 10899;             
       int rev =0;
       while(n > 0){
            int lastdigit = n % 10;
            rev = (rev*10) + lastdigit;
            n = n / 10;
       }
       System.out.println(rev);*/



                  // do while loop

       
       /*  int counter = 1;
        do{
            System.out.println("hello world");
            counter++;
        }         
        while(counter <= 5);*/


                               //break statement
        
       /*  for(int i=1; i<=5;i++){
            if(i==3){
                break;
            }
            System.out.println(i);
        } */
       
       
      /*  do{                                              // keep entering numbers till user enters a multiple of 10
            System.out.println("enter yout number :");
            int n = sc.nextInt();
            if(n % 10== 0){
                break;
            }
            System.out.println(n);
        }while(true);*/


        /*for(int i = 1;i<=5;i++){           // continue statement
            if(i==3){
                continue;
            }
            System.out.println(i);
        }*/

        /*do{                                   // skip the multiples of 10 number
           System.out.println("enter yout number :");
           int n = sc.nextInt();
           if(n % 10== 0){
            continue;
           }
           System.out.println(n);
        }while(true);*/



        int n = sc.nextInt();           //prime or not
        if(n == 2){
            System.out.println("n is prime");
        }else{
        boolean isprime = true;
        for(int i=2; i<=n-1; i++){
            if(n % 2 == 0){  // n is multiple of i (i not equal to 1 or n)
               isprime = false;
            }        
        }
        if(isprime == true){
            System.out.println("n is prime");
        }else{
            System.out.println("n is not prime");
        }
            
        }
    }
}
