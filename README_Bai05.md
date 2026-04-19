# Bai 5 - I18N cho RikkeiMall

## 1) Data flow (luong xu ly)
1. Nguoi dung truy cap `/?lang=ja` hoac click nut ngon ngu tren trang.
2. `DispatcherServlet` nhan request.
3. `SupportedLocaleChangeInterceptor` (mo rong tu `LocaleChangeInterceptor`) doc param `lang`:
   - Neu hop le (`en`, `ja`, `ko`) thi doi locale.
   - Neu khong hop le (vi du `ar`) thi set lai `Locale.ENGLISH` de fallback an toan.
4. `CookieLocaleResolver` luu locale vao cookie `rikkeiMallLocale` (30 ngay) de nho sang lan truy cap sau.
5. Controller tra ve view `index`.
6. Thymeleaf render `index.html` va lay chuoi tu `messages*.properties` qua `#{...}`.

## 2) Tai sao chon CookieLocaleResolver
- Yeu cau cua de bai: hom sau vao lai van nho ngon ngu da chon.
- `SessionLocaleResolver` chi nho trong phien (session) hien tai.
- `CookieLocaleResolver` luu ben phia client va ton tai qua nhieu phien, phu hop yeu cau.

## 3) Fallback
- Fallback bundle: `messages.properties` (tieng Anh mac dinh).
- Bundle cu the: `messages_ja.properties`, `messages_ko.properties`.
- Truong hop `?lang=ar`: interceptor khong cho set locale la `ar`, ep ve `en`, trang van hien thi binh thuong.

## 4) File chinh
- `src/main/java/Bai05/WebConfig.java`
- `src/main/java/Bai05/SupportedLocaleChangeInterceptor.java`
- `src/main/java/Bai05/HomeController.java`
- `src/main/webapp/WEB-INF/views/index.html`
- `src/main/resources/messages.properties`
- `src/main/resources/messages_ja.properties`
- `src/main/resources/messages_ko.properties`
- `src/main/webapp/WEB-INF/web.xml`

