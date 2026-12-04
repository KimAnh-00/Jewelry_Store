# Jewelry Store - Website Bán Trang Sức Trực Tuyến

Ứng dụng web thương mại điện tử bán trang sức được xây dựng theo kiến trúc MVC với **Java Spring Boot**, **Thymeleaf** và **SQL Server**.

## Tính năng chính
* **Người dùng (Customer):**
  * Đăng ký, đăng nhập tài khoản.
  * Xem danh sách sản phẩm trang sức, lọc theo danh mục (nhẫn, dây chuyền, bông tai, lắc tay, đồng hồ...).
  * Xem chi tiết sản phẩm, thêm vào giỏ hàng, cập nhật số lượng và đặt hàng.
* **Quản trị viên (Admin):**
  * Quản lý danh mục và sản phẩm (thêm, sửa, xóa, tải ảnh sản phẩm).
  * Theo dõi và quản lý danh sách đơn hàng của khách hàng.

## Công nghệ sử dụng
* **Backend:** Java, Spring Boot (Spring Web, Spring Data JPA)
* **Frontend:** HTML5, CSS3, Bootstrap, Thymeleaf
* **Database:** Microsoft SQL Server
* **Build Tool:** Maven

## Hướng dẫn cài đặt & Chạy dự án
1. **Khởi tạo cơ sở dữ liệu:** Mở SQL Server Management Studio (SSMS), tạo database tên `JewelryStoreDB` và chạy file script `Jewelry_Store.sql` đính kèm trong thư mục gốc.
2. **Cấu hình kết nối:** Mở file `src/main/resources/application.properties` và cập nhật lại thông tin `spring.datasource.username` và `spring.datasource.password` theo cấu hình SQL Server trên máy của bạn.
3. **Chạy ứng dụng:** Chạy file `SellingJewelryApplication.java` trên IDE (IntelliJ IDEA / VS Code) và truy cập trình duyệt tại địa chỉ `http://localhost:8080`.