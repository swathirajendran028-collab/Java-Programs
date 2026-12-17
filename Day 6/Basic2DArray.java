import java.util.Scanner;
public class Basic2DArray{
    public static void main(String[]args){
        int[][] array = new int[2][3];
        Scanner sc = new Scanner(System.in);
        for(int i = 0;i<array.length;i++){
            for(int j = 0;j<array[0];j++){
                array[i][j] = sc.nextInt();
            }

        }
        for(int i = 0;i<array.length;i++){
            for(int j = 0;j<array[0];j++){
                System.out.println(array[i][j] + " ");
            }
        }
        System.out.println(Arrays.deepToString(array));
    }
}