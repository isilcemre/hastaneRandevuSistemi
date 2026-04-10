import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// Online Randevu sınıfı,randevu interface'inden implements edilmiştir.
class OnlineRandevu implements Randevu {
    private Doktor doktor;
    private Hasta hasta;
    private LocalDateTime tarihSaat;
    private String onlinePlatform;  // Örnek bilgi

    // Online randevu bilgilerini döndüren yapıcı metod.
    public OnlineRandevu(Doktor doktor, Hasta hasta, LocalDateTime tarihSaat) {
        this.doktor = doktor;
        this.hasta = hasta;
        this.tarihSaat = tarihSaat;
        this.onlinePlatform = "Zoom"; // Online randevunun yapılacagı platform.
    }

    @Override
    public Doktor getDoktor() {
        return doktor;
    }

    @Override
    public Hasta getHasta() {
        return hasta;
    }

    @Override
    public LocalDateTime getTarihSaat() {
        return tarihSaat;
    }

    @Override
    public void bilgiGoster() { // online randevu bilgilerini döndüren metod
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        System.out.println("Online Randevu: Doktor: " + doktor.getIsim()
                + " | Platform: " + onlinePlatform
                + " | Tarih/Saat: " + tarihSaat.format(formatter));
    }
}