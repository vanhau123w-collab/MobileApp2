# Ứng dụng Android Đăng ký và Đăng nhập

Dự án này là một ứng dụng Android đơn giản, trình bày các chức năng xác thực người dùng cơ bản bao gồm Đăng ký và Đăng nhập, được xây dựng bằng Java và kết nối tới một API backend được viết bằng Node.js.

## Chức năng chính

- **Đăng ký tài khoản**: Người dùng có thể tạo một tài khoản mới bằng cách cung cấp tên đăng nhập, họ và tên, email và mật khẩu.
- **Đăng nhập**: Người dùng đã có tài khoản có thể đăng nhập bằng email và mật khẩu.
- **Giao diện Material Design**: Giao diện người dùng được thiết kế theo phong cách Material Design hiện đại, mang lại trải nghiệm sạch sẽ và trực quan.
- **Xác thực dữ liệu**: Ứng dụng kiểm tra dữ liệu đầu vào của người dùng (ví dụ: trường không được để trống, định dạng email) ngay trên giao diện để cung cấp phản hồi tức thì.

## Công nghệ sử dụng

- **Ngôn ngữ**: Java
- **Kiến trúc**: Giao diện người dùng được xây dựng bằng XML Layouts.
- **Thư viện chính**:
  - **Retrofit**: Để thực hiện các cuộc gọi mạng (HTTP requests) đến API một cách hiệu quả.
  - **Gson**: Để chuyển đổi giữa các đối tượng Java và định dạng JSON.
  - **Android Material Components**: Để xây dựng giao diện người dùng theo phong cách Material Design.

## Hướng dẫn cài đặt và chạy dự án

Để chạy được ứng dụng này, bạn cần chuẩn bị cả backend và frontend.

### 1. Backend (Node.js API)

- Clone và chạy project API Node.js từ repository: `https://github.com/teehihi/nodejs-api-dacsanviet`
- Đảm bảo server API đang chạy trên máy tính của bạn (thường bằng lệnh `npm start` hoặc `node app.js`).
- Mặc định, server sẽ chạy tại `http://localhost:3000` (hoặc một cổng khác do bạn cấu hình).

### 2. Frontend (Android App)

1.  **Mở dự án**: Mở dự án này bằng Android Studio.

2.  **Cấu hình địa chỉ IP của API**:
    - Mở file: `app/src/main/java/com/example/mobileapp2/network/ApiClient.java`.
    - Tìm đến dòng `private static final String BASE_URL = ...;`
    - **Nếu bạn chạy ứng dụng trên máy ảo (Emulator)**, giữ nguyên địa chỉ:
      ```java
      private static final String BASE_URL = "http://10.0.2.2:3000/";
      ```
      *(Lưu ý: Thay `3000` bằng cổng thực tế của server API nếu khác)*
    - **Nếu bạn chạy ứng dụng trên điện thoại thật**, hãy thay `10.0.2.2` bằng địa chỉ IP của máy tính trong mạng Wi-Fi:
      ```java
      private static final String BASE_URL = "http://<IP-may-tinh-cua-ban>:3000/";
      ```
      *(Lưu ý: Điện thoại và máy tính phải kết nối cùng một mạng Wi-Fi)*

3.  **Chạy ứng dụng**: Nhấn nút "Run" trong Android Studio để cài đặt và chạy ứng dụng trên máy ảo hoặc điện thoại thật.

---
*Dự án được thực hiện nhằm mục đích học tập và trình bày các kỹ năng phát triển ứng dụng Android cơ bản.*
