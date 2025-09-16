public abstract class pattern {
    public static void main(String args[]){

       /*for(int line=1; line<=1; line++){            // print the star pattern
          for(int star=1; star<=line; star++){
             System.out.print("*");
          }   
          System.out.println();
          
        }*/
        
        /*int n =4;                      // print inverted star
        for(int i=1; i<=4; i++){
            for(int j=1; j<=(n-i+1); j++){
                System.out.print("*");
            }
            System.out.println();
        }*/
            
        /*int n =7;
        for(int line=1; line<=n; line++){
            for(int number=1; number<=line; number++){
                System.out.print(number);
            }
            System.out.println();
        }*/


        int n =4;
        char ch='A';
        for(int i =1; i<=n;i++){
            for(int chars=1; chars<=i; chars++){
                System.out.print(ch);
                ch++;
            }
            System.out.println();
        }

    }
}
