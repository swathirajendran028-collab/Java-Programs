public class HallowSum{
    public static void main(String[]args){
        int a[][] = {
            {11,22,33,44},
            {10,20,30,40},
            {50,66,77,88}};
        for(int i = 0; i < a.length; i++) {
            for(int j = 0; j < a[0].length; j++) {
                 if(i == 0 || i == a.length-1 ||j == 0 || j == a[0].length-1) {
                    System.out.print(a[i][j] + "\t");
                }
                else {
                    System.out.print("\t");
                }
            }
            System.out.println();
        }
    }
}
               