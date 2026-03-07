package Baitap;

public class MatrixCalculator {
    public static int sumAll (int[][] matrix){
        //todo: calculator sum of all elements
        int sum = 0;
        for (int i = 0; i< matrix.length; i++){
            for (int j=0; j<matrix.length; j++){
                sum += matrix[i][j];
            }
        }
        return sum;
    }
    public static int[] sumRows(int [][] matrix){
        //todo: Calculator sum of each row
        int [] array = new int[matrix.length];
        for (int i =0; i<matrix.length; i++){
           int sumRow = 0;
           for (int j = 0; j<matrix.length; j++){
               sumRow += matrix[i][j];
           }
           array[i] = sumRow;
        }
        return array;
    }
    public static int[] sumColumns(int [][] matrix){
        //todo: Calculator sum of each column
        int [] array = new int[matrix.length];
        for (int i=0; i< matrix.length; i++){
            int colSum = 0;
            for (int j=0; j<matrix.length; j++){
                colSum += matrix[j][i];
            }
            array[i]= colSum;
        }
        return array;
    }
    public static int findMax(int [][] matrix){
        //todo: Find maximum element
        int max = matrix[0][0];
        for (int i=0; i< matrix.length; i++){
            for(int j=0; j<matrix.length; j++){
                if (matrix[i][j] > max){
                    max = matrix[i][j];
                }
            }
        }
        return max;
    }
}
