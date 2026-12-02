Thư mục chứa các tệp video (.mp4) cục bộ cho ứng dụng LingoStudy.

Hướng dẫn sử dụng:
1. Chép tệp video (định dạng .mp4) vào thư mục này, ví dụ: order_coffee.mp4
2. Trong file VideoMockDataSource.kt, gắn đường dẫn cho video tương ứng theo cú pháp:
   videoUrl = "asset:///videos/order_coffee.mp4"
3. Chạy lại ứng dụng — Media3 ExoPlayer sẽ phát trực tiếp video từ máy mà không cần kết nối mạng.
