import java.util.*;
public class Arrays {
    /*public static void reverse(int numbers[]){
        int first =0, last = numbers.length-1;

        while(first < last){
            int temp = numbers[last];
            numbers[last] = numbers[first];
            numbers[first] = temp;

            first++;
            last--;
        }
    }*/
   // public static void main(String args[]){

     /*public static int binarySearch(int numbers[], int key){
        int start = 0, end = numbers.length-1;

        while(start <= end){
            int mid = (start + end) / 2;

            if(numbers[mid] == key){ //found
                return mid;
            }
            if(numbers[mid]< key){ // right
                start = mid+1;
            }else{     //left
                end = mid-1;
            }
        }
        return -1;
    }
    
    public static void main(String args[]){
        int numbers[] = {2,4,6,8,10,12,14};
        int key = 53;
        System.out.println("index for key is :" + binarySearch(numbers,key));
    }
}
    /*  public static int linearSearch(int numbers[], int key){
        for(int i=0; i<numbers.length; i++){
            if(numbers[i] == key){
                return i;
            }
        }
        return -1;
    }


    /*public static int getLargest(int numbers[]){      // find largest number
        int largest = Integer.MIN_VALUE;
        for(int i=0; i<numbers.length; i++){
            if(largest < numbers[i]){
            largest = numbers[i];
            }
        }
        return largest;
    }*/
    /*  public static void main(String args[]){
         int marks[] = new int[50];
        //int numbers[] = {1,2,3};
        Scanner sc = new Scanner(System.in);

        marks[0] = sc.nextInt();       // chem
        marks[1] = sc.nextInt();      // phy
        marks[2] = sc.nextInt();    // math

        System.out.println(marks[0]);
        System.out.println(marks[1]);
        System.out.println(marks[2]);
   // }
//}

       /*  marks[2] = 100;              // marks 2 update 
        System.out.println(marks[2]);
   // }
//}

         marks[1] = marks[1] +100;       // marks 1 me 100 add kr dega
        System.out.println(marks[1]);
    }
}

        int percentage = (marks[0] + marks[1] + marks[2]) / 3;
        System.out.println(percentage);
    }
}*/
   /*  public static void update(int marks[]){
        for(int i =0; i<marks.length; i++){
            marks[i] = marks[i] + 1;
        }
    } 
    public static void main(String args[]){
        int marks[] = {97, 98 , 99};
        update(marks);

        for(int i = 0; i<marks.length; i++){
            System.out.print(marks[i] +" ");
        }
        System.out.println();
    }
}*/

        // linear Search
   /*  public static void main(String args[]){
      int numbers[] = {2, 4, 6,8, 10, 12, 14, 16};           // find 10
      int key =54;

      int index = linearSearch(numbers, key);
      if(index == -1){
        System.out.println("Not found");
      } else{
               System.out.println("key is at index :" + index);
      }
    }
}

      // Largest number

       //int numbers[] ={1,9,8,3,5};
      // System.out.println("largest value is : " + getLargest(numbers));
     /* int numbers[] = {2,4,6,8,10,12,4};
      int key =  10;

      System.out.println("index for key is :" + binarySearch(numbers, key));*/

      /*  int numbers[] = {2,4,6,8,10};

       reverse(numbers);
       for(int i=0; i<numbers.length;i++){
           System.out.println(numbers[i]+" ");
       }
       System.out.println();
    }
}*/
   /*  public static void printPairs(int numbers[]){           // pairs of arrays
        for(int i=0; i<numbers.length;i++){
            int curr = numbers[i];
            for(int j =i+1; j<numbers.length;j++){
                System.out.println("(" + curr + "," + numbers[j] + ")");
            }
            System.out.println();
        }
    }

    public static void main(String args[]){
        int numbers[] = {2,4,6,8,10};
        printPairs(numbers);
    }
} */

    /*public static void printSubarrays(int numbers[]){      //Print Subarrays
       for(int i=0; i<numbers.length; i++){
            int start = i;
            for(int j =i; j<numbers.length;j++){
              int end = j;
              for(int k= start;k<=end;k++ ){
                System.out.println(numbers[k]+",");
              }
              System.out.println();

            }
            System.out.println();
        }

    }

    public static void main(String args[]){
        int numbers[] ={2,4,6,8,10};
        printSubarrays(numbers);
    }
}*/


    

       