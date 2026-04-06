package Array;

public class Array2DAddition {
    static void main() {
        int rows=2, columns =3;
        int [][] firstMatrix={{3,5,6},{2,4,7}};
        int [][] secondMatrix={{3,3,4},{2,8,4}};

        //Adding Two marices
        int[][] sum = new int[rows][columns];
        for(int i=0;i<rows;i++){
            for(int j=0;j<columns;j++){
              sum[i][j] =firstMatrix[i][j]+secondMatrix[i][j];
            }
        }
        System.out.println("Sum of two matrices is :");
        for(int[] row: sum){
            for(int column : row){
                System.out.print(column + "   ");
            }
            System.out.println();
        }
    }
}
