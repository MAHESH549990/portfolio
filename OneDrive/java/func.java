
public class func {
    //sum of 2 numbers

    public static int sum(int a, int b) {
        return a + b;
    }

    //sum of three number
    public static int sum(int a, int b, int c) {
        return a + b + c;
    }

    //sum of four number
    public static int sum(int a, int b, int c, int d) {
        return a + b + c + d;
    }

    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        int c = 40;
        System.out.print(sum(a, b, c));
    }
}
