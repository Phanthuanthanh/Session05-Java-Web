1. BẢNG SO SÁNH ƯU/NHƯỢC ĐIỂM:
* ---------------------------------------------------------------------------------------
* | Đặc điểm           | (A) Copy-paste Header/Footer   | (B) Sử dụng layout:decorate   |
* ---------------------------------------------------------------------------------------
* | Tốc độ ban đầu     | Nhanh, không cần cấu hình.     | Cần thiết lập Bean & Thư viện.|
* | Khả năng bảo trì   | KÉM. Sửa 1 chỗ phải sửa lại    | TỐT. Chỉ cần sửa 1 file Layout|
* | (Maintenance)      | tất cả các file HTML khác.     | duy nhất cho toàn bộ web.     |
* | Độ sạch mã nguồn   | Thấp. Code bị lặp lại (Redun)  | Cao. Tuân thủ nguyên tắc DRY  |
* | Tính nhất quán     | Dễ sai lệch khi cập nhật.      | Đồng bộ 100% trên mọi trang.  |
* ---------------------------------------------------------------------------------------
2. PHÂN TÍCH KỸ THUẬT: TẠI SAO PHẢI ĐĂNG KÝ BEAN LayoutDialect?
- Mở rộng khả năng: Mặc định Thymeleaf chỉ hiểu các thẻ "th:*". Để hiểu được các thẻ
về cấu trúc layout như "layout:decorate" hay "layout:fragment", chúng ta phải nạp
thêm bộ thư viện "Thymeleaf Layout Dialect" vào Engine.
- Kích hoạt Processor: Khi gọi engine.addDialect(new LayoutDialect()), Spring sẽ kích
hoạt trình xử lý logic giúp "lồng" nội dung của file con vào đúng vị trí "lỗ hổng"
(fragment) đã đục sẵn ở file Layout chính.
- Quản lý bởi Spring: Việc đăng ký thành Bean giúp Spring IoC quản lý cấu hình tập trung, 
đảm bảo render giao diện chính xác theo mô hình MVC mà không bị lỗi 404 hay trắng trang.
