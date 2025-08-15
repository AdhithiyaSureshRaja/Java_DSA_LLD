import java.util.*;
public class matrix_multiplication {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //matrix1
        System.out.println("Enter the 1st matrix row :");
        int row1 = sc.nextInt();
        System.out.println("Enter the 1st matrix col  :");
        int col1 = sc.nextInt();
        int mat1[][] = new int[row1][col1];
        System.out.println("Enter the elements of the 1st matrix");
        for(int i = 0 ; i<row1; i++){
            for(int j = 0; j<col1; j++){
                mat1[i][j]=sc.nextInt();
            }
        }
        //matrix2
        System.out.println("Enter the 2nd matrix row :");
        int row2 = sc.nextInt();
        System.out.println("Enter the 2nd matrix col  :");
        int col2 = sc.nextInt();
        int mat2[][] = new int[row2][col2];
        System.out.println("Enter the elements of the 2nd matrix");
        for(int i = 0 ; i<row2; i++){
            for(int j = 0; j<col2; j++){
                mat2[i][j]=sc.nextInt();
            }
        }
        if(row1!=col2 || row2!=col1){
            System.out.println("Matrix Cannot be Multiplied");
        }
        //Multiplication
        int ans[][] = new int[row1][col2];
        for(int i = 0;i<row1;++i){
            for(int j=0;j<col2;j++){
                for(int k = 0;k<col1;++k){
                    ans[i][j]+=mat1[i][k]&mat2[k][j];
                }
            }
        }
        System.out.println("The result of multiplication is: ");
        for(int i = 0;i<row1;i++){
            for(int j=0;j<col2;j++){
                System.out.print(ans[i][j]+" ");
            }
            System.out.println();
        }

    }
}
