public class s {

    public static void main(String[] args) {
        String originalStr = "Programming in Java";
        
        String resultStr = originalStr.replaceAll("[aeiouAEIOU]", "");
        
        System.out.println("Original: " + originalStr);
        System.out.println("Modified: " + resultStr);
    }
}
