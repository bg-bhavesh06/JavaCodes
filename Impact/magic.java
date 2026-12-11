import java.util.Scanner;

public class magic {
    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
        System.out.println("Enter the Number Example...1234,345");
        int n = scr.nextInt();
        while (n>9) {
            int sum = 0;
            while (n>0) {
            int degit = n%10;
             sum = sum+degit;
                 n = n/10;
            }
            n = sum;
        }
        if (n == 1){
            System.out.println("Magic Number");
        }else{
            System.out.println("Not a Magic Number");
        }
    }
}
