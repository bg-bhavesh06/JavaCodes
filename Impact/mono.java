public class mono {
public static void main(String[] args) {
    
    int nums[] = {1,2,3,4,5};
    boolean increasing = true;
        boolean decreasing = true;

        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] >= nums[i + 1]) {
                increasing = false;
            }
            if (nums[i] <= nums[i + 1]) {
                decreasing = false;
            }
            
        }
        if (increasing == true || decreasing == true) {
            System.out.println("Monotonik Array");
        }else{
            System.out.println("Note Monotonik Array");
        }
    }
}
  
