Phần 1 - Phân tích logic: Dựa trên mã nguồn và các quy tắc nghiệp vụ, hãy phân tích tại sao phí 
vận chuyển không chính xác khi cân nặng là số lẻ (ví dụ: 1.5kg) hoặc khoảng cách nằm 
ở các ngưỡng biên (ví dụ: 49km, 50km). Lỗi logic nào đang xảy ra trong các phép tính?

- Cân nặng số lẻ: Code đang dùng Math.floor(weightKg - 1) để tính số kg thêm. Điều này làm tròn xuống,
bỏ qua phần lẻ. Ví dụ 1.5kg → coi như chỉ 1kg, nên phí bị thiếu. Đúng ra phải dùng Math.ceil để làm tròn lên, 
vì quy tắc yêu cầu “mỗi kg hoặc phần lẻ đều tính thêm 10.000”.

- Khoảng cách ở ngưỡng biên: Code hiện tại nhân toàn bộ khoảng cách với mức phí theo ngưỡng. 
Ví dụ 50km → tính 50 * 4000 = 200.000, nhưng đúng ra phải tính 40km đầu (từ 10 đến 50) 
theo 5.000/km và phần vượt 50km mới theo 4.000/km. Vì vậy ở các điểm biên như 49km, 50km, kết quả bị sai.

Tóm lại: lỗi nằm ở việc làm tròn sai cho cân nặng (dùng floor thay vì ceil) và tính phí 
khoảng cách sai cách (áp dụng một mức cho toàn bộ quãng đường thay vì chia đoạn).