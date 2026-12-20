<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%-- situp.jsp --%>
<c:set var="title" value="윗몸일으키기" />
<c:set var="exercise" value="situp" />
<c:set var="dateField" value="${exercise}Date" />
<c:set var="keyField" value="${exercise}Key" />
<%@ include file="/WEB-INF/common/header.jsp" %>

<%-- 이 종목의 현재 배점 --%>
<c:if test="${not empty score}">
	<div class="row justify-content-center mb-3">
		<div class="col-md-8 col-lg-6">
			<c:choose>
				<c:when test="${score.notApplicable}">
					<div class="alert alert-secondary mb-0">이 종목은 평가 대상이 아니에요.</div>
				</c:when>
				<c:when test="${not score.recorded}">
					<div class="alert alert-light border mb-0">
						아직 기록이 없어요. 기록을 저장하면 예상 배점이 표시돼요.
					</div>
				</c:when>
				<c:otherwise>
					<div class="card border-0 shadow-sm
						${score.fail ? 'bg-danger-subtle' : (score.best ? 'bg-success-subtle' : 'bg-info-subtle')}">
						<div class="card-body d-flex align-items-center justify-content-between">
							<div>
								<div class="text-muted small">현재 예상 배점</div>
								<div class="small">기준 기록: <strong>${score.basis}</strong></div>
							</div>
							<div class="text-end">
								<span class="display-6 fw-bold">${score.score}</span><span class="text-muted"> / 8점</span>
								<c:if test="${score.fail}"><div class="badge text-bg-danger">등외</div></c:if>
								<c:if test="${score.best}"><div class="badge text-bg-success">만점</div></c:if>
							</div>
						</div>
					</div>
				</c:otherwise>
			</c:choose>
		</div>
	</div>
</c:if>

<div class="row justify-content-center">
	<div class="col-md-8 col-lg-6">
		<div class="card shadow-sm">
			<div class="card-header bg-primary text-white">
				<h4 class="mb-0">${title} 기록</h4>
			</div>
			<div class="card-body">

				<c:choose>
					<c:when test="${param.result eq 'success'}">
						<div class="alert alert-success">저장했습니다.</div>
					</c:when>
					<c:when test="${param.result eq 'deleted'}">
						<div class="alert alert-warning">삭제했습니다.</div>
					</c:when>
					<c:when test="${not empty param.error}">
						<div class="alert alert-danger"><c:out value="${param.error}" /></div>
					</c:when>
				</c:choose>

				<form action="<c:url value='/RecordController/${exercise}' />" method="post">
					<div class="mb-3">
						<label class="form-label">날짜</label>
						<input type="date" name="date" class="form-control">
						<div class="form-text">비워 두면 오늘 날짜로 저장돼요.</div>
					</div>
					<div class="mb-3">
						<label class="form-label">횟수</label>
						<div class="input-group">
							<input type="number" name="reps" min="1" class="form-control" required>
							<span class="input-group-text">회</span>
						</div>
					</div>
					<div class="form-check form-switch mb-3">
						<input class="form-check-input" type="checkbox" name="practice" id="practice">
						<label class="form-check-label" for="practice">연습 기록</label>
					</div>
					<div class="mb-4">
						<label class="form-label">세트</label>
						<div class="input-group">
							<input type="number" name="sets" min="1" value="1" class="form-control">
							<span class="input-group-text">세트</span>
						</div>
						<div class="form-text">연습 기록일 때만 반영돼요.</div>
					</div>
					<button type="submit" class="btn btn-primary w-100">저장</button>
				</form>

			</div>
		</div>
	</div>
</div>

<%-- 기록 목록 --%>
<div class="row justify-content-center mt-4">
	<div class="col-lg-10">
		<div class="card shadow-sm">

			<%-- 변경 1: 헤더 오른쪽에 필터 버튼 --%>
			<div class="card-header d-flex justify-content-between align-items-center">
				<span class="fw-semibold">${title} 기록 목록</span>
				<div class="btn-group btn-group-sm" role="group">
					<a href="<c:url value='/RecordController/${exercise}'><c:param name='filter' value='all' /></c:url>"
					   class="btn ${filter eq 'all' ? 'btn-dark' : 'btn-outline-dark'}">전체</a>
					<a href="<c:url value='/RecordController/${exercise}'><c:param name='filter' value='test' /></c:url>"
					   class="btn ${filter eq 'test' ? 'btn-primary' : 'btn-outline-primary'}">측정</a>
					<a href="<c:url value='/RecordController/${exercise}'><c:param name='filter' value='practice' /></c:url>"
					   class="btn ${filter eq 'practice' ? 'btn-secondary' : 'btn-outline-secondary'}">연습</a>
				</div>
			</div>

			<div class="card-body p-0">
				<c:choose>
					<c:when test="${not empty listError}">
						<div class="alert alert-danger m-3">${listError}</div>
					</c:when>
					<c:when test="${empty records}">
						<%-- 변경 2: 필터에 맞는 빈 목록 문구 --%>
						<p class="text-center text-muted my-4">
							${filter eq 'all' ? '아직 기록이 없어요.' : '조건에 맞는 기록이 없어요.'}
						</p>
					</c:when>
					<c:otherwise>
						<table class="table table-hover align-middle mb-0">
							<thead class="table-light">
								<tr>
									<th>날짜</th>
									<th>횟수</th>
									<th>세트</th>
									<th>구분</th>
									<th class="text-end">관리</th>
								</tr>
							</thead>
							<tbody>
								<c:forEach var="r" items="${records}">
									<tr>
										<td>${r[dateField]}</td>
										<td>${r.reps}회</td>
										<td>${r.sets}세트</td>
										<td>
											<span class="badge ${r.practice ? 'text-bg-secondary' : 'text-bg-primary'}">
												${r.practice ? '연습' : '측정'}
											</span>
										</td>
										<td class="text-end">
											<form action="<c:url value='/RecordController/${exercise}' />" method="post"
												  class="d-inline" onsubmit="return confirm('이 기록을 삭제할까요?');">
												<input type="hidden" name="action" value="delete">
												<input type="hidden" name="key" value="${r[keyField]}">
												<%-- 변경 3: 삭제 후에도 같은 필터 유지 --%>
												<input type="hidden" name="filter" value="${filter}">
												<button type="submit" class="btn btn-sm btn-outline-danger">삭제</button>
											</form>
										</td>
									</tr>
								</c:forEach>
							</tbody>
						</table>
					</c:otherwise>
				</c:choose>
			</div>
		</div>
	</div>
</div>
<%@ include file="/WEB-INF/common/footer.jsp" %>