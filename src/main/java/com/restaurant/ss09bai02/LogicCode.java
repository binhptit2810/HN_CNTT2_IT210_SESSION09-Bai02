package com.restaurant.ss09bai02;

public class LogicCode {
}
/*
Phần 1 phân tích tại sao if(guestName == null) lại vô dụng
lí do nằm ở cơ chế validation mặc định của spring boot đối với
các annotation cookieValue ,requestParam hay requestHeader
- tính bắt buộc theo mặc định tham cố đc đánh dấu bằng cookieValue phải có (required = true)
- Cản trở từ vòng đời xử lí : khi 1 request gửi đến
spring boot sẽ quét tham số của hàm homepage
- hệ quả Đoạn code check đó chỉ có tác dụng nếu Spring cho phép biến guestName
 được nhận giá trị null và đi vào trong hàm

 */
