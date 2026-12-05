public class Scope {
    public static void main(String[] args) {
        final double PI = 3.14159;
        final int MAX_LOGIN_TRY = 5;
        System.out.println("PI=" + PI + ",max tries=" + MAX_LOGIN_TRY);

        int a = 10;
        {
            int b = 20;
            System.out.println("inside:a=" + a + ",b=" + b);
        }
        System.out.println("outside: a = " + a);
        System.out.println("1" + 2 + 3);
        System.out.println(1 + 2 + "3");
        System.out.println("1" + (2 + 3));
        System.out.println("sum = " + 1 + 2);
        System.out.println("sum = " + (1 + 2));

    }

}
