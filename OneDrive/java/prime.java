
import java.util.*;

public class prime {

    public static boolean primeNumber(int num) {

        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void primeRange() {
        int range = 50;
        for (int i = 2; i <= range; i++) {
            int num = i;
            if (primeNumber(num)) {
                System.out.print(num + "  ");
            }
        }
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        primeRange();
    }
}
