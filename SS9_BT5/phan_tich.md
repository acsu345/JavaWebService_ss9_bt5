# Phân tích: Tại sao JSON log vượt trội hơn Text log?

Khi đẩy log lên các hệ thống giám sát tập trung như ELK (Elasticsearch, Logstash, Kibana) hoặc Datadog, định dạng JSON có 2 ưu điểm lớn sau:

1. **Dễ dàng phân tách và tìm kiếm (Structured Data):** 
   - Với Text log, hệ thống phải dùng các biểu thức Regex phức tạp để đoán xem đâu là timestamp, đâu là level. 
   - Với JSON log, các trường dữ liệu như `level`, `requestId`, `timestamp` đã được định nghĩa rõ ràng. Hệ thống monitor có thể lọc (filter) hoặc tìm kiếm chính xác các lỗi theo `requestId` chỉ trong vài giây.

2. **Hỗ trợ vẽ biểu đồ và cảnh báo theo thời gian thực:**
   - Vì máy tính có thể "hiểu" được các giá trị trong JSON, chúng ta có thể dễ dàng thống kê số lượng lỗi theo từng loại (ví dụ: đếm xem có bao nhiêu lỗi `errorCode: 500` trong 5 phút qua).
   - Từ đó, hệ thống có thể tự động vẽ biểu đồ xu hướng hoặc gửi cảnh báo về điện thoại ngay lập tức khi số lượng lỗi tăng đột biến, điều mà Text log thô rất khó thực hiện chính xác.