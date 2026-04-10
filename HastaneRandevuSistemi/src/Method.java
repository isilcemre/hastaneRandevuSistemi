import java.io.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class Method {

    private static Map<String, List<Doktor>> bolumDoktorlari = new LinkedHashMap<>();
    private static List<Hasta> hastalar = new ArrayList<>();
    private static final String RANDEVU_DOSYA = "randevular.txt";

    public static void giris(Scanner scanner) {
        Hasta girisYapanHasta = null;

        try {
            //TC kimlik numara kontrolü yapılıyor.
            while (true) {
                System.out.print("TC Kimlik No giriniz: ");
                String tc = scanner.nextLine().trim();

                // TC 11 haneli mi ve sayısal mı kontrol ediliyor.
                if (tc.length() != 11 || !tc.matches("\\d+")) {
                    System.out.println("TC kimlik numarası 11 haneli ve sayısal olmalıdır. Tekrar deneyin.\n");
                    continue;
                }

                try {
                    // Hasta sistemde var mı kontrol ediliyor.
                    girisYapanHasta = hastaBul(tc);
                    break; // Hasta bulundu, döngüden çık
                } catch (HastaNotFoundException e) {
                    System.out.println(e.getMessage() + " Tekrar deneyin.\n");
                }
            }

            // Şifre Kontrolü ( Şifre 3'ten fazla yanlış girildiğinde kullanıcıyı 5 sn bekletiliyor.)
            int attempt = 0;
            while (true) {
                System.out.print("Şifrenizi giriniz: ");
                String sifre = scanner.nextLine().trim();
                attempt++;

                if (!sifre.equals(girisYapanHasta.getSifre())) {  // Şifre yanlış ise kullanıcıya hata mesajı döndürüyor.
                    System.out.println("Geçersiz şifre.");

                    // 3 den sonra 5 sn bekle
                    if (attempt >= 3) {
                        System.out.println("Çok fazla hatalı şifre girdiniz. Lütfen birkaç dakika sonra tekrar deneyin.\n");
                        try {
                            Thread.sleep(5000);
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                        }
                        attempt = 0;  // Deneme sayacını sıfırlanıyor.
                    }
                } else {
                    break; // Şifre doğru ise döngüden çıkılıyor.
                }
            }

            // Hasta İşlem Menüsü

            while (true) {
                System.out.println("\nHasta Randevu Sistemi Menüsü");
                System.out.println("1. Bilgilerimi Görüntüle");
                System.out.println("2. Bilgilerimi Güncelle");
                System.out.println("3. Randevularımı Görüntüle");
                System.out.println("4. Yeni Randevu Oluştur");
                System.out.println("5. Çıkış Yap");

                System.out.print("Seçiminizi yapın: ");
                String secimStr = scanner.nextLine();
                int secim;
                // Yanlış seçim yapıldığında uyarı mesajı verir.
                try {
                    secim = Integer.parseInt(secimStr);
                } catch (NumberFormatException ex) {
                    System.out.println("Hata: Geçersiz seçim. Lütfen sayı girin.");
                    continue; // Tekrar menüye döndürür.
                }

                switch (secim) {
                    case 1:
                        girisYapanHasta.bilgiGoster(); // bilgiGoster metodu cagırılır.
                        break;
                    case 2:
                        bilgilerimiGuncelle(girisYapanHasta, scanner); // bilgilerimiGuncelle metodu cagırılır.
                        break;
                    case 3:
                        // Kullanıcının önceden kayıtlı randevusu yoksa kullanıcıya bilgi verilir.
                        if (girisYapanHasta.getRandevular().isEmpty()) {
                            System.out.println("Randevunuz bulunmamaktadır.");
                        } else {
                            for (Randevu r : girisYapanHasta.getRandevular()) {
                                r.bilgiGoster(); // Önceden kayıtlı randevusu varsa bilgiGoster metddu ile kullanıcıya randevuları gösteriliyor.
                            }
                        }
                        break;
                    case 4:
                        yeniRandevuOlustur(girisYapanHasta, scanner); // yeniRandevuOlustur metodu cagırılıyor.
                        Method.randevulariKaydet();  // olusturulan randevular randevularKaydet metodu ile dosyaya kaydediliyor.
                        break;
                    case 5:
                        System.out.println("Sistemden çıkılıyor...");
                        return; // Ana menüye yönlendiriliyor.
                    default:
                        System.out.println("Hata: Geçersiz seçim. Lütfen tekrar deneyin.");
                        break;
                }
            }
        } catch (Exception e) {
            System.out.println("Hata: " + e.getMessage());
        }
    }

    // Hasta bulma metodu
    private static Hasta hastaBul(String tc) throws HastaNotFoundException {
        return hastalar.stream()
                .filter(h -> h.getId().equals(tc))
                .findFirst()
                .orElseThrow(() -> new HastaNotFoundException("Girilen TC kimlik numarası sistemde bulunamadı."));
    }


    // Bilgilerimi Güncelle: boy/kilo güncelleme
    public static void bilgilerimiGuncelle(Hasta girisYapanHasta, Scanner scanner) {
        // Boy
        while (true) {
            try {
                System.out.print("Yeni boyunuzu girin (cm): ");
                String boyStr = scanner.nextLine();
                int boy = Integer.parseInt(boyStr);
                if (boy <= 0) {
                    System.out.println("Hatalı değer girdiniz. Boy 0'dan büyük olmalıdır. Tekrar deneyin.");
                    continue;
                }
                girisYapanHasta.setBoy(boy);
                break;
            } catch (NumberFormatException ex) {
                System.out.println("Hatalı giriş. Lütfen sayısal bir değer girin.");
            }
        }

        // Kilo güncellemesi
        while (true) {
            try {
                System.out.print("Yeni kilonuzu girin (kg): ");
                String kiloStr = scanner.nextLine();
                int kilo = Integer.parseInt(kiloStr);
                if (kilo <= 0) {
                    System.out.println("Hatalı değer girdiniz. Kilo 0'dan büyük olmalıdır. Tekrar deneyin.");
                    continue;
                }
                girisYapanHasta.setKilo(kilo);
                break;
            } catch (NumberFormatException ex) {
                System.out.println("Hatalı giriş. Lütfen sayısal bir değer girin.");
            }
        }

        // Bilgileri dosyaya kaydetme
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("hasta_bilgileri.txt", true))) {
            writer.write("Hasta ID: " + girisYapanHasta.getId() + "\n");
            writer.write("Yeni Boy: " + girisYapanHasta.getBoy() + " cm\n");
            writer.write("Yeni Kilo: " + girisYapanHasta.getKilo() + " kg\n");
            writer.write("-----------------------------\n");
        } catch (IOException e) {
            System.out.println("Bilgiler dosyaya kaydedilirken bir hata oluştu: " + e.getMessage());
        }

        System.out.println("Bilgileriniz güncellendi ve dosyaya kaydedildi.");
    }


    // Yeni kullanıcı ekleme
    public static void yeniKullaniciEkle(Scanner scanner) {
        System.out.println("\n--- Yeni Kullanıcı Ekleme ---");

        // TC Kimlik 11 haneli mi ve sayısal mı kontrol ediliyor.
        String tc;
        while (true) {
            System.out.print("TC Kimlik No (11 hane): ");
            tc = scanner.nextLine().trim();
            if (tc.length() == 11 && tc.matches("\\d+")) {
                // Aynı TC var mı?
                boolean exists = false;
                for (Hasta h : hastalar) {
                    if (h.getId().equals(tc)) {
                        exists = true;
                        break;
                    }
                }
                if (exists) {
                    System.out.println("Bu TC zaten kayıtlı. Farklı bir TC deneyin.\n");
                } else {
                    break;
                }
            } else {
                System.out.println("Hatalı TC girişi. 11 haneli ve rakamsal olmalı.");
            }
        }

        // İsim bilgisi alınıyor.
        System.out.print("İsim: ");
        String isim = scanner.nextLine().trim();
        // Doğum tarihi bilgisi alınıyor.
        LocalDate dogumTarihi = null;
        while (true) {
            System.out.print("Doğum Tarihi (yyyy-MM-dd): ");
            String dtStr = scanner.nextLine().trim();
            try {
                dogumTarihi = LocalDate.parse(dtStr);
                break;
            } catch (Exception e) {
                System.out.println("Hatalı tarih formatı. Örnek: 1990-01-30");
            }
        }

        //Bboy bilgisi alınıyor
        int boy;
        while (true) {
            System.out.print("Boy (cm): ");
            String boyStr = scanner.nextLine().trim();
            try {
                boy = Integer.parseInt(boyStr);
                if (boy > 0) break;
                System.out.println("Boy 0'dan büyük olmalı.");
            } catch (NumberFormatException ex) {
                System.out.println("Hatalı giriş. Lütfen sayısal değer girin.");
            }
        }

        // Kilo bilgisi alınıyor.
        int kilo;
        while (true) {
            System.out.print("Kilo (kg): ");
            String kiloStr = scanner.nextLine().trim();
            try {
                kilo = Integer.parseInt(kiloStr);
                if (kilo > 0) break;
                System.out.println("Kilo 0'dan büyük olmalı.");
            } catch (NumberFormatException ex) {
                System.out.println("Hatalı giriş. Lütfen sayısal değer girin.");
            }
        }

        // Şifre bilgisi alınıyor.
        String sifre;
        while (true) {
            System.out.print("Şifre belirleyin: ");
            sifre = scanner.nextLine().trim();
            if (sifre.isEmpty()) {
                System.out.println("Şifre boş olamaz. Lütfen geçerli bir şifre girin.");
            } else {
                break;
            }
        }

        Hasta yeni = new Hasta(isim, tc, dogumTarihi, boy, kilo, sifre);
        hastalar.add(yeni);
        System.out.println("Yeni kullanıcı başarıyla eklendi.");
    }




    // Hastanın önce bölüm, sonra doktor seçip randevu oluşturduğu metod
    public static void yeniRandevuOlustur(Hasta hasta, Scanner scanner) {
        // 1) Bölüm listesi
        System.out.println("\nMevcut Bölümler:");
        List<String> bolumListesi = new ArrayList<>(bolumDoktorlari.keySet());
        int bolumIndex = -1;

        while (true) {
            for (int i = 0; i < bolumListesi.size(); i++) {
                System.out.printf("  %d. %s%n", (i + 1), bolumListesi.get(i));
            }

            System.out.print("Randevu almak istediğiniz bölümü seçin (numara): ");
            String secimStr = scanner.nextLine();
            try {
                bolumIndex = Integer.parseInt(secimStr) - 1;
            } catch (NumberFormatException ex) {
                System.out.println("Hatalı seçim. Lütfen sayı girin.\n");
                continue;
            }

            if (bolumIndex < 0 || bolumIndex >= bolumListesi.size()) {
                System.out.println("Geçersiz bölüm seçimi. Tekrar deneyin.\n");
            } else {
                break;
            }
        }

        // Seçilen bölüm
        String secilenBolum = bolumListesi.get(bolumIndex);
        System.out.println("\nSeçtiğiniz Bölüm: " + secilenBolum);

        //  Doktor listesi yazdırılıyor.
        List<Doktor> doktorlar = bolumDoktorlari.get(secilenBolum);
        if (doktorlar == null || doktorlar.isEmpty()) {
            System.out.println("Bu bölümde doktor bulunmamaktadır.");
            return;
        }

        int doktorIndex = -1;
        while (true) {
            System.out.println("\nBu bölümdeki Doktorlar:");
            for (int i = 0; i < doktorlar.size(); i++) {
                System.out.printf("  %d. %s (%s)%n", (i + 1),
                        doktorlar.get(i).getIsim(),
                        doktorlar.get(i).getUzmanlik());
            }

            System.out.print("Doktor seçin (numara): ");
            String doktorSecim = scanner.nextLine();
            try {
                doktorIndex = Integer.parseInt(doktorSecim) - 1;
            } catch (NumberFormatException ex) {
                System.out.println("Hatalı seçim. Lütfen sayı girin.\n");
                continue;
            }

            if (doktorIndex < 0 || doktorIndex >= doktorlar.size()) {
                System.out.println("Geçersiz doktor seçimi. Tekrar deneyin.\n");
            } else {
                break;
            }
        }

        Doktor secilenDoktor = doktorlar.get(doktorIndex);
        System.out.println("\nSeçtiğiniz Doktor: " + secilenDoktor.getIsim()
                + " (" + secilenDoktor.getUzmanlik() + ")");

        // Doktorun müsait olduğu slotları (gün bazında)
        System.out.println("\nMevcut Randevu Gün ve Saatleri:");
        List<LocalDateTime> availableSlots = secilenDoktor.getAvailableSlots();
        Map<LocalDate, List<LocalDateTime>> groupedSlots = new TreeMap<>();
        for (LocalDateTime slot : availableSlots) {
            LocalDate date = slot.toLocalDate();
            groupedSlots.putIfAbsent(date, new ArrayList<>());
            groupedSlots.get(date).add(slot);
        }

        List<LocalDateTime> flattenedSlots = new ArrayList<>();
        int index = 1;

        DateTimeFormatter dayFormatter = DateTimeFormatter.ofPattern("EEEE, dd MMM yyyy",
                Locale.forLanguageTag("tr"));
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm",
                Locale.forLanguageTag("tr"));

        for (Map.Entry<LocalDate, List<LocalDateTime>> entry : groupedSlots.entrySet()) {
            LocalDate gun = entry.getKey();
            List<LocalDateTime> slotList = entry.getValue();

            System.out.println("\n>> " + gun.format(dayFormatter) + " <<");
            for (LocalDateTime dt : slotList) {
                System.out.printf("  %2d) %s%n", index, dt.format(timeFormatter));
                flattenedSlots.add(dt);
                index++;
            }
        }

        if (flattenedSlots.isEmpty()) {
            System.out.println("Bu doktor için müsait randevu saatleri bulunmamaktadır.");
            return;
        }

        // Tarih-saat seçimi
        LocalDateTime secilenTarihSaat;
        while (true) {
            System.out.print("\nRandevu seçin (numara): ");
            String slotStr = scanner.nextLine();
            int slotIndex;
            try {
                slotIndex = Integer.parseInt(slotStr) - 1;
            } catch (NumberFormatException ex) {
                System.out.println("Hatalı seçim. Lütfen sayı girin.");
                continue;
            }

            if (slotIndex < 0 || slotIndex >= flattenedSlots.size()) {
                System.out.println("Geçersiz saat seçimi. Tekrar deneyin.");
                continue;
            }

            secilenTarihSaat = flattenedSlots.get(slotIndex);

            // Çakışma kontrolü: Kullanıcı daha önce aynı gün aynı saatte randevu almış mı?
            boolean cakisma = false;
            for (Randevu r : hasta.getRandevular()) {
                LocalDateTime rd = r.getTarihSaat();
                if (!secilenTarihSaat.isBefore(rd.minusMinutes(30)) && !secilenTarihSaat.isAfter(rd.plusMinutes(30))) {
                    cakisma = true;
                    break;
                }


            }
            if (cakisma) {
                System.out.println("Aynı tarih ve saate zaten randevunuz bulunuyor. Lütfen başka bir saat seçin.");
                continue;
            } else {
                break; // Uygun
            }
        }

        // Randevu türü
        Randevu randevu;
        if (secilenBolum.equalsIgnoreCase("Psikolog")) {
            // Psikolog için online seçilebilir
            while (true) {
                System.out.println("\nRandevu Türü Seçin:");
                System.out.println("  1. Yüz Yüze Randevu");
                System.out.println("  2. Online Randevu");
                System.out.print("Seçiminiz: ");
                String turSecimiStr = scanner.nextLine();
                int turSecimi;
                try {
                    turSecimi = Integer.parseInt(turSecimiStr);
                } catch (NumberFormatException ex) {
                    System.out.println("Hatalı seçim. Lütfen sayı girin.");
                    continue;
                }

                if (turSecimi == 1) {
                    randevu = new YuzYuzeRandevu(secilenDoktor, hasta, secilenTarihSaat);
                    break;
                } else if (turSecimi == 2) {
                    randevu = new OnlineRandevu(secilenDoktor, hasta, secilenTarihSaat);
                    break;
                } else {
                    System.out.println("Geçersiz randevu türü seçimi. Tekrar deneyin.");
                }
            }
        } else {
            // Diğer bölümlerde sadece yüz yüze
            randevu = new YuzYuzeRandevu(secilenDoktor, hasta, secilenTarihSaat);
        }

        // Hastanın oluşturduğu randevu kayıt altına alınıyor.
        hasta.randevuEkle(randevu);

        System.out.println("Randevunuz başarıyla oluşturuldu:");
        randevu.bilgiGoster();
    }


    // Doktor ve Hasta listelerini başlatan metod
    public static void verileriBaslat() {
        // -- Doktorlar --
        bolumDoktorlari.put("Dahiliye", new ArrayList<>(Arrays.asList(
                new GenelDoktor("Dr. Burak", "D101", "Dahiliye"),
                new GenelDoktor("Dr. Merve", "D102",  "Dahiliye")
        )));

        bolumDoktorlari.put("Kardiyoloji", new ArrayList<>(Arrays.asList(
                new GenelDoktor("Dr. Ayşe", "D001","Kardiyoloji"),
                new GenelDoktor("Dr. Ferit", "D103","Kardiyoloji")
        )));

        bolumDoktorlari.put("Psikolog", new ArrayList<>(Arrays.asList(
                new GenelDoktor("Dr. Fatma", "D104", "Psikolog"),
                new GenelDoktor("Dr. Rana",  "D105", "Psikolog")
        )));

        bolumDoktorlari.put("Ortopedi", new ArrayList<>(Arrays.asList(
                new GenelDoktor("Dr. Osman", "D106", "Ortopedi")
        )));

        bolumDoktorlari.put("Nöroloji", new ArrayList<>(Arrays.asList(
                new GenelDoktor("Dr. Mehmet", "D002","Nöroloji"),
                new GenelDoktor("Dr. Selin",   "D107","Nöroloji")
        )));

        bolumDoktorlari.put("Kadın Doğum", new ArrayList<>(Arrays.asList(
                new GenelDoktor("Dr. Elif", "D108", "Kadın Doğum")
        )));

        bolumDoktorlari.put("Kulak Burun Boğaz", new ArrayList<>(Arrays.asList(
                new GenelDoktor("Dr. Veli", "D109", "Kulak Burun Boğaz")
        )));

        bolumDoktorlari.put("Dermatoloji", new ArrayList<>(Arrays.asList(
                new GenelDoktor("Dr. Hakan", "D110",  "Dermatoloji")
        )));

        bolumDoktorlari.put("Üroloji", new ArrayList<>(Arrays.asList(
                new GenelDoktor("Dr. Suzan", "D111",  "Üroloji")
        )));

        //Sisteme önceden kayıtlı olan hastaların bilgileri.
        hastalar.add(new Hasta("Ali Yılmaz",   "12345678901", LocalDate.of(1994, 5, 15), 175, 70, "sifre123"));
        hastalar.add(new Hasta("Işıl Cemre",   "22222222222", LocalDate.of(1998, 3, 22), 165, 60, "isil07"));
        hastalar.add(new Hasta("Ayşe Akdoğan",  "66666666666", LocalDate.of(1983, 7, 10), 180, 85, "makarna"));
    }


    // Randevuları dosyaya kaydet
    public static void randevulariKaydet() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(RANDEVU_DOSYA))) {
            for (Hasta hasta : hastalar) {
                for (Randevu randevu : hasta.getRandevular()) {
                    String tur = (randevu instanceof OnlineRandevu) ? "ONLINE" : "YUZYUZE";
                    writer.write(randevu.getHasta().getId() + ","
                            + randevu.getDoktor().getId() + ","
                            + randevu.getTarihSaat().toString() + ","
                            + tur);
                    writer.newLine();
                }
            }
            System.out.println("Randevular başarıyla kaydedildi.");
        } catch (IOException e) {
            System.out.println("Randevular kaydedilirken bir hata oluştu: " + e.getMessage());
        }
    }
    // Randevuları dosyadan yükle
    public static void randevulariYukle() {
        try (BufferedReader reader = new BufferedReader(new FileReader(RANDEVU_DOSYA))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                // [hastaId, doktorId, tarihSaat, tur]
                if (parts.length >= 3) {
                    String hastaId = parts[0];
                    String doktorId = parts[1];
                    LocalDateTime tarihSaat = LocalDateTime.parse(parts[2]);
                    String tur = (parts.length == 4) ? parts[3] : "YUZYUZE";

                    // Hasta bul
                    Hasta hasta = hastalar.stream()
                            .filter(h -> h.getId().equals(hastaId))
                            .findFirst()
                            .orElse(null);

                    // Doktor bul
                    Doktor doktor = null;
                    for (List<Doktor> drList : bolumDoktorlari.values()) {
                        for (Doktor d : drList) {
                            if (d.getId().equals(doktorId)) {
                                doktor = d;
                                break;
                            }
                        }
                        if (doktor != null) break;
                    }

                    if (hasta != null && doktor != null) {
                        Randevu randevu;
                        if ("ONLINE".equalsIgnoreCase(tur)) {
                            randevu = new OnlineRandevu(doktor, hasta, tarihSaat);
                        } else {
                            randevu = new YuzYuzeRandevu(doktor, hasta, tarihSaat);
                        }
                        hasta.randevuEkle(randevu);
                    }
                }
            }
            System.out.println("Randevular başarıyla yüklendi.");
        } catch (FileNotFoundException e) {
            System.out.println("Randevu dosyası bulunamadı. Yeni bir dosya oluşturulacak.");
        } catch (IOException e) {
            System.out.println("Randevular yüklenirken bir hata oluştu: " + e.getMessage());
        }
    }
}