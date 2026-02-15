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
