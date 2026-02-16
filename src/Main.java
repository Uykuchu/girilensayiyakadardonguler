import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_BLACK = "\u001B[30m";
    public static final String ANSI_RED = "\u001B[31m";
    public static final String ANSI_GREEN = "\u001B[32m";
    public static final String ANSI_YELLOW = "\u001B[33m";
    public static final String ANSI_BLUE = "\u001B[34m";
    public static final String ANSI_PURPLE = "\u001B[35m";
    public static final String ANSI_CYAN = "\u001B[36m";
    public static final String ANSI_WHITE = "\u001B[37m";

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean isFinished = false;

        do {
            System.out.print(ANSI_CYAN + "Sayı Giriniz: ");
            int n = input.nextInt();
            boolean isQuitted = false;
            do {
                int i = 0;
                while (i < 3) {
                    System.out.println(" ");
                    i++;
                }

                System.out.println(ANSI_CYAN + "Sayının Teklerini Hesaplamak İçin " + ANSI_RED + "1" + ANSI_CYAN + ", Çiftler için " + ANSI_RED + "2");
                System.out.println(ANSI_CYAN + "Sayıyı Değiştirmek İçin " + ANSI_RED + "3" + ANSI_CYAN + ", Çıkmak İçin " + ANSI_RED + "4" + ANSI_CYAN + " Yazınız");
                System.out.println(ANSI_CYAN + "Sayıya Kadar İkinin Kuvvetleri İçin " + ANSI_RED + "5" + ANSI_CYAN + " Yazınız");
                System.out.println(ANSI_CYAN + "Faktoriyel Bulmak İçin" + ANSI_RED + " 6 " + ANSI_CYAN + "Üslü Sayı Hesaplamak İçin" + ANSI_RED + " 7" + ANSI_CYAN + " Yazınız");
                System.out.println(ANSI_CYAN + "Armstrong Sayı Hesaplamak için " + ANSI_RED + "8" + ANSI_CYAN + " Yazınız");
                System.out.print(ANSI_CYAN + "Basamakları Toplamak İçin " + ANSI_RED + "9" + ANSI_CYAN + " Harmonik Sayı Hesaplama İçin " + ANSI_RED + "10" + ANSI_CYAN + " Yazınız: ");
                int k = input.nextInt();
                if (k == 1) {
                    SayiBulucu.tekbulucu(n);
                } else if (k == 2) {
                    SayiBulucu.ciftbulucu(n);
                } else if (k == 3) {
                    isQuitted = true;
                } else if (k == 4) {
                    System.out.println(ANSI_PURPLE + "Çıkış Yapılıyor.");
                    isQuitted = true;
                    isFinished = true;
                } else if (k == 5) {
                    SayiBulucu.ikininKuvvetleri(n);
                } else if (k == 6) {
                    SayiBulucu.faktoriyelBulucu(n);
                } else if (k == 7) {
                    SayiBulucu.usluSayiHesaplama(n, input);
                } else if (k == 8) {
                    ArmStrongBulucu.bul(n);
                } else if (k == 9) {
                    SayiBulucu.yazilanSayilariToplama(n);
                } else if (k == 10) {
                    SayiBulucu.harmonikHesaplama(n);
                } else {
                    System.out.println(ANSI_RED + "Geçersiz Sayı Girdiniz Tekrar Deneyin.");
                }
            } while (!isQuitted);
        } while (!isFinished);
    }
}