# Nhật ký thực hiện: ứng dụng Sổ Việc

Lưu Minh Trí - K235480106104 - K59KTP.K01

## 1. Ý tưởng và yêu cầu
Làm app ghi việc cần làm: thêm, đánh dấu xong, xóa, lọc, lưu trên máy. Giao diện tiếng Việt.

## 2. Xây dựng prompt
Em dùng Claude để làm rõ ý tưởng và viết prompt.

<img src="images/01-y-tuong-prompt.png" width="600">

Prompt cuối cùng dùng trong AI Studio:

```
Tạo ứng dụng Android bằng Kotlin và Jetpack Compose tên "Sổ Việc", giao diện tiếng Việt, dùng để ghi việc cần làm.
Chức năng:
1. Thêm việc mới bằng ô nhập và nút "Thêm"; không cho thêm nội dung trống.
2. Hiển thị danh sách việc; đánh dấu hoàn thành bằng checkbox, việc đã xong bị gạch ngang.
3. Xóa từng việc.
4. Lọc: Tất cả / Chưa xong / Đã xong.
5. Hiện số việc chưa xong.
6. Lưu dữ liệu trên máy để đóng app mở lại không mất.
Giao diện Material 3, đơn giản, màu chủ đạo xanh dương. Không cần đăng nhập hay internet.
Mã nguồn phải mở và biên dịch được bằng Android Studio.
Tạo thêm file README.md giới thiệu dự án và tác giả: Lưu Minh Trí, MSSV K235480106104, lớp K59KTP.K01.
```

## 3. Sinh mã nguồn bằng Google AI Studio
Em dán prompt vào AI Studio, sau đó tải mã nguồn về dạng ZIP.

<img src="images/02-aistudio-sinh-code.png" width="600">

## 4. Đưa mã nguồn lên GitHub
Em dùng lệnh git trong CMD để push lên GitHub.

<img src="images/03-push-github.png" width="600">

## 5. Biên dịch bằng Android Studio
Bản ZIP thiếu file debug.keystore. Với sự hỗ trợ của Claude, em sửa app/build.gradle.kts để chỉ dùng file này khi nó tồn tại.

<img src="images/04-android-studio-build.png" width="600">

## 6. Chạy thử
Thiết bị chạy thử: (điền tên điện thoại hoặc máy ảo)

<img src="images/05-app-chay-tren-dien-thoai.png" width="600">

## 7. Khó khăn
Máy ảo có lúc báo "already running" nên không chạy được app. (Điền cách bạn đã xử lý)
