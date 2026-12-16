import java.util.Scanner;
class Armstrong {
    public static void main(String[] args) {
        int num,temp,sum=0,len=0;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        temp = num;
        while (temp > 0) {
            int digit = temp % 10;
            len++;
            temp = temp / 10;
        }

        while (original > 0) {
            int digit = original % 10;
            sum += (int) Math.pow(digit,len);
            origina = original / 10;
        }

        if (num == sum) {
            System.out.println(num+" is a Armstrong Number");
        } else {
            System.out.println(num+ " is Not an Armstrong Number");
        }
    }
}
