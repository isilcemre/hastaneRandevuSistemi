import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;
 // kullanıcı sınıfından kalıtılmış hasta sınıfı
class Hasta extends Kullanici {
    private LocalDate dogumTarihi;
    private int boy;
    private int kilo;
    private String sifre;           // <-- eklendi
    private List<Randevu> randevular;

    // Hasta bilgilerini içeren yapıcı metod
    public Hasta(String isim, String id, LocalDate dogumTarihi, int boy, int kilo, String sifre) {
        super(isim, id);
        this.dogumTarihi = dogumTarihi;
        this.boy = boy;
        this.kilo = kilo;
        this.sifre = sifre;
        this.randevular = new ArrayList<>();
    }
  // hastanın yasını veren metod
    public int getYas() {
        return Period.between(dogumTarihi, LocalDate.now()).getYears(); // dogum tarihi girilen hastanın yaşını hesaplayan metod
    }
// hastanın boy bilgisini döndüren metod
    public int getBoy() {
        return boy;
    }
     // hastanın boy bilgisinin değiştirilmesini sağlayan
    public void setBoy(int boy) {
        this.boy = boy;
    }
     // hastanın kilo bilgisini döndüren metod
    public int getKilo() {
        return kilo;
    }
     // hastanın boy bilgisini içeren metod
    public void setKilo(int kilo) {
        this.kilo = kilo;
    }
     // hastanın doğum tarihi bilgisini döndüren metod
    public LocalDate getDogumTarihi() {
        return dogumTarihi;
    }

    public String getSifre() {
        return sifre;
    }

    public void randevuEkle(Randevu randevu) {
        randevular.add(randevu);
    }

    public List<Randevu> getRandevular() {
        return randevular;
    }

    @Override
    public void bilgiGoster() {
        System.out.println("Hasta: " + getIsim()
                + " | ID(TC): " + getId()
                + " | Yaş: " + getYas()
                + " | Boy: " + getBoy() + " cm"
                + " | Kilo: " + getKilo() + " kg");
    }
}