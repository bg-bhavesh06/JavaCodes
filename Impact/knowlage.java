public class knowlage {

    static class Hello {
        static {
            for (int i = 1; i <= 10; i++) {
                System.out.println(i);
            }
        }
    }

    public static void main(String[] args) {
        Hello h = new Hello();
    }
}