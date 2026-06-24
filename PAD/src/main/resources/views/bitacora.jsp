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
<script src="<c:url value='/resources/pad/controller/bitacora.js'/>"></script>


<title>Bit&aacute;cora</title>
</head>
<body>

	<%@ include file="/WEB-INF/jsp/layouts/headerPAD.jsp"%>
	<script>
		$(".first").pageslide();
	</script>


	<div id="div-body" ng-app="myApp"
		ng-controller="BitacoraPADCtrl as Ctrl"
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
						<div class="col-md-1">
							<button type="button" class="btn btn-primary btn-sm"
								ng-click="getListaObtenerBitacora()">Consultar</button>
						</div>
					</td>
				</table>
			</div>
		</div>

		<div class="row" style="padding-left: 25px; padding-right: 25px;">
			<div class="col-md-12" align="center"
				style="vertical-align: middle; text-align: center;">
				<small><small><small>
							<table class="table table-hover table-bordered table-striped">
								<thead style="font-size: 13px;">
									<tr style="background-color: #e5e5e5;">

										<th class="text-center">Nombre Archivo</th>
										<th class="text-center">Estatus</th>
										<th class="text-center">Usuario</th>
										<th class="text-center">Fecha Carga</th>
										<th class="text-center">Tama&ntilde;o</th>
										<th class="text-center">Fecha Modificaci&oacute;n Archivo</th>
									</tr>
								</thead>

								<thead>
									<tr>

										<th align="center" style="max-width: 90px"><small>
												<input type="text" class="form-control input-sm"
												ng-model="o.nombreArchivo" />
										</small></th>
										<th align="center" style="max-width: 90px"><small>
												<input type="text" class="form-control input-sm"
												ng-model="o.descripcion" />
										</small></th>
										<th align="center" style="max-width: 90px"><small>
												<input type="text" class="form-control input-sm"
												ng-model="o.userName" />
										</small></th>
										<th align="center" style="max-width: 90px"><small>
												<input type="text" class="form-control input-sm"
												ng-model="o.fecha" />
										</small></th>
										<th align="center" style="max-width: 90px"><small>
												<input type="text" class="form-control input-sm"
												ng-model="o.tamanio" />
										</small></th>

										<th align="center" style="max-width: 90px"><small>
												<input type="text" class="form-control input-sm"
												ng-model="o.fechaModificacion" />
										</small></th>
									</tr>
								</thead>


								<tbody style="font-size: 10.5px; padding: 6px;">

									<tr
										ng-repeat="o in listaBitacora  
																		|filter:   { nombreArchivo: o.nombreArchivo }
																		|filter:   { descripcion: o.descripcion }
																		|filter:   { userName: o.userName }
																		|filter:   { fecha: o.fecha }
																		|filter:   { tamanio: o.tamanio}">


										<td alingn="center">{{o.nombreArchivo}}</td>
										<td alingn="center">{{o.descripcion}}</td>
										<td alingn="center">{{o.userName}}</td>
										<td alingn="center">{{o.fecha | date:'yyyy-MM-dd'}}</td>
										<td alingn="center">{{o.tamanio }}</td>
										<td alingn="center">{{o.fechaModificacionArchivo |
											date:'yyyy-MM-dd HH:mm:ss'}}</td>
									</tr>
								</tbody>


								</small>
								</small>
								</small>
							</table>
			</div>


			<div class="col-sm-12">

				<div class="row" style="width: 100%; border: 1px solid #c0c0c0;">
					<small><small><small>
								<div class="scroller" style="overflow-x: scroll;">
									<table
										class="table table-striped table-bordered display tablescroll"
										id="example" style="width: 100%;">
										<thead>
											<tr style="background-color: #e5e5e5;"
												ng-repeat="(key, value) in lista " ng-if="$index == 0">
												<th class="theadth th"><span>No</span></th>
												<th class="theadth th" ng-repeat="(key, value) in value">
													<span>{{key}}</span>
												</th>
											</tr>
										</thead>
										<tbody>
											<tr ng-repeat="(key, value) in lista ">
												<td>{{((itemsPerPage *
													currentPage)+($index+1))-itemsPerPage}}</td>
												<td ng-repeat="(key, value) in value"><span>{{value}}</span>
												</td>
											</tr>
										</tbody>
									</table>
								</div>
						</small></small></small>


					<div cclass="row" style="padding-left: 25px; padding-right: 25px;">
						<div class="col-sm-12">
							<div class="col-sm-4">
								<ul uib-pagination class="pagination-sm" boundary-links="true"
									max-size="10" previous-text="&lsaquo;" next-text="&rsaquo;"
									first-text="&laquo;" last-text="&raquo;"
									total-items="totalItems" ng-model="currentPage"
									items-per-page="itemsPerPage" ng-change="ejecutarQuery()"></ul>
							</div>

							<div class="col-md-2"
								style="margin-top: 20px; font-weight: 1000;">
								<div>{{(itemsPerPage * currentPage)}} de {{totalItems}}
									registros</div>
							</div>
							<div class="col-md-2" style="margin-top: 20px;">
								<label class="pagination-sm">Cantidad elementos
									mostrados: </label>
							</div>
							<div class="col-md-1" style="margin-top: 18px;">
								<select ng-model="itemsPerPage"
									ng-options="option for option in itemsQty track by option"
									ng-change="ejecutarQuery()" class="form-control input-sm"
									style="max-width: 100px;">
								</select>
							</div>
						</div>
					</div>

				</div>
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