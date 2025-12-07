<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div class="col-2 sidebar">
	<h4 class="text-center mb-4">Admin</h4>
	<a href="ThongKeController">🏠 Quản lý loại</a> 
	<a href="CategoryController">📦 Quản lý sách</a> 
	<a href="NewsController">🛒 Xác nhận đơn hàng</a> 
	<a href="KhachHangController">👤 Danh sách đơn hàng</a>
	<a href="KhachHangController">👤 </a>
	<%-- <c:if test="${sessionScope.user.role == 'admin' }">
		<a href="DangXuatController">➡️ Đăng xuất</a>
	</c:if>
	 --%>
</div>