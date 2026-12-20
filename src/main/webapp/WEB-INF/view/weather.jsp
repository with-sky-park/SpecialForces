<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<c:set var="title" value="날씨 기록" />
<%@ include file="/WEB-INF/common/header.jsp" %>

<div class="row justify-content-center">
	<div class="col-lg-10">

		<h3 class="fw-bold mb-3">저장된 날씨 기록</h3>

		<%-- 기간 검색 --%>
		<div class="card shadow-sm mb-3">
			<div class="card-body">
				<form action="<c:url value='/weather' />" method="get" class="row g-2 align-items-end">
					<div class="col-sm-4">
						<label class="form-label small mb-1">시작일</label>
						<input type="date" name="start" value="${start}" class="form-control">
					</div>
					<div class="col-sm-4">
						<label class="form-label small mb-1">종료일</label>
						<input type="date" name="end" value="${end}" class="form-control">
					</div>
					<div class="col-sm-4">
						<button type="submit" class="btn btn-dark w-100">검색</button>
					</div>
				</form>

				<%-- 빠른 기간 선택 --%>
				<div class="mt-2 d-flex gap-2">
					<a class="btn btn-sm btn-outline-secondary"
					   href="<c:url value='/weather'><c:param name='start' value='${today}' /><c:param name='end' value='${today}' /></c:url>">오늘</a>
					<a class="btn btn-sm btn-outline-secondary"
					   href="<c:url value='/weather'><c:param name='start' value='${today.minusDays(6)}' /><c:param name='end' value='${today}' /></c:url>">최근 7일</a>
					<a class="btn btn-sm btn-outline-secondary"
					   href="<c:url value='/weather'><c:param name='start' value='${today.minusDays(29)}' /><c:param name='end' value='${today}' /></c:url>">최근 30일</a>
				</div>
			</div>
		</div>

		<c:choose>
			<c:when test="${not empty listError}">
				<div class="alert alert-danger">${listError}</div>
			</c:when>
			<c:when test="${empty stats}">
				<div class="alert alert-light border text-center">
					${start} ~ ${end} 기간에 저장된 날씨가 없어요.<br>
					<span class="small text-muted">메인 화면을 열 때마다 그 시각의 날씨가 자동으로 저장돼요.</span>
				</div>
			</c:when>
			<c:otherwise>

				<%-- 통계 (가공) --%>
				<div class="row row-cols-2 row-cols-md-4 g-2 mb-3">
					<div class="col">
						<div class="card border-0 bg-light h-100 text-center p-2">
							<div class="small text-muted">저장된 기록</div>
							<div class="fs-4 fw-bold">${stats.count}건</div>
						</div>
					</div>
					<div class="col">
						<div class="card border-0 bg-primary-subtle h-100 text-center p-2">
							<div class="small text-muted">평균 기온</div>
							<div class="fs-4 fw-bold"><fmt:formatNumber value="${stats.average}" maxFractionDigits="1" />°C</div>
						</div>
					</div>
					<div class="col">
						<div class="card border-0 bg-info-subtle h-100 text-center p-2">
							<div class="small text-muted">최저 기온</div>
							<div class="fs-4 fw-bold"><fmt:formatNumber value="${stats.min}" maxFractionDigits="1" />°C</div>
						</div>
					</div>
					<div class="col">
						<div class="card border-0 bg-danger-subtle h-100 text-center p-2">
							<div class="small text-muted">최고 기온</div>
							<div class="fs-4 fw-bold"><fmt:formatNumber value="${stats.max}" maxFractionDigits="1" />°C</div>
						</div>
					</div>
				</div>

				<%-- 날씨 종류별 분류 --%>
				<div class="mb-3">
					<span class="small text-muted me-2">날씨 분류</span>
					<c:forEach var="e" items="${conditionCounts}">
						<span class="badge rounded-pill text-bg-secondary me-1">${e.key} ${e.value}회</span>
					</c:forEach>
				</div>

				<%-- 기록 목록 --%>
				<div class="card shadow-sm">
					<div class="card-header fw-semibold">${start} ~ ${end}</div>
					<div class="card-body p-0">
						<table class="table table-hover align-middle mb-0">
							<thead class="table-light">
								<tr>
									<th>날짜</th>
									<th>시각</th>
									<th>날씨</th>
									<th class="text-end">기온</th>
								</tr>
							</thead>
							<tbody>
								<c:forEach var="w" items="${logs}">
									<tr>
										<td>${w.logDate}</td>
										<td>${w.forecastTime}</td>
										<td>${w.icon} ${w.weatherCondition}</td>
										<td class="text-end fw-semibold
											${w.temperature lt 0 ? 'text-primary' : (w.temperature ge 25 ? 'text-danger' : '')}">
											<fmt:formatNumber value="${w.temperature}" maxFractionDigits="1" />°C
										</td>
									</tr>
								</c:forEach>
							</tbody>
						</table>
					</div>
				</div>

			</c:otherwise>
		</c:choose>

	</div>
</div>

<%@ include file="/WEB-INF/common/footer.jsp" %>