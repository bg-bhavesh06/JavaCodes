import java.util.Arrays;

public class check {
    public static void reverse(int arr[], int i, int j) {
         i = 0;
         j = arr.length - 1; 
        while (i < j) {
            int temp = arr[j];
            arr[j] = arr[i];
            arr[i] = temp;
            
            i++;
            j--;
        }
    }

    public static void roat(int[] arr, int rot, int size){
        rot = rot%size;
        reverse(arr, 0, size-1); //put this int he last for the left roatation
        reverse(arr, 0, rot-1);
        reverse(arr, rot, size-1);
        ///heaar we have to put
    }

    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 5};
        int rot = 3;
        int size = arr.length;
        roat(arr, rot, size);

        System.out.println(Arrays.toString(arr));
    }
}
