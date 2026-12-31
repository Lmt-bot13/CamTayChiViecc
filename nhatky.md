# Nhật ký thực hiện: ứng dụng Sổ Việc

Lưu Minh Trí - K235480106104 - K59KTP.K01

## 1. Ý tưởng và yêu cầu
Làm app ghi việc cần làm: thêm, đánh dấu xong, xóa, lọc, lưu trên máy. Giao diện tiếng Việt.

## 2. Xây dựng prompt
Em dùng Claude để làm rõ ý tưởng và viết prompt.

<img width="773" height="838" alt="{A7E56005-4965-4F66-9DCB-F585D2038310}" src="https://github.com/user-attachments/assets/6c3f6698-c747-4ff3-8da6-0cb7fb5d608b" />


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

<img width="1917" height="1018" alt="image" src="https://github.com/user-attachments/assets/b8e6f6f3-7b85-4b20-9b8b-b7b77aefa515" />


## 4. Đưa mã nguồn lên GitHub
Em dùng lệnh git trong CMD để push lên GitHub.

<img width="922" height="289" alt="image" src="https://github.com/user-attachments/assets/ee5b909f-b934-4463-aa2d-798d097db225" />


## 5. Biên dịch bằng Android Studio
<img width="1920" height="1080" alt="{1EDFCCF4-AADF-499D-BE67-892D1B2DEABC}" src="https://github.com/user-attachments/assets/d8c98550-27ee-4f1b-85e1-31e1f3ebd7ca" />


## 6. Chạy thử
Thiết bị chạy thử:

<img width="1920" height="1080" alt="{9D4C9EBB-3757-4A1A-910A-5E031DA9E525}" src="https://github.com/user-attachments/assets/ddc3f90d-d4b2-4d92-b103-8216f597ea42" />



