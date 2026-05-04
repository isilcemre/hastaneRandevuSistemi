# Hospital Appointment System

This project is a console-based application developed in Java that simulates a hospital’s patient registration, login, and appointment management processes. It is built using **Object-Oriented Programming (OOP)** principles, **Exception Handling**, and **File Operations**.

## Features

- **Patient Registration and Login:** Patients can register or log in using their national ID number and password.
- **Appointment Types:**
  - **In-Person Appointment:** For physical examinations.
  - **Online Appointment:** For virtual consultations via platforms like Zoom.
- **Department and Doctor Management:** Choose doctors from different departments (Internal Medicine, Psychology, Orthopedics, etc.) based on availability.
- **Personal Health Tracking:** Patients can update and track their height, weight, and age information.
- **Data Persistence:** Appointment records and patient data are stored and retrieved using `.txt` files.

## Technical Details

- **Inheritance:** `Patient` and `Doctor` classes are derived from the `User` class.
- **Interfaces:** The `Appointment` interface standardizes appointment behaviors.
- **Polymorphism:** Managed through `OnlineAppointment` and `InPersonAppointment` classes.
- **Custom Exceptions:** `PatientNotFoundException` is thrown when a non-registered patient is searched.

## File Structure

### `appointments.txt`
Stores appointment data in the following format:
`PatientID,DoctorID,DateTime,AppointmentType`
*Example:: 12345678901,D105,2024-12-25T11:00:32,ONLINE*

### 2. ### `patient_info.txt`
Logs patient physical updates:
`Patient ID | New Height | New Weight`


# Hastane Randevu Sistemi

Bu proje, bir hastanenin hasta kayıt, giriş ve randevu yönetim süreçlerini simüle eden, Java diliyle geliştirilmiş bir konsol uygulamasıdır. Proje; **Nesne Yönelimli Programlama (OOP)** prensipleri, **Hata Yönetimi (Exception Handling)** ve **Dosya İşlemleri** kullanılarak inşa edilmiştir.

## Öne Çıkan Özellikler

* **Hasta Kayıt ve Giriş:** Hastalar TC kimlik numaraları ve şifreleri ile sisteme kayıt olabilir veya giriş yapabilirler.
* **Randevu Türleri:** * **Yüz Yüze Randevu:** Fiziksel muayeneler için.
    * **Online Randevu:** Zoom gibi platformlar üzerinden dijital muayeneler için.
* **Branş ve Doktor Yönetimi:** Farklı bölümlerdeki (Dahiliye, Psikoloji, Ortopedi vb.) doktorlardan müsaitlik durumuna göre seçim yapabilme.
* **Kişisel Sağlık Takibi:** Hastaların boy, kilo ve yaş bilgilerinin sistem üzerinde güncellenmesi ve takibi.
* **Veri Kalıcılığı:** Randevu bilgilerinin ve hasta kayıtlarının `.txt` dosyaları üzerinden okunması ve kaydedilmesi.

## Teknik Altyapı (OOP Mimarisi)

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



