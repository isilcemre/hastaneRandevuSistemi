# Hastane Randevu Sistemi (Hospital Appointment System)

Bu proje, bir hastanenin hasta kayıt, giriş ve randevu yönetim süreçlerini simüle eden, Java diliyle geliştirilmiş bir konsol uygulamasıdır. Proje; **Nesne Yönelimli Programlama (OOP)** prensipleri, **Hata Yönetimi (Exception Handling)** ve **Dosya İşlemleri** kullanılarak inşa edilmiştir.

## Öne Çıkan Özellikler

* **Hasta Kayıt ve Giriş:** Hastalar TC kimlik numaraları ve şifreleri ile sisteme kayıt olabilir veya giriş yapabilirler.
* **Randevu Türleri:** * **Yüz Yüze Randevu:** Fiziksel muayeneler için.
    * **Online Randevu:** Zoom gibi platformlar üzerinden dijital muayeneler için.
* **Branş ve Doktor Yönetimi:** Farklı bölümlerdeki (Dahiliye, Psikoloji, Ortopedi vb.) doktorlardan müsaitlik durumuna göre seçim yapabilme.
* **Kişisel Sağlık Takibi:** Hastaların boy, kilo ve yaş bilgilerinin sistem üzerinde güncellenmesi ve takibi.
* **Veri Kalıcılığı:** Randevu bilgilerinin ve hasta kayıtlarının `.txt` dosyaları üzerinden okunması ve kaydedilmesi.

## 🛠️ Teknik Altyapı (OOP Mimarisi)

Proje kapsamında aşağıdaki Java kavramları aktif olarak kullanılmıştır:
- **Kalıtım (Inheritance):** `Kullanici` sınıfından türetilen `Hasta` ve `Doktor` sınıfları.
- **Arayüzler (Interfaces):** Randevu davranışlarını standartlaştıran `Randevu` interface'i.
- **Polimorfizm (Polymorphism):** `OnlineRandevu` ve `YuzYuzeRandevu` sınıfları üzerinden farklı randevu davranışlarının yönetimi.
- **Özel Hata Sınıfları:** Sisteme kayıtlı olmayan bir kullanıcı arandığında fırlatılan `HastaNotFoundException`.

## Dosya Yapısı ve Veri Formatı

### 1. `randevular.txt`
Randevu verileri virgülle ayrılmış şekilde şu formatta tutulur:
`HastaTC,DoktorID,TarihSaat,RandevuTürü`
*Örn: 12345678901,D105,2024-12-25T11:00:32,ONLINE*

### 2. `hasta_bilgileri.txt`
Hastaların fiziksel değişimlerini takip eden log dosyasıdır:
`Hasta ID | Yeni Boy | Yeni Kilo`
