class HastaNotFoundException extends Exception {
    //Girilen TC numarasına sahip kullanıcı bulanamadığında uyarı mesajı veren metod.
    public HastaNotFoundException(String message) {
        super(message);}
}