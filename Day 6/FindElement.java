
public class FindElement {
    public static void main(String[] args) {

        int array[][] = {
            {1, 2},
            {3, 4},
            {5, 6}
        };

        int find = 4;
        boolean found = false;

        for(int i = 0; i < array.length; i++) {
            for(int j = 0; j < array[0].length; j++) {

                if(array[i][j] == find) {
                    System.out.println("Element Found");
                    System.out.println("Row: " + i);
                    System.out.println("Column: " + j);
                    found = true;
                }
            }
        }

        if(!found) {
            System.out.println("Element Not Found");
        }
    }
}
