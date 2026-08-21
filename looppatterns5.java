public class looppatterns5{
    public static void main(String[] args) {
        int a=4;
        for (int i = 2; i <=a; i++) {
            for (int j = 1; j <= a-i; j++) {
                System.out.print(" ");          //1space
            }
            for (int j = 1; j <=i; j++) {
                System.out.print("* ");
            }
            for (int j = 1; j <= a-i; j++) {
                System.out.print("  ");         //2space
            }
            for (int j = 1; j <=i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        int n=8;
        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= n-i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        }
    }
