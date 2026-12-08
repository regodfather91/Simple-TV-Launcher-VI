# Simple TV Launcher — Tiếng Việt

**Tiếng Việt** | [Русский](README.ru.md) | [Українська](README.ua.md)

Trình khởi chạy nhẹ dành cho **Android TV**, giao diện lấy cảm hứng từ tvOS với hiệu ứng kính mờ, lưới ứng dụng, thời tiết và các phím truy cập nhanh. Không quảng cáo, không đề xuất nội dung và không dùng AndroidX.

**Phiên bản: 2.0.** Bản fork này bổ sung **tiếng Việt**, giữ lại tiếng Anh, Nga và Ukraina. Phát triển từ [dns-25/Simple-TV-Launcher](https://github.com/dns-25/Simple-TV-Launcher).

## Tải APK và cài đặt

➡️ **[Tải bản phát hành mới nhất của bản Việt hóa](https://github.com/regodfather91/Simple-TV-Launcher-VI/releases/latest)**

1. Mở bản phát hành, trong **Assets** tải tệp `Simple-TV-Launcher-VI.apk`.
2. Chép APK sang TV hoặc TV Box, cho phép ứng dụng quản lý tệp cài ứng dụng không rõ nguồn gốc, rồi mở APK để cài.
3. Vào cài đặt của launcher → ngôn ngữ ứng dụng → **Tiếng Việt**, hoặc để tự động nếu hệ thống đang dùng tiếng Việt.
4. Nếu cần dùng nút Home, cấp quyền Trợ năng cho Simple TV Launcher trong cài đặt thiết bị.

**Lưu ý chữ ký:** bản này dùng khóa ký riêng của chủ fork, khác với bản gốc. Nếu không cài đè được, hãy sao lưu cấu hình trước khi gỡ bản cũ. Các bản Việt hóa tiếp theo dùng cùng khóa để cập nhật đè.

**Kiểm tra cập nhật trong ứng dụng chỉ nhận Releases của fork này**, không tải APK từ repo gốc. Khi có lỗi, vui lòng gửi phiên bản Android/TV, các bước tái hiện và ảnh chụp màn hình qua [Issues](https://github.com/regodfather91/Simple-TV-Launcher-VI/issues).

## Tính năng

### Màn hình chính và ứng dụng
- Lưới ứng dụng dạng banner hoặc biểu tượng vuông; tùy chỉnh kích thước, số cột, vị trí và căn lề.
- Di chuyển, sắp xếp, đổi tên, ẩn ứng dụng hoặc đưa lên đầu danh sách; hỗ trợ thao tác hàng loạt.
- Hiện/ẩn ngày, tên ứng dụng, nhãn nhóm, thời tiết và các nút truy cập nhanh.
- Nhấn giữ OK để mở menu thao tác; điều khiển bằng phím điều hướng trên remote.
- Điều chỉnh cỡ chữ, độ tương phản, hiệu ứng kính và viền sáng; hỗ trợ cuộn vòng.

### Hình nền, màu sắc và hiệu ứng
- Dùng màu đơn, chuyển màu, ảnh hoặc video làm nền; chỉnh độ mờ, độ tối và độ bão hòa.
- Tự điều chỉnh màu giao diện theo nền sáng/tối.
- Tải hình nền từ [Wallhaven](https://wallhaven.cc), tự đổi hình từ thư mục hoặc nguồn trực tuyến.
- Nhiều kiểu chuyển động, có thể điều chỉnh hoặc tắt.

### Thời tiết và truy cập nhanh
- Thời tiết hiện tại, cảm giác như, dự báo theo giờ/ngày, gió, độ ẩm và lượng mưa.
- Tìm thành phố thủ công; các nguồn MET Norway, 7Timer và Bright Sky.
- Truy cập VPN/DPI, tìm kiếm giọng nói, chuyển đầu vào và trạng thái mạng.

### Hệ thống và bảo vệ
- Bảo vệ ứng dụng bằng mã PIN; khóa các mục cài đặt để tránh thao tác nhầm.
- Tùy chọn khởi động cùng thiết bị, trở về màn hình chính khi đánh thức, tự mở ứng dụng hoặc chuyển đầu vào TV.
- Sao lưu, khôi phục và đặt lại cấu hình.
- Đồng hồ 12/24 giờ; tự chọn ngôn ngữ theo hệ thống hoặc chọn thủ công.

## Ảnh minh họa từ dự án gốc

Các ảnh dưới đây là ảnh của tác giả gốc, **không phải ảnh chụp bản Việt hóa**.

<img width="1920" height="1080" alt="Màn hình chính dự án gốc" src="https://github.com/user-attachments/assets/bdc50171-cd1f-4d2b-9eb2-0d3adc442961" />
<img width="1920" height="1080" alt="Menu ứng dụng dự án gốc" src="https://github.com/user-attachments/assets/55f39c73-cec2-42e0-9300-83f936d00d95" />

## Tự build APK

Xem [hướng dẫn cấu hình Secrets và GitHub Actions](README.vi.md).

- JDK 17, Gradle 9.3.1, Android SDK 36, Build Tools 36.0.0.
- Chạy **Actions → Build Vietnamese APK → Run workflow**.
- Workflow ký bằng khóa riêng trong Actions Secrets, kiểm tra chữ ký và căn chỉnh, xuất APK trong Artifacts.
- Không đưa khóa ký, mật khẩu, `keystore.properties` hoặc tệp base64 vào mã nguồn.

Yêu cầu tối thiểu **Android 7.0 (API 24)**. APK cần được kiểm thử thực tế trên từng TV/TV Box; build thành công không đồng nghĩa mọi thiết bị đều tương thích.

## Cập nhật từ dự án gốc

Fork không tự thay đổi khi upstream có cập nhật. Khi đồng bộ cần giữ phần tiếng Việt, xử lý xung đột, dịch các chuỗi mới và kiểm thử trước khi phát hành. Bản gốc và tác giả: [dns-25](https://github.com/dns-25/Simple-TV-Launcher).

## Giấy phép

MIT — xem [LICENSE](LICENSE). Giữ nguyên ghi nhận tác giả và giấy phép của dự án gốc.
