<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<%@ include file="/WEB-INF/common/header.jsp" %>

<div class="text-center mb-4">
	<h1 class="fw-bold">백절불굴의 투지로<br>특전사가 되기를 포기하지 마라</h1>
</div>

<%-- 나의 현재 점수 --%>
<c:if test="${not empty summary}">
	<div class="row justify-content-center mb-4">
		<div class="col-lg-10">
			<div class="card shadow-sm border-0">
				<div class="card-header bg-dark text-white d-flex justify-content-between align-items-center">
					<span class="fw-semibold">나의 체력평가 예상 점수</span>
					<span>
						<span class="fs-4 fw-bold">${summary.total}</span>
						<span class="text-white-50"> / ${summary.maxTotal}점</span>
					</span>
				</div>
				<div class="card-body">

					<%-- 판정 안내 --%>
					<c:choose>
						<c:when test="${summary.failed}">
							<div class="alert alert-danger py-2">
								등외 종목이 ${summary.failCount}개예요. 3종목 이상 등외면 불합격이에요.
							</div>
						</c:when>
						<c:when test="${summary.failCount gt 0}">
							<div class="alert alert-warning py-2">
								등외 종목이 ${summary.failCount}개 있어요. 3개 이상이 되지 않도록 보완하세요.
							</div>
						</c:when>
					</c:choose>
					<c:if test="${not summary.complete}">
						<div class="small text-muted mb-2">
							${summary.targetCount}종목 중 ${summary.recordedCount}종목만 기록이 있어요. 합계는 기록이 있는 종목만 더한 값이에요.
						</div>
					</c:if>

					<%-- 종목별 점수 --%>
					<div class="row row-cols-2 row-cols-md-5 g-2">
						<c:forEach var="s" items="${summary.scores}">
							<div class="col">
								<a href="<c:url value='/RecordController/${s.exercise}' />" class="text-decoration-none">
									<div class="border rounded p-2 h-100 text-center
										${s.fail ? 'border-danger bg-danger-subtle' : ''}
										${s.best ? 'border-success bg-success-subtle' : ''}">
										<div class="small text-muted">${s.name}</div>
										<c:choose>
											<c:when test="${s.notApplicable}">
												<div class="fw-semibold text-muted">해당 없음</div>
											</c:when>
											<c:when test="${not s.recorded}">
												<div class="fw-semibold text-muted">기록 없음</div>
											</c:when>
											<c:otherwise>
												<div class="fs-5 fw-bold text-dark">${s.score}점</div>
												<div class="small text-muted">${s.basis}</div>
											</c:otherwise>
										</c:choose>
									</div>
								</a>
							</div>
						</c:forEach>
					</div>

				</div>
			</div>
		</div>
	</div>
</c:if>

<%-- 오늘의 날씨 + 추천 페이스 --%>
<div class="row justify-content-center mb-4">
	<div class="col-lg-10">
		<div class="card shadow-sm border-0">
			<div class="card-header bg-dark text-white fw-semibold d-flex justify-content-between align-items-center">
				오늘의 러닝 컨디션
				<a href="<c:url value='/weather' />" class="btn btn-sm btn-outline-light">날씨 기록 보기</a>
			</div>
			<div class="card-body">
				<div class="row g-3">

					<%-- 왼쪽: 날씨 --%>
					<div class="col-md-6">
						<c:choose>
							<c:when test="${not empty weather}">
								<div class="card h-100 border-0 bg-primary-subtle">
									<div class="card-body d-flex align-items-center justify-content-between">
										<div>
											<div class="text-muted small">현재 날씨 · ${weather.forecastTime} 기준</div>
											<div class="fs-5 fw-semibold">${weather.icon} ${weather.condition}</div>
										</div>
										<div class="display-6 fw-bold">
											<fmt:formatNumber value="${weather.temperature}" maxFractionDigits="1" />°C
										</div>
									</div>
								</div>
							</c:when>
							<c:otherwise>
								<div class="alert alert-secondary h-100 mb-0 d-flex align-items-center justify-content-center">
									날씨 정보를 불러오지 못했어요.
								</div>
							</c:otherwise>
						</c:choose>
					</div>

					<%-- 오른쪽: 추천 페이스 --%>
					<div class="col-md-6">
						<div class="card h-100 border-0 bg-success-subtle">
							<div class="card-body">
								<div class="text-muted small">3km 추천 페이스 (1km당)</div>
								<c:choose>
									<c:when test="${not empty pace and not empty pace.message}">
										<div class="fs-3 fw-bold"><c:out value="${pace.message}" /></div>
									</c:when>
									<c:otherwise>
										<div class="fs-5 fw-semibold text-muted">준비 중</div>
									</c:otherwise>
								</c:choose>
							</div>
						</div>
					</div>

				</div>
			</div>
		</div>
	</div>
</div>

<p class="text-center text-muted">기록할 종목을 선택하세요</p>

<div class="row row-cols-1 row-cols-sm-2 row-cols-lg-3 g-3">
	<c:forEach var="item" items="pushup:팔굽혀펴기:횟수,situp:윗몸일으키기:횟수,pullup:턱걸이:횟수,running240m:240m 왕복달리기:시간,running3km:3km 달리기:시간">
		<c:set var="parts" value="${item.split(':')}" />
		<div class="col">
			<a href="<c:url value='/RecordController/${parts[0]}' />" class="text-decoration-none">
				<div class="card h-100 shadow-sm">
					<div class="card-body">
						<span class="badge ${parts[2] eq '횟수' ? 'text-bg-primary' : 'text-bg-success'} mb-2">${parts[2]}</span>
						<h5 class="card-title text-dark mb-0">${parts[1]}</h5>
					</div>
				</div>
			</a>
		</div>
	</c:forEach>
</div>

<%@ include file="/WEB-INF/common/footer.jsp" %>