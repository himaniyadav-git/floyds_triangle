package floydTriangle;
import java.util.Scanner;

public class floyds_triangle {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of rows : ");
        int row = sc.nextInt();

        floyds_triangle_pttrn(row);
    }

    public static void floyds_triangle_pttrn(int n){
        int num = 1;
        for(int i = 1; i <= n; i++){

            for(int j = 1; j <=  i; j++){
                System.out.print(num+ " ");
                num++;
            }
           
            System.out.println();
        }
    }
}
