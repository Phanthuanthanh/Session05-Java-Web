Giải thích `WebConfig.java`
1. Mục đích chính
`WebConfig` được dùng để:
- Bật cơ chế Spring MVC.
- Quét các bean trong package `com.restaurant.b1`.
- Cấu hình Thymeleaf làm view engine.
- Xác định thư mục chứa template và đuôi file template.

2. Các annotation quan trọng
`@Configuration`
Đánh dấu đây là một lớp cấu hình Spring. Spring sẽ đọc lớp này để tạo và quản lý các bean.
`@EnableWebMvc`
Kích hoạt các tính năng của Spring MVC như mapping request, xử lý controller và view.
`@ComponentScan(basePackages = "com.restaurant.b1")`
Cho phép Spring tự động tìm và đăng ký các class có annotation như `@Controller`, `@Service`, `@Repository` trong package `com.restaurant.b1`.

3. Các bean trong class
`templateResolver()`
Bean này xác định nơi Thymeleaf tìm template.
- `setPrefix("/WEB-INF/templates/")`:
  chỉ thư mục chứa file giao diện.
- `setSuffix(".html")`:
  Thymeleaf sẽ tìm file có đuôi `.html`.
- `setTemplateMode(TemplateMode.HTML)`:
  báo cho Thymeleaf xử lý template theo kiểu HTML.
- `setCharacterEncoding("UTF-8")`:
  đảm bảo hiển thị tiếng Việt đúng mã hóa.
`templateEngine()`
Bean này tạo `SpringTemplateEngine` và gắn với `templateResolver()`.
Vai trò của nó là xử lý template Thymeleaf trước khi trả kết quả ra trình duyệt.
`viewResolver()`
Bean này tạo `ThymeleafViewResolver`.
Nó giúp Spring MVC biết cách chuyển tên view trong controller thành file template tương ứng trong Thymeleaf.

4. Luồng hoạt động tổng quát
1. Controller trả về tên view, ví dụ: `index`.
2. `ThymeleafViewResolver` nhận tên view đó.
3. `SpringTemplateEngine` xử lý template.
4. `SpringResourceTemplateResolver` tìm file trong `/WEB-INF/templates/`.
5. Thymeleaf render HTML và trả về trình duyệt.

5. Kết luận
`WebConfig.java` là file cấu hình trung tâm cho phần giao diện của ứng dụng Spring MVC. Nó giúp ứng dụng tìm đúng template, xử lý đúng định dạng HTML và hiển thị giao diện bằng Thymeleaf.

