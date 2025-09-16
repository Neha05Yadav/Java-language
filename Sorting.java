import java.util.*;
public class Sorting {
   /*  public static void bubbleSort(int arr[]){            // Bubble sort
        for(int turn=0; turn<arr.length-1; turn++){
            for(int j=0; j<arr.length-1-turn; j++){
                if(arr[j] < arr[j+1]){
                    //swap
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
    }
     public static void printArr(int arr[]){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+ " ");
        }
        System.out.println();
    }*/
         public static void selectionSort(int arr[]){
           for(int i=0; i<arr.length; i++){
            int minPos = i;

            for(int j=i+1; j<arr.length; j++){
                if(arr[minPos] > arr[j]){
                    minPos = j;
                }
            }
            int temp = arr[i];           //swap
            arr[i] = arr[minPos];
            arr[minPos] = temp;  
        }
    }
       /*  public static void insertionSort(int arr[]){
          for(int i=1; i<arr.length; i++){
            int curr =arr[i];
            int prev = i-1;
            // finding out the currant position
            while(prev >=0 && arr[prev] < arr[curr]){
                arr[prev+1] = arr[prev];
                prev--;
            }
            // insertion
            arr[prev+1] = arr[curr];
        }
    }*/
    
    public static void main(String args[]){
        int arr[] = {3,6,2,1,8,7,4,5,3,1};
       // bubbleSort(arr);
        selectionSort(arr);
       // insertionSort(arr);
        printArr(arr);
        

    }
    
}
