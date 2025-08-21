
# MSB Eye Toggle (Android)
Ứng dụng Android tối giản: chỉ có tính năng bấm vào icon con mắt để Ẩn/Hiện số tiền "22,450,000 VND".
Các nút khác chỉ là hình nền, không có chức năng.

## Cách build APK nhanh trong Android Studio
1) Mở Android Studio > **Open** > chọn thư mục `MSB_EyeToggle`.
2) Chờ Gradle sync xong. (Nếu Studio hỏi nâng cấp plugin, có thể **Keep** cấu hình hiện tại 8.5.2/1.9.24).
3) Vào **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
4) APK sẽ nằm ở `app/build/outputs/apk/debug/app-debug.apk`.
   Bạn có thể cài trực tiếp lên máy Android.

## Ghi chú
- Min SDK: 24 (Android 7.0).
- Mã nguồn Kotlin + ViewBinding.
- Ảnh nền lấy từ screenshot bạn gửi.
- Chuỗi số tiền có thể đổi trong `res/values/strings.xml` (key: `amount_visible`).

## Tùy chỉnh nhanh
- Đổi số tiền: sửa `strings.xml`.
- Đổi trạng thái mặc định (ẩn/hiện): sửa biến `visible` trong `MainActivity.kt`.
