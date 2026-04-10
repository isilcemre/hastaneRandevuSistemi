abstract class Kullanici {
    private String isim;
    private String id;

    public Kullanici(String isim, String id) {
        this.isim = isim;
        this.id = id;
    }

    //Çağırıldığında kullanıcının isim bilgilerini döndüren metod
    public String getIsim() {
        return isim;
    }

    //Çağırıldığında kullanıcının TC numarasını döndüren metod.
    public String getId() {
        return id;
    }

    public abstract void bilgiGoster();
}