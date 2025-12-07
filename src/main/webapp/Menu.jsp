
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
    <div class="container-fluid">
        <a class="navbar-brand" href="SachServelet">Công ty sách ABC</a>

        <button class="navbar-toggler" type="button" data-bs-toggle="collapse"
            data-bs-target="#navbarNav">
            <span class="navbar-toggler-icon"></span>
        </button>

        <div class="collapse navbar-collapse" id="navbarNav">
            <ul class="navbar-nav me-auto">
                <li class="nav-item">
                    <a class="nav-link" href="SachServelet">Trang chủ</a>
                </li>

                <li class="nav-item">
                    <a class="nav-link" href="GioHangServelet">Giỏ hàng</a>
                </li>

                <c:if test="${not empty sessionScope.un}">
                    <li class="nav-item"><a class="nav-link" href="GioHangServelet?dathang=true">Xác nhận đặt mua</a></li>
                    <li class="nav-item"><a class="nav-link" href="HoaDonServelet">Lịch sử thanh toán</a></li>
                    <li class="nav-item"><a class="nav-link" href="KhachHangServelet">Thông tin khách hàng</a></li>
                    <li class="nav-item"><a class="nav-link" href="DangXuatServelet">Đăng xuất</a></li>
                    <li class="nav-item"><a class="nav-link text-warning" href="#">Xin chào: ${sessionScope.un.getHoTen()}</a></li>
                </c:if>

                <c:if test="${empty sessionScope.un}">
                    <li class="nav-item"><a class="nav-link" href="DangNhapServelet">Đăng nhập</a></li>
                </c:if>
            </ul>
        </div>
    </div>
</nav>

