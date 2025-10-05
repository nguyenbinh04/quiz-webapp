QUIZ WEB APP - NetBeans + GlassFish

Nội dung: Project web đơn giản (JSP + Servlet) kết nối MySQL, sẵn sàng import vào NetBeans và chạy bằng GlassFish.

Hướng dẫn nhanh:
1) Cài MySQL và tạo database cùng bảng:

   CREATE DATABASE quizdb CHARACTER SET utf8mb4;
   USE quizdb;

   CREATE TABLE questions (
     id INT AUTO_INCREMENT PRIMARY KEY,
     question_text VARCHAR(255),
     option1 VARCHAR(100),
     option2 VARCHAR(100),
     option3 VARCHAR(100),
     correct_option INT
   );

   INSERT INTO questions (question_text, option1, option2, option3, correct_option) VALUES
   ('HTML là viết tắt của gì?', 'Hyper Text Markup Language', 'HighText Machine Language', 'Hyperlink Model Language', 1),
   ('CSS dùng để làm gì?', 'Tạo bố cục trang', 'Trang trí giao diện', 'Lưu dữ liệu', 2),
   ('Java là ngôn ngữ kiểu gì?', 'Thông dịch', 'Biên dịch', 'Cả hai', 3);

2) Mở NetBeans -> File -> New Project -> Java Web -> Web Application from Existing Sources.
   Chọn thư mục chứa project (thư mục gốc có file README.txt).
   Chọn Server: GlassFish Server (đã cài).
   Java EE Version: Jakarta EE 9 / Servlet 5 (tùy GlassFish bạn đang dùng).

3) Thêm driver MySQL (mysql-connector-java) vào Libraries của project:
   - Tải mysql-connector-java (ví dụ 8.0.x) và copy .jar vào thư mục 'lib' hoặc Add Library trong NetBeans.

4) Mở file src/util/DBConnect.java, sửa URL, USER, PASS theo MySQL của bạn.

5) Run project trên GlassFish (Right click project -> Run).
   Mở trình duyệt: http://localhost:8080/YourProjectName/

6) Deploy lên Render.com:
   - Build WAR: Clean and Build Project -> file dist/YourProjectName.war
   - Trên Render, tạo Web Service, runtime Java, upload WAR.
   - Cập nhật DB connection: tốt nhất dùng MySQL hosting (db4free.net, cleardb, hoặc MySQL trên cloud).

Ghi chú:
- Nếu GlassFish báo lỗi liên quan đến Jakarta packages, chọn Jakarta Servlet API tương thích (GlassFish 6 hỗ trợ Jakarta EE 9).
- Nếu bạn muốn mình cấu hình thêm (thêm nbproject, hay build.xml), báo mình biết — mình sẽ dựng thêm.
