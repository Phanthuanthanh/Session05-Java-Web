Giải thích luồng Input/Output
Checklist
- Input:Trình duyệt gửi request `GET /bai2/dishes`.
- Tiếp nhận:`DispatcherServlet` nhận request và định tuyến đến `DishController#showDishList`.
- Xử lý: Controller gọi `DishService#getDishes()` để lấy danh sách món ăn.
- Truyền dữ liệu sang view: Controller đưa danh sách vào `Model` với key `listDish`, sau đó trả về view name `dish-list`.
- Render:Thymeleaf đọc template `dish-list.html` và hiển thị bảng món ăn.
- Output: Client nhận về trang HTML đã render (không phải JSON).
- Ghi chú: Nếu `listDish` rỗng thì template hiện thông báo "đang cập nhật thực đơn"; nếu có dữ liệu thì hiện bảng và trạng thái còn/hết hàng.
