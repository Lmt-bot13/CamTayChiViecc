# Sổ Việc

**Sổ Việc** là ứng dụng Android ghi chép công việc cần làm gọn nhẹ, được xây dựng bằng **Kotlin** và **Jetpack Compose** theo ngôn ngữ thiết kế **Material 3** với tông màu chủ đạo **xanh dương**. Ứng dụng hoạt động hoàn toàn ngoại tuyến (không cần đăng nhập hay kết nối Internet) và lưu trữ dữ liệu trực tiếp trên thiết bị.

## Tác giả

- **Họ và tên:** Lưu Minh Trí
- **MSSV:** K235480106104
- **Lớp:** K59KTP.K01

## Tính năng chính

1. **Thêm việc mới nhanh chóng:** Nhập nội dung vào ô nhập liệu và nhấn nút **Thêm** (hoặc phím Done trên bàn phím). Ứng dụng tự động kiểm tra và không cho phép thêm nội dung trống hoặc chỉ chứa khoảng trắng.
2. **Đánh dấu hoàn thành trực quan:** Chạm vào ô vuông (checkbox) hoặc thẻ công việc để chuyển đổi trạng thái; công việc đã hoàn thành sẽ tự động được gạch ngang và làm mờ.
3. **Xóa từng công việc:** Nhấn biểu tượng thùng rác để xóa công việc, kèm thanh thông báo có nút **Hoàn tác** phòng trường hợp xóa nhầm.
4. **Bộ lọc linh hoạt:** Lọc nhanh danh sách theo 3 trạng thái: **Tất cả**, **Chưa xong**, **Đã xong** kèm số lượng từng nhóm.
5. **Theo dõi tiến độ:** Hiển thị rõ số việc chưa xong cùng thanh tiến độ hoàn thành ngay trên phần đầu màn hình.
6. **Lưu trữ bền vững trên thiết bị:** Sử dụng **Room Database (SQLite)** để giữ nguyên dữ liệu khi đóng ứng dụng hoặc khởi động lại máy.
7. **Thông tin ứng dụng:** Nút thông tin (i) ở góc trên bên phải hiển thị giới thiệu ứng dụng và thông tin tác giả.

## Công nghệ sử dụng

- **Ngôn ngữ:** Kotlin
- **Giao diện:** Jetpack Compose, Material Design 3, phông chữ *Be Vietnam Pro* hỗ trợ tiếng Việt sắc nét
- **Kiến trúc:** MVVM (`ViewModel` + `StateFlow` + `Repository`)
- **Bất đồng bộ:** Kotlin Coroutines & Flow
- **Lưu trữ cục bộ:** Room Database (KSP)
- **Tải ảnh minh họa:** Coil Compose

## Cấu trúc mã nguồn

```text
app/src/main/java/com/example/
├── MainActivity.kt              # Điểm khởi chạy ứng dụng, cấu hình edge-to-edge và khởi tạo ViewModel
├── data/
│   ├── TaskEntity.kt            # Bảng dữ liệu công việc (Room Entity)
│   ├── TaskDao.kt               # Truy vấn thêm, cập nhật, xóa, lấy danh sách (Flow)
│   ├── TaskDatabase.kt          # Singleton quản lý cơ sở dữ liệu SQLite
│   └── TaskRepository.kt        # Lớp trung gian truy xuất dữ liệu
└── ui/
    ├── TaskViewModel.kt         # Quản lý trạng thái giao diện, bộ lọc, kiểm tra nhập rỗng, hoàn tác
    ├── SoViecScreen.kt          # Màn hình chính Material 3
    ├── DateFormatter.kt         # Định dạng ngày giờ tiếng Việt
    ├── components/
    │   ├── TaskCard.kt          # Thẻ hiển thị từng công việc
    │   └── AboutDialog.kt       # Hộp thoại giới thiệu ứng dụng và tác giả
    └── theme/
        ├── Color.kt             # Bảng màu xanh dương (Sáng & Tối)
        ├── Type.kt              # Bộ kiểu chữ Be Vietnam Pro
        └── Theme.kt             # Chủ đề Material 3 của ứng dụng
```

## Cách mở và biên dịch bằng Android Studio

1. Mở **Android Studio** (khuyến nghị phiên bản mới hỗ trợ AGP 9.x và JDK 17+).
2. Chọn **Open** và trỏ tới thư mục gốc của dự án này.
3. Chờ Android Studio đồng bộ Gradle (**Sync Project with Gradle Files**).
4. Chọn thiết bị thật hoặc máy ảo (Android 7.0 / API 24 trở lên).
5. Nhấn **Run** (hoặc `Shift + F10`) để biên dịch và cài đặt ứng dụng **Sổ Việc**.
