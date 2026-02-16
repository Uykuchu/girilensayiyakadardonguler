import java.util.Scanner;

public class SayiBulucu {
    public static void ciftbulucu(int n) {
        System.out.println(" ");
        int toplam = 0;
        System.out.print("Çift Sayılar Bulunuyor: ");
        for (int i = 0; i <= n; i += 2) {
            System.out.print(i + " ");
            toplam += i;
        }
        System.out.println(" ");
        System.out.print("Çift Sayıların Toplamı: " + toplam);
    }

    public static void tekbulucu(int n) {
        System.out.println(" ");
        int toplam = 0;
        for (int i = 1; i <= n; i += 2) {
            System.out.print(i + " ");
            toplam += i;
        }
        System.out.println(" ");
        System.out.print("Tek Sayıların Toplamı: " + toplam);
    }

    public static void ikininKuvvetleri(int n) {
        System.out.println(" ");
        System.out.print("Belirtilen Sayıya Kadar İkinin Kuvvetleri Bulunuyor: ");
        for (int i = 2; i <= n; i *= 2) {
            System.out.print(i + " ");
        }
        System.out.println(" ");
    }

    public static void faktoriyelBulucu(int n) {
        System.out.println(" ");

        int toplam = 1;
        do {
            toplam *= n;
            n -= 1;
        } while (n >= 1);
        System.out.println(" ");
        System.out.println("Faktoriyeli: " + toplam);
    }

    public static void usluSayiHesaplama(int n, Scanner sc) {
        System.out.println(" ");
        boolean isTrue = true;
        int usluSayi = 0;
        do {
            System.out.print("Üs giriniz: ");
            usluSayi = sc.nextInt();

            if (usluSayi > 0) {
                isTrue = false;
            } else {
                System.out.println("Geçersiz sayı girdiniz tekrar deneyiniz.");
            }
        } while (isTrue);
        int toplam = 1;
        for (int i = 1; i <= usluSayi; i += 1) {
            toplam *= n;
        }
        System.out.println("Üslü sayı hesaplandı toplam sonuç: " + toplam);
        System.out.println(" ");
    }

    public static void yazilanSayilariToplama(int n) {
        System.out.println(" ");
        int toplam = 0;
        String numbers = String.valueOf(n);
        for (String s : numbers.split("")) {
            int number = Integer.parseInt(s);
            toplam += number;
        }
        System.out.println("Sayıların Tek Tek Toplamı: " + toplam);
        System.out.println(" ");
    }

    public static void harmonikHesaplama(int n) {
        System.out.println(" ");
        double toplam = 0.0;
        for (int i = 1; i <= n; i++) {
            toplam += 1.0 / i;
        }
        System.out.println("Harmonik Sayı: " + toplam);
        System.out.println(" ");
    }

}

