# FINZANJIR Android — ochiq mutaxassislar prototipi

Ishchi branch: `finzanjir-android-v1`. Asosiy FINZANJIR V3/V4 branchlari o‘zgartirilmaydi.

## Android foundation
- Kotlin + Jetpack Compose.
- Cloud build: GitHub Actions, JDK 17, Gradle 8.9.
- Ekranlar: Bosh sahifa, Jarayon, Signallar, 16 qatlam, Case, Human Review, AI yordamchi, Cheklovlar. Barcha ekranlar umumiy navigatsiyadan ochiladi.
- Alohida muallif-only panel yo‘q; barcha bo‘limlar va bilim qidiruvi tashrif buyuruvchilar uchun ochiq.
- Barcha ekranlar yuqori bo‘lim navigatsiyasidan ochiladi; pastki navigatsiya asosiy to‘rtta bo‘limni ham beradi.
- API kalitlari APK yoki repository ichiga joylanmaydi.

## Bilimlar bazasi
- Android assets ichida 1,121 ta strukturali yozuv mavjud: V4 korpusidagi 957 yozuv + V14 original PDFning 164 sahifa yozuvi.
- Har bir V14 sahifa yozuvida original PDF sahifasi, source_id, source_version, source_section, source_path va candidate maqomi saqlanadi.
- Qidiruv o‘zbek lotin/kirill yozuvlarini normallashtiradi va topilgan yozuvlarning manba izini ko‘rsatadi.
- Barcha yozuvlar `candidate_not_authoritative`; qidiruv mosligi faktik to‘g‘rilik yoki ekspert tasdig‘i emas.
- 16 qatlam bo‘yicha umumiy so‘rov barcha 16 qatlam yozuvini qaytaradi; alohida L01–L16 so‘rovi qatlam ID bo‘yicha izlaydi.

## Hali mavjud bo‘lmagan manbalar va cheklovlar
- Asl V8 bank texnik arxitektura PDFsi ushbu branchdagi manba fayllari orasida topilmadi. V14/V8 taqqoslash auditi mavjud, lekin u original V8 o‘rnini bosmaydi.
- FINZANJIR AI v0.6.0 ZIP va uning original registry fayllari ushbu repository/library snapshotida topilmadi. V4 korpusi to‘liq AI ZIP deb ko‘rsatilmaydi.
- V14 matn sahifalar bo‘yicha import qilindi; diagrammalar, rasm va murakkab jadvallar alohida vizual tekshiruv talab qiladi.
- Bank API, real mijoz ma’lumotlari, production autentifikatsiya/RBAC va bank muhitidagi sinovlar ulanmagan.
- FINZANJIR karta, hisob yoki tranzaksiyani avtomatik bloklamaydi. Signal yoki Case aybdorlik hukmi emas. Human Review vakolati saqlanadi.

## Build maqomi
GitHub Actions build muvaffaqiyati faqat shu commitning APK kompilyatsiyasi va artifact chiqarilishini tasdiqlaydi. U real qurilmada o‘rnatish, barcha ekranlarning UX sinovi, bank integratsiyasi yoki production tayyorligini isbotlamaydi.


## Backend ulanishining birinchi bosqichi

- `BackendReadClient` faqat HTTPS orqali `GET /api/health` chaqiradi.
- Bosh sahifadagi Backend holati kartasi server holati, synthetic/demo rejimi va storage durability qiymatini ko‘rsatadi.
- Health so‘rovida fuqaro, karta, hisob, tranzaksiya yoki maxfiy ma’lumot yuborilmaydi.
- Backend manzili Gradle property `FINZANJIR_API_BASE_URL` orqali o‘zgartiriladi; standart qiymat mavjud Render demo xizmatidir.
- Server ishlamasa ilova yiqilmaydi; lokal bilimlar bazasi bilan offline rejimda qoladi.
- Bu faqat read-only connectivity probe. U autentifikatsiya, Case/signal sinxronizatsiyasi yoki bank integratsiyasi emas.
- API mijozida 5 soniya connect timeout va 7 soniya read timeout bor; cleartext HTTP taqiqlangan.

Build:
```bash
gradle --no-daemon assembleDebug
```

Mahalliy backend manzilini berish:
```bash
gradle --no-daemon assembleDebug -PFINZANJIR_API_BASE_URL=https://your-approved-backend.example
```


## Backend kataloglari — ikkinchi read-only bosqich

- 16 qatlam ekrani GET /api/layers orqali backenddagi status, izoh va keyingi gate ma’lumotlarini o‘qiydi.
- Signallar ekrani GET /api/signals/registry orqali 15 ta asosiy signal reyestrini va kichik/ilg‘or misollar sonini o‘qiydi.
- Reyestr signallar faollashtirilmaganini va vaznlar kalibrlanmaganini ko‘rsatadi; Android o‘zi risk hisoblamaydi.
- Serverga ulanilmasa lokal statik katalog ko‘rsatiladi.
- Barcha so‘rovlar HTTPS GET; foydalanuvchi, karta, hisob yoki tranzaksiya ma’lumoti yuborilmaydi.


### Versiyalangan mobile API bootstrap

- Bosh sahifa qo‘shimcha ravishda faqat `GET /api/v1/mobile/bootstrap` so‘rovini bajaradi.
- Javobdan API versiyasi, 16 qatlam soni, prototip bosqichi va bank/fuqaro/transaction action capability flaglari ko‘rsatiladi.
- Endpoint mavjud bo‘lmasa yoki server xato qaytarsa, ilova ishlashda davom etadi; lokal katalog va health holati saqlanadi.
- Bu so‘rov ham faqat HTTPS GET; hech qanday shaxsiy, karta, hisob yoki tranzaksiya ma’lumoti yuborilmaydi.
- Render `main` branchida endpoint mavjud bo‘lmasligi mumkin: u backend PR branchida ishlab chiqilmoqda. Shu sabab endpoint ulanmagani ilovaning buzilganini anglatmaydi.


## Bank kartalari va operatsiyalar — sintetik prototip

- Ilovadagi **Kartalar** bo‘limi FINZANJIR backendidagi `GET /api/v1/demo-bank/overview` endpointini o‘qiydi.
- Endpoint mavjud bo‘lmasa, ilova lokal sintetik kartalar va operatsiyalarni ko‘rsatadi.
- Namoyish uchun ikkita maskalangan karta va uchta sintetik operatsiya mavjud.
- Ekranda `DEMO_CONNECTED` yoki `LOCAL_DEMO` holati aniq ko‘rsatiladi; bu haqiqiy bank ulanishi emas.
- PAN, CVV, OTP, haqiqiy balans yoki haqiqiy mijoz ma’lumoti yo‘q.
- Hech qanday pul o‘tkazish, bloklash, muzlatish yoki qaytarish amali bajarilmaydi.
- Tashqi bank yoki “Qut Fuxoro” deb atalgan servis bilan haqiqiy integratsiya uchun uning aniq rasmiy nomi, API/sandbox hujjati, bank/servis ruxsati va ma’lumot almashish shartnomasi talab qilinadi.
