
<%@ page language="java" pageEncoding="UTF-8"%>
<%@ page contentType="text/html;charset=UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!doctype html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<link rel="icon" type="image/vnd.microsoft.icon"
	href="images/favicon.ico" />

<title>Distribu&oacute;n diaria PA</title>
</head>
<body>

	<%@ include file="/header.jsp"%>
	<script
		src="<c:url value='/resources/apps/calculadora/distribucion_diaria.js' />"></script>
	<link rel="stylesheet" type="text/css"
		href="<c:url value='/resources/css/dobleScroll.css' />">
		
	<style>
	.theadth {
		position: -webkit-sticky; /* for Safari */
		position: sticky;
		top: 0;
		width: 50px;
		background: #e5e5e5;
		z-index: 1;
	}
	
	.td, .th {
		padding: 0.5em;
	}
	
	.tbodyth {
		position: -webkit-sticky; /* for Safari */
		position: sticky;
		left: 0;
		background: #e5e5e5;
		font-weight: bold; font-size 8px;
		border-right: 1px solid #CCC;
		box-shadow: 1px 0 0 0 #ccc;
		width: 350px;
	}
	</style>


	<div id="div-body" ng-app="mainApp"
		ng-controller="DistribucionDiariaCtrl"
		style="width: 100%; text-center: center; padding-left: 1%; padding-top: 7px;">
		<br>
		<div style="width: 100%; text-center: center; padding-left: 2%">
			<div class="collapse" id="dashBoard"
				style="width: 100%; text-center: center; padding-left: 2%; border: hidden">
				
					<div class="col-md-18" align="center" style="width: 100%;">
						<div class="row">
							<div class="col-md-1" align="center"
								style="vertical-align: middle; text-align: center;"></div>
							<div class="col-md-2"></div>
							<div class="col-md-2"></div>
							<div class="col-md-2"></div>
						</div>
						<div class="row">
							<div class="col-sm-12" align="center">
								<table class="table table-striped table-bordered">
									<tr style="background-color: #e5e5e5;">
										<th class="text-center">Usuario</th>
										<th class="text-center">Fecha Carga</th>
										<th class="text-center">Fecha Operaci&oacute;n</th>
										<th class="text-center">Tipo regla base</th>
										<th class="text-center">Estatus</th>
										<th class="text-center">Acciones</th>
									</tr>

									<tr ng-show="listDashboard.length > 0"
										ng-repeat="x in listDashboard">
										<div>
											<td class="mx-auto text-center">
												<p>{{ x.usuario}}</p>
											</td>
											<td class="mx-auto text-center">
												<p>{{ x.fechaCarga | date:"dd/MM/yyyy HH:mm"}}</p>
											</td>
											<td class="mx-auto text-center">
												<p>{{ x.fechaOperacion | date:"yyyy"}}</p>
											</td>
											<td class="mx-auto text-center">
												<p>{{ x.detalle}}</p>
											</td>
											<td ng-show="x.idEstatus ==1" align="center"><span
												class="glyphicon glyphicon-time"></span> &nbsp;Pendiente</td>
											<td ng-show="x.idEstatus ==2" align="center"><span
												class="glyphicon glyphicon-ok"></span> &nbsp;Éxito</td>
											<td ng-show="x.idEstatus ==3" align="center"><span
												class="glyphicon glyphicon-remove-circle"></span>&nbsp;Error
											</td>
											<td ng-show="x.idEstatus ==4" align="center"><span
												class="glyphicon glyphicon-exclamation-sign"></span>&nbsp;Improcedente
											</td>
											<td ng-show="x.idEstatus ==5" align="center"><span
												class="glyphicon glyphicon-repeat"></span>&nbsp;Sin cargar</td>
											<!-- <td class="mx-auto text-center">
									<button type="button" class="btn btn-primary btn-sm"
									ng-disabled="autorizado" ng-click="autorizar(x)">Autorizar</button>
								</td> -->

											<td>
												<div style="text-align: center;">
													<button type="button" class="btn btn-primary btn-sm"
														data-toggle="modal" data-target="#confirmaAutorizacion"
														ng-disabled="autorizado">&nbsp;&nbsp;Autorizar</button>
													<div class="modal fade" id="confirmaAutorizacion">
														<div class="modal-dialog">
															<div class="modal-content">
																<div class="modal-body">¿Está seguro de que desea
																	autorizar?</div>
																<div class="modal-footer">
																	<button type="button" class="btn btn-secondary"
																		data-dismiss="modal">Cancelar</button>
																	<button type="button" class="btn btn-primary"
																		data-dismiss="modal" ng-click="autorizar(x)">Seguir</button>
																</div>
															</div>
														</div>
													</div>
													<button type="button"
														ng-show="x.idEstatus ==2 ||  x.idEstatus ==1"
														class="btn btn-primary btn-sm" ng-click="exportToExcel()">
														&nbsp;&nbsp;Descargar documento</button>

												</div>
											</td>
										</div>
									</tr>
								</table>
							</div>
						</div>

						<div class="row">
							<div class="col-sm-12">
								<div class="col-sm-3" style="text-align: center;">
									
								
									<b>Fecha Operación</b><br>
											<div class="col-sm-8" align="center">
										<p class="input-group">
											<input type="text" class="form-control input-sm"
												uib-datepicker-popup="{{format}}" name="fechaOperacion"
												ng-model="fechaOperacion" is-open="popupFin.opened"
												datepicker-options="dateOptions" ng-required="true"
												close-text="Close" date-disabled="disabled(date, mode)"
												show-button-bar="false"
												ng-change="obtenerListadoDashboard()" /> <span
												class="input-group-btn">
												<button type="button" class="btn btn-default btn-sm"
													ng-click="openDatePickerFin()">
													<i class="glyphicon glyphicon-calendar"></i>
												</button>

											</span>
										</p>
									</div>
									
									<div class="col-sm-4" style="text-align: center;">
										<button type="button" class="btn btn-primary btn-sm"
											ng-click="obtenerListadoDashboard()">Buscar</button>

									</div>
								</div>


								<div class="col-sm-3">
									<p align="center">
										<b>Seleccione la distribución</b> <select
											name="tipoDistribucion" ng-model="selectTipoDistribucion"
											class="form-control" ng-change="obtenerDistribucion()"
											ng-options="x.descripcion for x in lstTipoDistribucion">
										</select>
									</p>
								</div>

								<div class="col-sm-4">
									<p align="center">
										<!-- OCULTAR ETIQUETA DE BOTONES <b>Seleccione tipo regla base</b> -->
									<div class="col-sm-12" align="center">
										<!--  OCULTAR BOTONES 
										<button type="button" class="btn btn-primary btn-sm"
											ng-disabled="distribucionPresupuesto || autorizado"
											ng-click="distribucionDiaria('Presupuesto')">Presupuesto</button>
										&nbsp;
										<button type="button" class="btn btn-primary btn-sm"
											ng-disabled="distribucionHistorico || autorizado"
											ng-click="distribucionDiaria('Histórica')">Histórica</button>
										&nbsp;
										<button type="button" class="btn btn-primary btn-sm"
											ng-disabled="distribucionPorcentaje || autorizado"
											ng-click="distribucionDiaria('Porcentaje')">Porcentaje</button>
									-->

									</div>
								</div>

							</div>
						</div>
					</div>
				
				<br>

				<div class="col-sm-12">
					<div style="text-align: left;">
						<uib-alert ng-repeat="alert in alerts" type="{{alert.type}}"
							close="closeAlert($index)" dismiss-on-timeout="{{alert.time}}">
						<p ng-bind-html="alert.msg"></p>
						</uib-alert>
					</div>
				</div>

				<br>

				<script type="text/ng-template" id="alert.html">
				<div class="alert" style="background-color:#fa39c3;color:white" role="alert">
					<div ng-transclude></div>
				</div>
  		</script>

			</div>




		</div>
		<div class="container2">

			<div class="row" ng-show=false>
				<div class="col-sm-12">
					<small>

						<div class="scroller" style="overflow-x: scroll;" id="DDPA">
							<table
								class="table table-striped table-bordered display tablescroll total_renglon total_columna table-hover w-auto"
								width:"100%" style="overflow-x: scroll; pagingType: full;">
								<thead>
									<tr style="background-color: #e5e5e5;">
										<th class="theadth th">Concepto</th>
										<th class="theadth th"
											ng-repeat="day in listDiasHabiles track by $index">{{day}}</th>

										<th class="theadth th" class="text-center">Total</th>

									</tr>
								</thead>
								<tbody>

									<tr ng-repeat="distribucion in listDistribucion ">
										<td class="tbodyth td" style="text-transform: capitalize; white-space: nowrap"
											ng-if="distribucion.isPadre && distribucion.nivel == 0" >
											<p style="display: inline-block; vertical-align: middle">{{distribucion.concepto}}</p>
										</td>
										<td ng-if="!distribucion.isPadre && distribucion.nivel == 0"
											class="tbodyth td" style="font-weight: normal; text-transform: capitalize; white-space: nowrap">
											<p style="display: inline-block; vertical-align: middle">{{distribucion.concepto}}</p>
										</td>
										<td class="tbodyth td"  style="text-transform: capitalize; white-space: nowrap"
											ng-if="distribucion.isPadre && distribucion.nivel == 1">
											<p
												style="display: inline-block; margin-left: 20px; vertical-align: middle;">{{distribucion.concepto}}</p>
										</td>
										<td ng-if="!distribucion.isPadre && distribucion.nivel == 1"
											class="tbodyth td" style="font-weight: normal; text-transform: capitalize; white-space: nowrap">
											<p
												style="display: inline-block; margin-left: 20px; vertical-align: middle;">{{distribucion.concepto}}</p>
										</td>
										<td class="tbodyth td"   style="text-transform: capitalize; white-space: nowrap"
											ng-if="distribucion.isPadre && distribucion.nivel == 2">
											<p
												style="display: inline-block; margin-left: 45px; vertical-align: middle;">{{distribucion.concepto}}</p>
										</td>
										<td ng-if="!distribucion.isPadre && distribucion.nivel == 2"
											class="tbodyth td" style="font-weight: normal; text-transform: capitalize; white-space: nowrap">
											<p
												style="display: inline-block; margin-left: 45px; vertical-align: middle;">{{distribucion.concepto}}</p>
										</td>
										<td class="tbodyth td"   style="text-transform: capitalize; white-space: nowrap"
											ng-if="distribucion.isPadre && distribucion.nivel == 3">
											<p
												style="display: inline-block; margin-left: 70px; vertical-align: middle;">{{distribucion.concepto}}</p>
										</td>
										<td ng-if="!distribucion.isPadre && distribucion.nivel ==3"
											class="tbodyth td" style="font-weight: normal; text-transform: capitalize; white-space: nowrap">
											<p
												style="display: inline-block; margin-left: 70px; vertical-align: middle">{{distribucion.concepto}}</p>
										</td>
										<td class="tbodyth td"   style="text-transform: capitalize; white-space: nowrap"
											ng-if="distribucion.isPadre && distribucion.nivel == 4">
											<p
												style="display: inline-block; margin-left: 90px; vertical-align: middle;">{{distribucion.concepto}}</p>
										</td>
										<td ng-if="!distribucion.isPadre && distribucion.nivel == 4"
											class="tbodyth td" style="font-weight: normal; text-transform: capitalize; white-space: nowrap">
											<p
												style="display: inline-block; margin-left: 90px; vertical-align: middle;">{{distribucion.concepto}}</p>
										</td>

										<td ng-repeat="valor in distribucion.valores track by $index">

											{{ setTotalXconcepto(valor) }}

											<div>{{valor }}</div>

										</td>



									</tr>

								</tbody>
							</table>
						</div>
					</small></small></small>

				</div>
			</div>



			<div class="row">
				<div class="col-md-12" align="center">


					<div class="wrapper1" style="width: 100%;">
						<div class="div1" style="width: 100%;"></div>
					</div>
					<div class="wrapper2" style="width: 100%;">
						<div class="div2" style="width: 100%;">

							<div ng-show="listDiasHabiles.length > 0" class="result">

								<table
									class="table table-striped table-bordered total_renglon total_columna"
									id="example" style="width: 90%;">
									<thead>
										<tr style="background-color: #e5e5e5;">
											<th class="theadth th">Concepto</th>
											<th class="theadth th"
												style="text-align: center; text-transform: capitalize; white-space: nowrap"
												ng-repeat="day in listDiasHabiles track by $index"
												id={{day}} scope="colgroup" class="text-center">{{day}}</th>

											<th class="theadth th" scope="colgroup" class="text-center">Total</th>

										</tr>
									</thead>
									<tbody>

										<tr ng-repeat="distribucion in listDistribucion ">
											<td class="tbodyth td"
												ng-if="distribucion.isPadre && distribucion.nivel == 0">
												<p>{{distribucion.concepto}}</p>
											</td>
											<td ng-if="!distribucion.isPadre && distribucion.nivel == 0"
												class="tbodyth td" style="font-weight: normal;">
												<p>{{distribucion.concepto}}</p>
											</td>
											<td class="tbodyth td"
												ng-if="distribucion.isPadre && distribucion.nivel == 1">
												<p
													style="display: inline-block; margin-left: 20px; vertical-align: middle">{{distribucion.concepto}}</p>
											</td>
											<td ng-if="!distribucion.isPadre && distribucion.nivel == 1"
												class="tbodyth td" style="font-weight: normal;">
												<p
													style="display: inline-block; margin-left: 20px; vertical-align: middle">{{distribucion.concepto}}</p>
											</td>
											<td class="tbodyth td"
												ng-if="distribucion.isPadre && distribucion.nivel == 2">
												<p
													style="display: inline-block; margin-left: 45px; vertical-align: middle">{{distribucion.concepto}}</p>
											</td>
											<td ng-if="!distribucion.isPadre && distribucion.nivel == 2"
												class="tbodyth td" style="font-weight: normal;">
												<p
													style="display: inline-block; margin-left: 45px; vertical-align: middle">{{distribucion.concepto}}</p>
											</td>
											<td class="tbodyth td"
												ng-if="distribucion.isPadre && distribucion.nivel == 3">
												<p
													style="display: inline-block; margin-left: 70px; vertical-align: middle">{{distribucion.concepto}}</p>
											</td>
											<td ng-if="!distribucion.isPadre && distribucion.nivel ==3"
												class="tbodyth td" style="font-weight: normal;">
												<p
													style="display: inline-block; margin-left: 70px; vertical-align: middle">{{distribucion.concepto}}</p>
											</td>
											<td class="tbodyth td"
												ng-if="distribucion.isPadre && distribucion.nivel == 4">
												<p
													style="display: inline-block; margin-left: 90px; vertical-align: middle">{{distribucion.concepto}}</p>
											</td>
											<td ng-if="!distribucion.isPadre && distribucion.nivel == 4"
												class="tbodyth td" style="font-weight: normal;">
												<p
													style="display: inline-block; margin-left: 90px; vertical-align: middle">{{distribucion.concepto}}</p>
											</td>
											<td ng-repeat="valor in distribucion.valores track by $index">

												{{ setTotalXconcepto(valor) }}

												<div style="text-align: right"
													ng-if="tipoDistribucion == 'Diaria' && !autorizado ">

													<label ng-if="distribucion.isPadre">{{valor
														|currency}}</label> <input ng-if="!distribucion.isPadre"
														ng-show="valor != null" type="text" ng-model="valor"
														style="width: 70px;"
														ng-blur="actualizarValorDD(distribucion.idProcesoConcepto, valor, listDiasHabiles[$index])">
												</div>

												<div style="text-align: right"
													ng-if="tipoDistribucion !== 'Diaria' ||(tipoDistribucion == 'Diaria' && autorizado )">
													{{valor | currency}}</div>

											</td>



										</tr>

									</tbody>
								</table>
							</div>


						</div>
					</div>

				</div>
			</div>
			</div>
			</div>
			<br></br> <br></br>
</body>

<footer>
	<%@ include file="/footer.jsp"%>
</footer>

<script type="text/ng-template" id="modalMensajeError">
	<div align="center" style="text-align: center;  border-style: solid; overflow-y:scroll; padding: 10px; text-align: center; ">
		<br>
			<span class="lead"> Advertencia</span>
		<br>
		<div align="center" style="width: 90%; height: 40%; text-align: center; display: inline-block;  ">
				<!-- Default panel contents -->
				
			<div ng-show="mensaje.split('|')[0] != 'Conceptos'" class="row text-center"">
				{{mensaje.split('|')[1]}}
			</div>


			<div ng-show="mensaje.split('|')[0] == 'Conceptos'" class="row text-center"">
				{{'El concepto :'+ mensaje.split('|')[1] + 'del archivo no concuerda su correspondiente en la base :' +  mensaje.split('|')[2]}}
			</div>
        	<div class="modal-footer text-center">
            	<button class="btn btn-primary btn-sm" type="button" 
						ng-click="cerrar()">Cerrar</button> 
        	</div>
       	</div>
  	</div>
</script>
</html>