# Rest Assured + Cucumber + JUnit 5 — Restful Booker

 BDD tabanlı API test otomasyonu projesi. restful-booker servisi üzerinde auth ve booking CRUD testlerinin otomasyonu yapıldı.

## Teknolojiler / Frameworkler

Java 17, Maven
Rest Assured 5.5.0 (+ Hamcrest 2.2 transitif)
Jackson Databind 2.17.2
Cucumber 7.14.0 (Gherkin, step defs)
JUnit 5 (Jupiter 5.10.2, Platform/Suite 1.10.2)
cucumber-junit-platform-engine 7.14.0
Maven Surefire 3.2.5

## Proje Yapısı

```
test
├─ java
│  ├─ bdd
│  │  └─ BookingScenarioTests            # Gherkin step bağlayıcı test sınıfı
│  └─ com.elifdilsiz.booker
│     ├─ steps
│     │  ├─ AuthenticationSteps          # /auth → token alır
│     │  ├─ BookingCreateSteps           # /booking (POST) → 200 ve bookingid bekler
│     │  ├─ BookingUpdateSteps           # /booking/{id} (PUT) → 200 + alan doğrulama
│     │  ├─ BookingDeleteSteps           # /booking/{id} (DELETE) → 201 ve ardından 404
│     │  └─ ScenarioContext              # token ve bookingId paylaşımı
│     └─ util
│        ├─ BaseSpec                     # Base URI
│        └─ RunCucumberTest              # JUnit 5 runner (Cucumber)
└─ resources
   └─ features
      └─ booking_flow.feature            # Gherkin senaryoları (Background + @smoke + @outline)
```

## Çalıştırma
```sh
mvn test
mvn test -Dcucumber.filter.tags='@smoke'
mvn test -Dcucumber.filter.tags='@outline'
```
