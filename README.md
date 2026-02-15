# Spring Boot — IoC, Dependency Injection & Configuration
## Latihan 1: Membuat Project Spring Boot & Implementasi DI

### Eksperimen 1: Buktikan Singleton
- NotificationService hashCode di OrderService: **277497558**
- NotificationService hashCode di UserService: **277497558**
- Apakah hashCode nya SAMA? **YA**

**Kesimpulan:** Jika hashCode sama, berarti OrderService dan UserService mendapat objek NotificationService yang sama.
Ini membuktikan bahwa default scope Bean adalah Singleton.

### Eksperimen 2: Apa Terjadi Jika Ada 2 Implementasi?
- Apakah berhasil start? **Tidak**
- Error message (jika gagal): *Parameter 0 of constructor in com.example.springdilab.service.OrderService required a single bean, but 2 were found: emailNotificationService: defined in file [D:\spring-di-lab\build\classes\java\main\com\example\springdilab\service\EmailNotificationService.class] and smsNotificationService: defined in file [D:\spring-di-lab\build\classes\java\main\com\example\springdilab\service\SmsNotificationService.class].*

* Dengan @Primary
- Apakah sekarang berhasil? **YA**
- Notification type yang terpakai: **Email**

### Eksperimen 3: Apa Terjadi Jika Lupa @Service?
- Apakah berhasil start? **Tidak**
- Error message: *Parameter 0 of constructor in com.example.springdilab.controller.HelloController required a bean of type 'com.example.springdilab.service.GreetingService' that could not be found.*

**Kesimpulan:** Tanpa annotation @Service, Spring tidak mengenali class tersebut sebagai Bean, sehingga tidak bisa di-inject ke class lain.

### **Pertanyaan Refleksi**

1. **Apa yang dilakukan `@SpringBootApplication` saat aplikasi dijalankan?**  
   = *Scan semua class yang ada annotation (@Service, @Component, dll), bikin Bean otomatis, dan jalanin aplikasi.*
2. **Kenapa kita pakai interface `NotificationService` alih-alih langsung pakai `EmailNotificationService`?**  
   = *Biar gampang ganti implementasi (Email ke SMS) tanpa ubah code lain. Loosely coupled.*
3. **Jika kamu punya 100 class Service, apakah kamu perlu wiring manual di `main()` seperti di Week 0? Kenapa?**  
   = *Nggak perlu. Spring auto-scan dan inject sendiri lewat IoC Container.*
4. **Apa yang terjadi jika kamu menaruh sebuah `@Service` class di package `com.other.package` yang berbeda dari main class?**  
   = *Spring nggak bakal nemu class itu karena @ComponentScan cuma scan package tempat main class.*

---

## Latihan 2: Application Configuration & Profiles

### Eksperimen 1: Bandingkan Output Tiap Profile
| Konfigurasi | Default | Dev | Prod |
|:---:|:---:| :---: | :---: |
| Port | 8080 | 8081 | 80 |
| Greeting prefix | Selamat datang | Hai (DEV MODE) | Selamat datang |
| Dark mode | false | true | false |
| Admin email | admin@example.com | dev-admin@localhost | admin@company.com |
| Log level | DEBUG | DEBUG | INFO |

### Eksperimen 2: Default Value @Value
Apakah error? **YA**
Error message: *Caused by: org.springframework.beans.factory.BeanCreationException: Error creating bean with name 'appConfigService': Injection of autowired dependencies failed, Caused by: org.springframework.util.PlaceholderResolutionException: Could not resolve placeholder 'app.notification.max-retry' in value "${app.notification.max-retry}"* 

Nilai maxRetry sekarang:  **5**
**Kesimpulan:** Jika property tidak ada dan tidak ada default value, Spring akan error. Solusinya adalah kasih default value.

### Eksperimen 3: Logging Level
Di DEV, apakah log.debug() tercetak? **YA**
Di PROD, apakah log.debug() tercetak? **TIDAK**
**Kesimpulan:** Log level mengontrol detail log mana yang ditampilkan. Di production kita set level lebih tinggi (WARN/ERROR) agar  tidak spam console dengan log yang nggak penting dan performa lebih cepat.

### Eksperimen 4: Tambahkan Konfigurasi Custom
Kode StoreInfoService  
```
package com.example.springdilab.service;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class StoreInfoService {

    @Value("${app.store.name}")
    private String storeName;

    @Value("${app.store.open-hour}")
    private String openHour;

    @Value("${app.store.close-hour}")
    private String closeHour;

    public String getStoreInfo() {
        return String.format("Nama: %s | Buka: %s - %s",
                storeName, openHour, closeHour);
    }
}
```
endpoint /store  
```
 @GetMapping("/store")
    public Map<String, String> showStore() {
        Map<String, String> store = new LinkedHashMap<>();
        store.put("info", storeInfoService.getStoreInfo());
        return store;
    }
 ```

### **Pertanyaan Refleksi**

1. **Apa keuntungan menyimpan konfigurasi di `application.properties` dibanding hardcode di Java?**  
= *Gampang ubah config tanpa compile ulang. Bisa beda setting per environment (dev/prod) tanpa ubah code. Pisah concern: code untuk logic, properties untuk config.*  
2. **Kenapa profile berguna di dunia kerja nyata? Berikan contoh skenario.**  
= *Database dev pakai localhost, prod pakai server asli. Port beda, credential beda, log level beda. Dengan profile, tinggal switch spring.profiles.active tanpa edit code.*  
3. **Apa bedanya `logging.level.root=INFO` dan `logging.level.com.example=DEBUG`?**  
= *`root=INFO` → semua package level INFO. `com.example=DEBUG` → override khusus package com.example jadi DEBUG (lebih detail). Yang spesifik override yang umum.*  
4. **Mengapa di production kita tidak pakai log level DEBUG?**  
= *Terlalu banyak log bikin lambat, buang storage, susah cari error penting. DEBUG untuk development aja, prod cukup WARN/ERROR.*  
5. **Jika ada property yang sama di `application.properties` dan `application-dev.properties`, yang mana yang menang saat profile dev aktif?**  
= *application-dev.properties menang. Profile-specific override property umum.*