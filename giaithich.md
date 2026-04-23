Phần 1 - Phân tích

Tại sao nếu không có Transaction, khi bước "Hoàn kho" bị lỗi, đơn hàng vẫn bị đổi trạng thái thành "CANCELLED"?**
- Do mặc định các câu lệnh cập nhật CSDL chạy ở chế độ auto-commit. Khi lệnh `session.merge(order)` (hay `update`) thực thi xong, nó tự động lưu thay đổi ngay lập tức vào CSDL. Khi lệnh hoàn kho phía sau bị lỗi, 
lệnh cập nhật đơn hàng trước đó không thể quay lui (rollback).

Điều này gây thiệt hại gì cho kho hàng?**
- Gây thất thoát số liệu: Đơn hàng bị hủy (tức là không giao khách hàng) nhưng số lượng hàng thực tế bị trừ đi lại không được cộng trả lại vào kho. 
Dẫn đến sai lệch số lượng hàng tồn (trên hệ thống ít hơn thực tế), ảnh hưởng tới việc lên kế hoạch nhập xuất hàng hoặc bị lỗi khi bán hàng vì hệ thống báo hết hàng trong khi thực tế vẫn còn.

