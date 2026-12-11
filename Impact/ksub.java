public class ksub {
public static void main(String[] args) {
    int arr[] = {1,2,3,4,5,6};
    int sum = 0;
    for (int i =0; i<arr.length; i++){
        for(int j =1; j<arr.length-1; j++){
            for (int k = i; k<j; k++){
             sum  = sum+(arr[k]);
            }
        }
    }
    System.out.println(sum);
}
}
