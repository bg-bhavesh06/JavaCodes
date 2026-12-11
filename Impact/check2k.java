public class check2k {
    public static void main(String[] args) {
        // Test inputs
        String[] testStrings = {
            "hello valid",   // False (starts with lowercase)
            "Hello valid",   // True
            "HELLO vaild",   // False (all uppercase)
            "hELLo not vaid" // False (mixed case)
        };

        String regex = "^[A-Z][a-z ]*$";

        System.out.println("--- Validation Results ---");
        for (String text : testStrings) {
            boolean isValid = text.matches(regex);
            System.out.printf("\"%s\" -> %s\n", text, isValid ? "VALID" : "NOT VALID");
        }
    }
}
