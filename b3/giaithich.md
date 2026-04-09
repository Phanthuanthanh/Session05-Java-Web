1) Data Flow: từ View A đến View B
1. Ở `dish-list.html`, người dùng bấm link **"Chỉnh sửa"** của từng món.
   - Link dùng `th:href="@{|/bai3/edit/${d.id}|}"`, nên ID của món được gắn vào URL.
2. Request đi tới `AdminDishController.editPage(@PathVariable("id") int id, Model model)`.
   - Controller nhận `id` từ URL qua `@PathVariable`.
3. Controller gọi `dishService.getById(id)` trong `AdminDishService`.
   - Service tìm món theo ID trong danh sách `menu` và trả về đối tượng `Dish` (hoặc `null`).
4. Nếu tìm thấy món:
   - Controller đưa dữ liệu vào Model bằng `model.addAttribute("dish", dish)`.
   - Trả về view `edit-dish`.
5. Ở `edit-dish.html`, form nhận object `dish` để hiển thị dữ liệu sẵn có cho người dùng sửa.

> Nhánh lỗi: nếu không tìm thấy món (`dish == null`), Controller quay lại `dish-list` và đẩy thông báo lỗi vào model.

2) Các biểu thức Thymeleaf dùng để binding dữ liệu

- `th:each="d : ${listDish}"`: lặp danh sách món ở View A.
- `th:text="${d.id}"`, `th:text="${d.name}"`, `th:text="${d.price}"`: hiển thị dữ liệu từng món.
- `th:href="@{|/bai3/edit/${d.id}|}"`: gắn ID vào URL để mở trang sửa đúng món.
- `th:object="${dish}"`: gán object form ở View B.
- `th:field="*{id}"`, `th:field="*{name}"`, `th:field="*{price}"`, `th:field="*{isAvailable}"`: bind từng input/select với thuộc tính của `dish`.
- `th:if="${error}"` + `th:text="${error}"`: binding thông báo lỗi khi có dữ liệu lỗi từ Controller.
