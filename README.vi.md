# Simple TV Launcher — bản tiếng Việt

## Nội dung thay đổi
- Thêm tiếng Việt bên cạnh Nga, Anh và Ukraina; tự chọn theo ngôn ngữ hệ thống hoặc chọn trong Cài đặt.
- Dịch 532 mục trong bảng dịch, bổ sung mô tả thời tiết và mô tả quyền Trợ năng.
- Kiểm tra cập nhật chỉ từ Releases của `regodfather91/Simple-TV-Launcher-VI`.
- Workflow `.github/workflows/build-vi.yml`: chạy thủ công, build release, ký bằng khóa riêng, kiểm tra chữ ký/căn chỉnh, xuất artifact APK. Không tự đăng Releases.

## Đưa mã lên fork
Giải nén gói mã nguồn rồi chép các file đã sửa vào repo, giữ nguyên đường dẫn. Nếu dùng GitHub web, có thể kéo thả thư mục `app` lên trang **Add file → Upload files** của repo; nó cập nhật các tệp cùng đường dẫn. Workflow cần được tạo riêng bằng **Add file → Create new file**, tên `.github/workflows/build-vi.yml`, rồi dán nội dung workflow đi kèm.
Không tải lên ZIP khóa ký hoặc thư mục chứa khóa.

## Actions Secrets
Mở https://github.com/regodfather91/Simple-TV-Launcher-VI/settings/secrets/actions
Chọn **New repository secret** và tạo đủ bốn mục:

| Name | Secret |
|---|---|
| `KEYSTORE_BASE64` | Toàn bộ nội dung tệp base64 của Hetore.jks, một dòng |
| `KEYSTORE_PASSWORD` | Giá trị **Store Password** trong Hetore.txt |
| `KEY_ALIAS` | Giá trị **Alias** trong Hetore.txt |
| `KEY_PASSWORD` | Giá trị **Key Password** trong Hetore.txt |

Chỉ sao chép GIÁ TRỊ, không kèm nhãn. Base64 KHÔNG phải mã hóa bảo mật: giữ kín như khóa gốc. Không đăng vào issue, commit hay log. Không cần gửi lại các giá trị vào chat.

## Build
1. Mở **Actions** trên fork, bật workflows nếu GitHub hỏi.
2. Chọn **Build Vietnamese APK → Run workflow → main → Run workflow**.
3. Khi workflow xanh, mở lượt chạy, tải **Artifacts → Simple-TV-Launcher-VI-signed**.
4. Giải nén artifact lấy `Simple-TV-Launcher-VI.apk`.

Lượt build đầu cần được xem log và kiểm tra cài đặt/phím remote trên TV; kiểm tra tĩnh không thay thế kiểm thử thực tế.

## Phát hành để nút cập nhật tìm thấy
Sau khi APK đã thử ổn, tạo Release trên chính fork, đính kèm APK đã ký. Tăng `versionCode` và `versionName` trong app/build.gradle.kts ở lần phát hành tiếp theo. Tag dùng dạng `v2.1`, `v2.2`… tương ứng versionName, vì bộ so phiên bản hiện tại so các thành phần số. Bản mới luôn phải ký cùng khóa. Có thể dùng tiêu đề `## Có gì mới` trong mô tả Release để hiển thị ghi chú bằng tiếng Việt.

Giữ applicationId gốc `com.simpletvlauncher`: nếu bản đang cài ký bằng khóa tác giả thì không cài đè được bằng khóa riêng. Gỡ bản cũ có thể mất cấu hình, hãy sao lưu trước.

## Đồng bộ upstream
Fork không tự thay đổi khi upstream có commit. Khi Sync fork, giữ cột tiếng Việt và logic ngôn ngữ, giải quyết xung đột nếu có, dịch các chuỗi mới rồi build và thử lại. Không dùng bản APK từ Releases repo gốc cho nhánh tiếng Việt.
