import java.util.*;

public class Main {
    public static void main(String[] args) {
        Method.verileriBaslat();
        Method.randevulariYukle();
        Scanner scanner = new Scanner(System.in);
        System.out.println("\nMerhabalar! Hastanemizi tercih ettiğiniz için teşekkür ederiz!");

        //Kullanıcının yanlış tuşlama yapması durumunda ana menüye dönmesini sağlayan while döngüsü.
        while (true) {
            System.out.println("\n--- Ana Menü ---");
            System.out.println("1-Giriş");
            System.out.println("2-Kayıt");
            System.out.println("3-Çıkış");
            System.out.print("Yapmak istediğiniz işlemi seçiniz: ");

            String secimStr = scanner.nextLine().trim();
            int secim;

            //Kullanıcının yanlış tuşlama yapması durumunda uyarı veren try-catch bloğu.
            try {
                secim = Integer.parseInt(secimStr);
            } catch (NumberFormatException ex) {
                System.out.println("Hata: Geçersiz seçim. Lütfen sayı girin.");
                continue; // Tekrar menüye dön
            }

            //Yapılan tuşlamaya göre gerekli metodu çağıran switch-case bloğu.
            switch (secim) {
                case 1:
                    //Giriş metodu çağırılıyor.
                    Method.giris(scanner);
                    break;
                case 2:
                    //Kullanıcı ekleme metodu çağırılıyor.
                    Method.yeniKullaniciEkle(scanner);
                    break;
                case 3:
                    //Sistemden çıkış yapılıyor.
                    System.out.println("Sağlıklı günler dileriz!");
                    System.exit(0);
                    break;
                default:
                    //Kullanıcının yanlış seçim yapması durumunda tekrardan ana menüye yönlendiriliyor.
                    System.out.println("Hata: Geçersiz seçim. Lütfen tekrar deneyin.");
                    break;
            }
        }
    }
}