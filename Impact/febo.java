import java.util.Scanner;

public class febo{
    public static void main(String[] args) {
        int num1 = 0;
        int num2 = 1;
        Scanner scr = new Scanner(System.in);
        System.out.println("Fibonaki Series...");
        System.out.print("Give the End Rande =: ");
        int n = scr.nextInt();
        for (int i=0; i<=n; i++){
            System.out.print(num1+" ");
            int num3 = num1 + num2;
            num1 = num2;
            num2 = num3;
        }
    }
}