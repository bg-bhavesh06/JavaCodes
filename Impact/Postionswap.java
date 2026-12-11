import java.util.Scanner;

public  class Postionswap {

    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5};
        Scanner scr = new Scanner(System.in);
        System.out.print("postion one : ");
        int p1 = scr.nextInt();
        System.out.print("postion two : ");
        int p2 = scr.nextInt();
        if (p1>arr.length || p2 > arr.length || p1 <0 || p2 < 0){

            System.out.println("length is not equal");
           
        }else{
                    int tmp = arr[p1];  
                    arr[p1] = arr[p2];
                    arr[p2] = tmp;
            }
        for (int j =0; j <arr.length; j++){
            System.out.println(arr[j]+ " ");
        }
        
    }
    
}
