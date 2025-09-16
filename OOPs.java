import java.util.*;
public class OOPs {
    public static void main(String args[]){

      Student s1 =new Student();
      s1.schoolName = "jmv";

      Student s2 = new Student();
      System.out.println(s2.schoolName);

      Student s3 = new Student();
      s3.schoolName ="abc";       

      //Horse h= new Horse();
      //h.eat();
      //h.walk();
     // Chicken c = new Chicken();
      //c.walk();
      //c.eat();
     // Dear d = new Dear();
      //d.eat();

     // Calculator calc =new Calculator();
      //System.out.println(calc.sum(1,3));
      //System.out.println(calc.sum((float)1.2,(float)1.3));
      //System.out.println(calc.sum(1,4,6));
          //Fish shark=new Fish();
          //shark.eat();

        //  Dog dobby = new Dog();
          //dobby.eat();
          //dobby.legs = 4;
          //System.out.println(dobby.legs);
      }
}

class Student{
  String name;
  int roll;

  static String schoolName;          // static  keyword

  void setName(String name){
    this.name = name;
  }

  String getName(){
    return this.name;
  }
}



/*abstract class Animal{                //Abstract classs
  void eat(){
    System.out.println("animal eats");
  }

  abstract void walk();
}

class Horse extends Animal{
  void walk(){
    System.out.println("walks on 4 legs");
  }
}

class Chicken extends Animal{
  void walk(){
    System.out.println("walks on 2 legs");
  }
}*/

/*class Animal{
  void eat(){
    System.out.println("eats anything");
  }
}

class Dear extends Animal{
  void eat(){
    System.out.println("eats grass");
  }
}*/

/*class Calculator{                    //FUNCTION OVERLOADING
    int sum(int a,int b){
        return a+b;
   
    }
    float sum(float a, float b){
        return a+b;
    }
      
    int sum(int a, int b, int c){
        return a+b+c;
    }
      
}*/

      /*  Pen p1 = new Pen();    //  created a pen object called p1
       p1.setColor("Blue");
       System.out.println(p1.color);
       p1.setTip(5);
       System.out.println(p1.tip);

    }
}*/

       /*BankAccount myAcc = new BankAccount();
       myAcc.username = "Neha";
       myAcc.setPassword("abcdefgh");*/
        

      /*Student s1 = new Student("Neha");
      System.out.println(s1.name);
       s1.name = "Neha";
       s1.roll = 456;
       s1.password = "abcd";
    }
} */
       
      // Fish shark = new Fish();
       //shark.eat();

   // }
        
//}

      /*class Animal{
          String color;

          void eat(){
            System.out.println("eats");
          }

          void breathe(){
            System.out.println("breathes");
          }
      }

      class Fish extends Animal{
        int fins;

        void swim(){
            System.out.println("swims in water");
        }
      }*/

/*class Student{
    String name;
    int roll;


    Student(String name){
      this.name = name;
      System.out.println();
    }
}*/

    /*class BankAccount{
        public String username;
        private String password;
        public void setPassword(String pwd){
            password = pwd;
        }
    }*/

/*class Pen{
     String color;
     int tip;  
     
     void setColor(String newColor){
        color = newColor;
     }

     void setTip(int newTip){
        tip = newTip;
     }

}*/


// inheritance 
//base class
   /*  class Animal{
      String color;
      void eat(){
        System.out.println("eats");
      }

      void breathe(){
        System.out.println("breathes");
      }
}


    class Mammal extends Animal{              //multilevel inheritance
      int legs;

    }

    class Dog extends Mammal{
       String bread;
    }*/

//derived class

   // class Fish extends Animal{
     // int fins;

      //void swim(){
       // System.out.println("swims in water");
      //}
//}
    

