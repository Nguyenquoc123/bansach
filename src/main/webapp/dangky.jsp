<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Đăng ký tài khoản</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body {
            background: #f6f9fc;
        }
        .register-container {
            max-width: 500px;
            margin: 60px auto;
            background: white;
            padding: 30px;
            border-radius: 12px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
        }
        h3 {
            text-align: center;
            margin-bottom: 25px;
        }
    </style>
</head>

<body>
<%@ include file="Menu.jsp" %>

<div class="register-container">
    <h3>Đăng ký tài khoản</h3>

    <!-- Hiển thị thông báo lỗi hoặc thành công -->
    <c:if test="${not empty msg}">
        <div class="alert alert-info text-center">${msg}</div>
    </c:if>

    <form action="DangKyServelet" method="post">
        <div class="mb-3">
            <label for="hoten" class="form-label">Họ và tên</label>
            <input type="text" class="form-control" id="hoten" name="hoten" required>
        </div>

        <div class="mb-3">
            <label for="diachi" class="form-label">Địa chỉ</label>
            <input type="text" class="form-control" id="diachi" name="diachi" required>
        </div>

        <div class="mb-3">
            <label for="sodt" class="form-label">Số điện thoại</label>
            <input type="text" class="form-control" id="sodt" name="sodt" required>
        </div>

        <div class="mb-3">
            <label for="email" class="form-label">Email</label>
            <input type="email" class="form-control" id="email" name="email" required>
        </div>

        <div class="mb-3">
            <label for="tendn" class="form-label">Tên đăng nhập</label>
            <input type="text" class="form-control" id="tendn" name="tendn" required>
        </div>

        <div class="mb-3">
            <label for="pass" class="form-label">Mật khẩu</label>
            <input type="password" class="form-control" id="pass" name="pass" required>
        </div>

        <button type="submit" class="btn btn-primary w-100">Đăng ký</button>
    </form>

    <div class="text-center mt-3">
        <a href="DangNhapServelet">Đã có tài khoản? Đăng nhập</a>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
