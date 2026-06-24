<%@ page language="java" pageEncoding="UTF-8"
	contentType="text/html;charset=UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!doctype html>
<html lang="es-MX" ng-app="myApp">

<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<link rel="icon" type="image/vnd.microsoft.icon"
	href="images/favicon.ico" />

<link rel="stylesheet" href="<c:url value='/css/bootstrap.min.css' />">
<link rel="stylesheet" type="text/css"
	href="<c:url value='/css/theonlyone.css' />">
<link href="<c:url value='/css/modal.css' />" rel="stylesheet"
	type="text/css">
<link rel="stylesheet"
	href="<c:url value='/css/angular-block-ui/angular-block-ui.min.css' />" />

<script src="<c:url value='/js/angular.min.js' />"></script>
<script src="<c:url value='/js/angular-animate.min.js' />"></script>
<script src="<c:url value='/js/ui-bootstrap-tpls-1.2.4.min.js' />"></script>
<script
	src="<c:url value='/js/angular-block-ui/angular-block-ui.min.js' />"></script>
<script src="<c:url value='/js/dirPagination.js' />"></script>
<script src="<c:url value='/js/angular-sanitize.min.js' />"></script>
<script src="<c:url value='/js/jquery-1.7.1.min.js' />"></script>
<script src="<c:url value='/js/jquery.pageslide.min.js' />"></script>
<!-- angular locale -->
<script src="<c:url value='/js/i18n/angular-locale_es-mx.js' />"></script>
<script src="<c:url value='/resources/apps/app.js'/>"></script>
<script src="<c:url value='/resources/pad/controller/reproceso.js'/>"></script>
<script src="<c:url value='/resources/apps/service/acciones_botones.js' />"></script>

<title>Reproceso por Fecha</title>
</head>
<body>

	<%@ include file="/WEB-INF/jsp/layouts/headerPAD.jsp"%>
	<script>
		$(".first").pageslide();
	</script>


	<div id="div-body" ng-app="myApp"
		ng-controller="ReprocesoCtrl as Ctrl"
		style="width: 99%; text-center: center; padding-left: 1%; padding-top: 7px;">


		<div class="row" style="padding-left: 25px; padding-right: 25px;">
			<div class="col-md-12" align="center"
				style="vertical-align: middle; text-align: center;">
				<table class="table table-striped table-bordered">
					<tr style="background-color: #e5e5e5;">
						<th colspan="11" class="text-center">Fecha Operaci&oacute;n</th>
					</tr>

					<td>
						<div class="col-md-3">
							<p class="input-group "
								style="min-width: 140px; max-width: 150px">
								<input type="text" name="fecha" class="form-control input-sm"
									uib-datepicker-popup="yyyy-MM-dd" ng-model="fecha"
									is-open="popup1.opened" ng-required="true"
									show-button-bar="false" ng-change="getListaObtenerBitacora()" />
								<span class="input-group-btn btn-xm">
									<button type="button" class="btn btn-primary btn-sm"
										ng-click="open1()">
										<i class="glyphicon glyphicon-calendar"></i>
									</button>

								</span>
							</p>
						</div>
					</td>
					<td class="text-center col-md-2">
									<div class="col-md-6">
										<button type="button" class="btn btn-primary btn-sm"
											ng-click="reprocesar()">
											Reprocesar
										</button>
									</div>
								</td>
				</table>
			</div>
			<div class="col-sm-12">
				<div style="text-align: left;">
					<uib-alert ng-repeat="alert in alerts" type="{{alert.type}}"
						close="closeAlert($index)" dismiss-on-timeout="{{alert.time}}">
					<p ng-bind-html="alert.msg"></p>
					</uib-alert>
				</div>
			</div>
			<div class="col-sm-12" ng-if="mostrartabla">
				<table class="table table-hover table-bordered table-striped">
	
					<thead style="font-size: 13px;">
						<tr style="background-color: #e5e5e5;">
							<th class="text-center"
								style="min-width: 90px; max-width: 90px; border-bottom-width: 0px;">Respuesta</th>
						</tr>
					</thead>
	
					<tbody style="font-size: 10.5px; padding: 6px;">
						<tr ng-repeat="o in listaReproceso">
	
							<td alingn="left">{{o}}</td>
						</tr>
					</tbody>
				</table>
			</div>
		</div>
	</div>
</body>
<br>
<br>
<br>
<br>
<br>
<br>
<br>
<br>
<br>
<%@ include file="/footerPAD.jsp"%>
</html>