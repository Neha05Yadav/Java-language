public class Patterns {
  /*  public static void hollow_rectangle(int totRows, int totCols){
           for(int i=1; i<=totRows; i++){
              for(int j=1; j<=totCols; j++){
                if (i==1 || i == totRows || j ==1 || j == totCols){
                   System.out.print("*"); 
                }else{
                    System.out.print(" ");
                }
              }
              System.out.println();
           }
    }*/
    public static void butterfly(int n ){
        for(int i=1; i<=n; i++){
           for(int j=1; j<=i; j++){
                 System.out.print("*");
           } 
           for(int j=1; j<=2*(n-1); j++){
              System.out.print(" ");
           }
           
           for(int j; j<=i; j++){
              System.out.print("*");
           }
        }
           // 2nd half
        for(int i=n; i>=1; i-- ){
            for(int j=1; j<=i; j++){
                System.out.print("*");
          } 
          for(int j=1; j<=2*(n-1); j++){
             System.out.print(" ");
          }
          
          for(int j; j<=i; j++){
             System.out.print("*");
         }
       }


        

    
    public static void main(String args[]) {
       // hollow_rectangle(4,5); 

        butterfly(4);


    }
}
