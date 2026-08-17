3. Giải thích cơ chế nạp profile động
   Cơ chế này của Spring Boot hoạt động theo nguyên tắc "Externalized Configuration":

Phát hiện Profile: Khi ứng dụng khởi chạy, Spring Boot đọc giá trị spring.profiles.active từ tệp application.properties gốc.

Nạp chồng (Overlay): Spring sẽ tìm kiếm các tệp có định dạng application-{profile}.properties. Nó sẽ nạp cấu hình từ application.properties trước, sau đó nạp đè cấu hình từ tệp profile cụ thể lên. Những thuộc tính trùng lặp trong tệp profile sẽ được ưu tiên sử dụng.

Kích hoạt Bean: Các Starter của Spring AI dựa trên các thuộc tính này để khởi tạo các Bean kết nối (ChatModel) tương ứng. Nếu thuộc tính nào được đặt là none, Bean đó sẽ không được khởi tạo, giúp hệ thống không bị lỗi khi không tìm thấy server (như Ollama).

4. Minh chứng chạy thực tế 
- chạy local: INFO --- [main] c.e.a.AiLogisticsApplication : The following 1 profile is active: "local"
  INFO --- [main] o.s.b.w.embedded.tomcat.TomcatWebServer : Tomcat started on port 8080
- chạy cloud: INFO --- [main] c.e.a.AiLogisticsApplication : The following 1 profile is active: "cloud"
  INFO --- [main] o.s.b.w.embedded.tomcat.TomcatWebServer : Tomcat started on port 8080