public class ArmStrongBulucu {
    public static void bul(int n) {
        int originalNumber = n;
        int result = 0;
        int digits = String.valueOf(n).length();

        while (n > 0) {
            int digit = n % 10;
            result += (int) Math.pow(digit, digits);
            n /= 10;
        }
        System.out.println(" ");
        if (result == originalNumber) {
            System.out.println(originalNumber + " bir Armstrong sayıdır.");
        } else {
            System.out.println(originalNumber + " bir Armstrong sayı değildir.");
        }
    }
}
