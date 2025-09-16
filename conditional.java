import java.util.Scanner;
public class conditional {
   public static void main(String args[]){
     // Scanner sc = new Scanner(System.in);
    /* int age = 19;
     if( age >= 18){
        System.out.println("vote");
     }
     else{
        System.out.println("not valid");
     }*/

     /*int a = 2;
     int b = 12;
     if(a >= b ){
        System.out.println(a);
     }
     else{
        System.out.println(b);
     }  */                          //   find largest no of 2

    /*int a = 21;
    if(a % 2== 0){
        System.out.println("number is even");
    } 
    else{
        System.out.println("number is odd");           // odd even find
    }*/

    /*int age = 15;
    if(age >= 18){
        System.out.println("adult");
    }
    else if(age >=13 && age <18){
        System.out.println("teeneger");
    }
    else{
        System.out.println("child");
    }*/

    //income tax calculator
    /*int income = sc.nextInt();
    int tax;
    if(income < 500000){
        tax = 0;
    }
    else if(income >= 500000 && income < 1000000){
        tax =  (int)(income* 0.2);
    }
    else{
        tax = (int) (income* 0.3);
    }

    System.out.println("your tax is : " + tax);*/



    // print the largest number of 3

    /*int a = 10;
    int b = 50;
    int c = 30;
    if(a >= b && a >= c){
        System.out.println("a is the largest number");
    }
    else if(b >= c){
        System.out.println(" b is the largest number ");
    }
    else{
        System.out.println("c is the largest number");
    }*/

   /*  int number = 5;
    //ternary operator
    String type = (number % 2 == 0)? "even" :"odd";
    System.out.println(type);*/

   
    // check if a students will pass or fail

    /*  int marks = 30;
    String type = (marks >= 33)? "pass": "fail";
    System.out.println(type);*/

    /*int number = 3;
    switch(number){
        case 1:
        System.out.println("samosa");
          break;
        case 2:
        System.out.println("burger");
          break;
        case 3:
        System.out.println("we wake up");
          break;                                           // switch statement
        default:
        System.out.println("nothing");
    }*/

    // make calculator

      Scanner sc = new Scanner(System.in);
      System.out.println("enter a :");
      int a = sc.nextInt();
      System.out.println("enter b :");
      int b = sc.nextInt();
      System.out.println("enter operator :");
      char operator = sc.next().charAt(0);

      switch(operator){
        case '+' :
        System.out.println(a+b);
           break;
        case '-' :
        System.out.println(a-b);
           break;
        case '*' :
        System.out.println(a*b);
            break;
        case '/' :
        System.out.println(a/b);
          break;
        case '%' :
        System.out.println(a%b);
           break;
    }
       



} 


}
