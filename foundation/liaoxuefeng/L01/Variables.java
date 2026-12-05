public class Variables {
    public static void main(String[] args) {
        // 整数
        byte b = 100;
        short s = 30000;
        int i = 2000000000;
        long l = 9000000000L;

        // 浮点
        float f = 3.14f;
        double d = 3.22222222222;

        // 字符和布尔？
        char c = '中';
        boolean ok = true;

        System.out.println("byte    = " + b);
        System.out.println("short   = " + s);
        System.out.println("int     = " + i);
        System.out.println("long    = " + l);
        System.out.println("float   = " + f);
        System.out.println("double  = " + d);
        System.out.println("char    = " + c);
        System.out.println("boolean = " + ok);

        String name = "Java";
        var version = 21;
        System.out.println(name + " " + version);

        int max = Integer.MAX_VALUE;
        System.out.println("MAX+1=" + (max + 1));

    }
}