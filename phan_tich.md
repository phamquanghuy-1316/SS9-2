# Phân Tích Cấp Độ Log

## Quy Tắc Nghiệp Vụ
- **INFO**: Ghi nhận khi thao tác diễn ra thành công
- **WARN**: Cảnh báo khi có lỗi liên quan đến dữ liệu khách hàng nhập (dữ liệu hết hạn, sai format, v.v.)
- **ERROR**: Ghi nhận các lỗi hệ thống nghiêm trọng cần sửa gấp (lỗi database, kết nối, logic hệ thống)

## Phân Tích 3 Trường Hợp

### 1. Code = "VIP" (Thành công)
- **Cấp độ**: **INFO**
- **Lý do**: Đây là kết quả thành công của hệ thống. Khách hàng nhập đúng mã VIP, hệ thống xử lý thành công.
- **Log**: `logger.info("Áp dụng thành công cho user: {}", userId);`

### 2. Code = "EXPIRED" (Mã hết hạn)
- **Cấp độ**: **WARN**
- **Lý do**: Đây là lỗi liên quan đến dữ liệu người dùng nhập (mã đã hết hạn). Không phải lỗi hệ thống, sếp không cần quan tâm ngay lập tức nhưng cần biết để phân tích hành vi khách hàng.
- **Log**: `logger.warn("Mã giảm giá đã hết hạn: {}", code);`

### 3. Lỗi Kết Nối Database
- **Cấp độ**: **ERROR**
- **Lý do**: Đây là lỗi hệ thống nghiêm trọng. Kết nối database bị mất là vấn đề cần sửa gấp, ảnh hưởng đến toàn hệ thống.
- **Log**: `logger.error("Lỗi mất kết nối DB khi check mã: {}", code);`

## Kết Luận
Việc phân loại log đúng giúp:
- Sếp dễ dàng lọc các lỗi hệ thống thực sự cần xử lý gấp (ERROR)
- Phân biệt được lỗi do khách hàng (WARN) và lỗi hệ thống (ERROR)
- Dễ dàng giám sát tình trạng ứng dụng thông qua log levels

