import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

// Doktor için ana sınıf
abstract class Doktor {
    private String isim;
    private String id;

    public Doktor(String isim, String id) {
        this.isim = isim;
        this.id = id;
    }

    public String getIsim() {
        return isim;
    }

    public String getId() {
        return id;
    }

    public abstract String getUzmanlik();

    // Doktorun müsait olduğu tarih-saatleri döndüren metot
    public List<LocalDateTime> getAvailableSlots() {
        List<LocalDateTime> slots = new ArrayList<>();
        // Varsayılan olarak gelecek 5 günün 3 saat dilimini ekleyelim
        LocalDateTime now = LocalDateTime.now().plusHours(1);
        for (int i = 0; i < 5; i++) {
            slots.add(now.plusDays(i).withHour(9).withMinute(0));
            slots.add(now.plusDays(i).withHour(11).withMinute(0));
            slots.add(now.plusDays(i).withHour(14).withMinute(0));
        }
        return slots;
    }
}