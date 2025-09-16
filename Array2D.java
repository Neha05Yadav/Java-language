import java.util.*;
public class Array2D {
    public static void main (String args[]){
       /*  int matrix[][] = new int[3][3];
        int n = matrix.length, m = matrix[0].length;
        Scanner sc = new Scanner(System.in);
        for(int i=0; i<n; i++){
            for(int j =0; j<m; j++){
                matrix[i][j] = sc.nextInt();
            }
        }
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }*/

        int[][] arr ={
            {1, 2, 3, 4},
            {5, 6},
            {7, 8, 9}
        };

        for(int row = 0; row< arr.length; row++){
            for(int col =0; col <arr.length; col++){
              System.out.println(arr[row][col] + " ");


            }

            System.out.println();
        
        }

    }
    
}
