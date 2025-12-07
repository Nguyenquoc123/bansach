<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<title>Đăng nhập</title>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet">
<script
	src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</head>
<body>
	<%@ include file="Menu.jsp"%>

	<div class="container">
		<div class="card shadow-lg p-4 mt-5 mx-auto" style="max-width: 400px;">
			<h3 class="text-center mb-4">Đăng nhập</h3>

			<form action="DangNhapServelet" method="post">
				<c:if test="${not empty msg}">
					<div class="alert alert-success text-center" role="alert">
						${msg}</div>
				</c:if>

				<!-- Username -->
				<div class="mb-3">
					<label for="username" class="form-label">Tên đăng nhập</label> <input
						type="text" class="form-control" id="username" name="txtun"
						placeholder="Nhập tên đăng nhập" required>
				</div>

				<!-- Password -->
				<div class="mb-3">
					<label for="password" class="form-label">Mật khẩu</label> <input
						type="password" class="form-control" id="password" name="txtpass"
						placeholder="Nhập mật khẩu" required>
				</div>
				
				<c:if test="${sessionScope.count >= 3 }">
				<div class="mb-3">
					<!-- <div class="g-recaptcha" data-sitekey="6LfPUBAsAAAAAGHN3DC9kN5GAnXdy57uJiA5GIMY"></div> -->
					<img src="simpleCaptcha.jpg" />
    				<input type="text" name="answer" />
				</div>
				</c:if>
				
				
				<!-- Thông báo lỗi -->
				<c:if test="${not empty err}">
					<div class="alert alert-danger py-2">${err}</div>
				</c:if>

				<!-- Nút đăng nhập -->
				<div class="d-grid mb-3">
					<button type="submit" class="btn btn-primary">Đăng nhập</button>
				</div>

				<!-- Đường dẫn đăng ký -->
				<div class="text-center">
					<small>Chưa có tài khoản? <a href="dangky.jsp"
						class="text-decoration-none">Đăng ký ngay</a>
					</small>
				</div>
			</form>
		</div>
	</div>
	<script src="https://www.google.com/recaptcha/api.js" async defer></script>
	
</body>
</html>
