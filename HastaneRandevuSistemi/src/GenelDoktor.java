// GenelDoktor (Dahiliye, Psikolog, Ortopedi, Kadın Doğum, vb. için)
class GenelDoktor extends Doktor {
    private String uzmanlik;

    public GenelDoktor(String isim, String id, String uzmanlik) {
        super(isim, id);
        this.uzmanlik = uzmanlik;
    }

    @Override
    public String getUzmanlik() {
        return uzmanlik;
    }
}