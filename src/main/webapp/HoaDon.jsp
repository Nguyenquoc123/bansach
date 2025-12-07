<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>

<!DOCTYPE html>
<html lang="vi">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Danh sách đơn hàng</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
	rel="stylesheet">
<style>
body {
	background-color: #f8f9fa;
}

.table thead {
	background-color: #343a40;
	color: #fff;
}
</style>
</head>
<body>
	<c:import url="Menu.jsp"></c:import>
	<div class="container mt-5">
		<h3 class="text-center mb-4 fw-bold">Danh sách đơn hàng</h3>

		<table
			class="table table-hover align-middle shadow-sm bg-white rounded">
			<thead>
				<tr>
					<th>Mã hóa đơn</th>
					<th>Ngày mua</th>
					<th>Trạng thái</th>
					<th>Tổng tiền</th>
					<th class="text-center">Xem chi tiết</th>
				</tr>
			</thead>
			<tbody>
    <c:if test="${empty dsHoaDon}">
        <tr>
            <td colspan="5" class="text-center text-muted py-4">
                <i class="bi bi-inbox"></i> Không có đơn hàng nào
            </td>
        </tr>
    </c:if>

    <c:forEach var="hd" items="${dsHoaDon}">
        <tr>
            <td>${hd.maHoaDon}</td>
            <td>
                <fmt:formatDate value="${hd.ngayMua}" pattern="dd/MM/yyyy HH:mm:ss" />
            </td>
            <td>
                <c:choose>
                    <c:when test="${hd.trangThai}">
                        <span class="badge bg-success">Đã mua</span>
                    </c:when>
                    <c:otherwise>
                        <span class="badge bg-warning text-dark">Chưa mua</span>
                    </c:otherwise>
                </c:choose>
            </td>
            <td>
                <fmt:formatNumber value="${hd.tongTien}" type="number" maxFractionDigits="0" />đ
            </td>
            <td class="text-center">
                <a href="ChiTietHoaDonServelet?maHoaDon=${hd.maHoaDon}" class="btn btn-primary">
                    Xem chi tiết
                </a>
            </td>
        </tr>
    </c:forEach>
</tbody>

		</table>
	</div>

	<!-- Bootstrap + Icons -->
	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
	
</body>
</html>
