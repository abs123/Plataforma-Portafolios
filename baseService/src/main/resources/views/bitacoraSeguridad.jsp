<%@ page language="java" pageEncoding="UTF-8"%>
<%@ page contentType="text/html;charset=UTF-8"%>
<%@ page isELIgnored="false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<link rel="icon" type="image/vnd.microsoft.icon"
	href="images/favicon.ico" />

<!doctype html>
<html>

<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">

<link rel="stylesheet" type="text/css"
	href="<c:url value='/css/bootstrap.min.css' />">
<link rel="stylesheet" type="text/css"
	href="<c:url value='/css/theonlyone.css' />">
<link rel="stylesheet" type="text/css"
	href="<c:url value='/css/modal.css' />">
<link rel="stylesheet" type="text/css"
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

<!-- Moment JS -->
<script type="text/javascript" src="js/moment.js"></script>

<!-- angular locale -->
<script src="<c:url value='/js/i18n/angular-locale_es-mx.js' />"></script>

<script src="<c:url value='/resources/apps/app.js'/>"></script>
<script src="./resources/bitacora/controller/bitacora_seguridad.js"></script>

</head>

<style>
.maindiv {
	padding: 20px;
}

.sort-icon {
	margin-left: 5px;
	cursor: pointer;
}
</style>

<title>Bitacora de actividades Seguridad</title>

<body ng-app="myApp">
	<%@ include file="/WEB-INF/jsp/layouts/headerPAD.jsp"%>
	<script>
		$(".first").pageslide();
	</script>


	<div id="div-body"
	ng-controller="BitacoraActividadesCtrl as Ctrl"
			style="width: 97%; text-center: center; padding-left: 0%; padding-right: 2%; padding-top: 7px;">
		<br>

		<div class="row">
			<div class="col-md-4">
				<ul uib-pagination class="pagination-sm" boundary-links="true"
					previous-text="&lsaquo;" next-text="&rsaquo;" first-text="&laquo;"
					last-text="&raquo;" total-items="totalItems" ng-model="currentPage"
					items-per-page="params.itemsperpage" max-size="maxSize"
					ng-change="pageChanged()"></ul>
			</div>
			<div class="col-md-8" ng-init="initDates('${fechaSistema}')">
				<div class="row">
					<div class="col-md-1">
						<p style="margin-top: 18px;">Fecha Inicio:</p>
					</div>
					<div class="col-md-2" style="margin-top: 18px;">
						<p class="input-group">
							<input type="text" class="form-control"
								placeholder="Fecha Inicial" uib-datepicker-popup="yyyy-MM-dd"
								ng-model="params.dfechaIni" ng-change="filterList()"
								is-open="popdate.fechaIni" show-button-bar="false"
								datepicker-options="dateOptions" /> <span
								class="input-group-btn">
								<button type="button" class="btn btn-default btn-sm"
									ng-click="openDatePicker('fechaIni')">
									<i class="glyphicon glyphicon-calendar"></i>
								</button>
							</span>
						</p>
					</div>
					<div class="col-md-1">
						<p style="margin-top: 18px;">Fecha Fin:</p>
					</div>
					<div class="col-md-2" style="margin-top: 18px;">
						<p class="input-group">
							<input type="text" class="form-control" placeholder="Fecha Final"
								uib-datepicker-popup="yyyy-MM-dd" ng-model="params.dfechaFin"
								ng-change="filterList()" is-open="popdate.fechaFin"
								show-button-bar="false" datepicker-options="dateOptions" /> <span
								class="input-group-btn">
								<button type="button" class="btn btn-default btn-sm"
									ng-click="openDatePicker('fechaFin')">
									<i class="glyphicon glyphicon-calendar"></i>
								</button>
							</span>
						</p>
					</div>
					<div class="col-md-2">
						<button type="button" style="margin-top: 18px;"
							class="btn btn-sm btn-primary" ng-click="refreshFilters()">
							<span class="glyphicon glyphicon-refresh"></span>&nbsp;Actualizar&nbsp;con&nbsp;Filtros
						</button>
					</div>
					<div class="col-md-2">
						<button type="button" style="margin-top: 18px;"
							class="btn btn-sm btn-primary" ng-click="clearFilters()">
							<span class="glyphicon glyphicon-remove"></span>&nbsp;Borrar&nbsp;Filtros
						</button>
					</div>
					<div class="col-md-2">
						<div class="form-group">
							<small><small><label>Cantidad&nbsp;elementos&nbsp;mostrados</label></small></small>
							<select ng-model="params.itemsperpage"
								ng-options="option for option in itemsQty track by option"
								ng-change="itemsPerPageChanged()" class="form-control input-sm"
								style="max-width: 100px;">
							</select>
						</div>
					</div>
				</div>
			</div>
		</div>

		<div>
			<small><small><small>

						<table class="table table-striped table-bordered ">

							<tr style="background-color: #e5e5e5;">
								<th class="text-center" style="min-width: 50px;">
									<p>
										No&nbsp;&nbsp;<span class="glyphicon"
											ng-show="sortKey=='cveportafolio'"
											ng-class="{'glyphicon-chevron-up':!reverse,'glyphicon-chevron-down':reverse}"></span>
									</p>
								</th>
								
								<th class="text-center" style="min-width: 150px;">
									<p class="sort-icon" ng-click="sort('username')">
										Usuario&nbsp;&nbsp;<span class="glyphicon"
											ng-show="sortKey=='username'"
											ng-class="{'glyphicon-chevron-up':!reverse,'glyphicon-chevron-down':reverse}"></span>
									</p>
									<form>
										<div class="form-group has-feedback">
											<select class="form-control input-sm"
												ng-model="params.aggusername"
												ng-options="item for item in agg.aggusername"
												ng-change="filterList()"></select>
										</div>
									</form>
								</th>
								
								<th class="text-center" style="min-width: 150px;">
									<p class="sort-icon" ng-click="sort('status')">
										Estatus&nbsp;&nbsp;<span class="glyphicon"
											ng-show="sortKey=='status'"
											ng-class="{'glyphicon-chevron-up':!reverse,'glyphicon-chevron-down':reverse}"></span>
									</p>
									<form>
										<div class="form-group has-feedback">
											<select class="form-control input-sm"
												ng-model="params.aggstatus"
												ng-options="item for item in agg.aggstatus"
												ng-change="filterList()"></select>
										</div>
									</form>
								</th>
								
								<th class="text-center" style="min-width: 150px;">
									<p class="sort-icon" ng-click="sort('nombres')">
										Nombre&nbsp;&nbsp;<span class="glyphicon"
											ng-show="sortKey=='nombres'"
											ng-class="{'glyphicon-chevron-up':!reverse,'glyphicon-chevron-down':reverse}"></span>
									</p>
									<form>
										<div class="form-group has-feedback">
											<select class="form-control input-sm"
												ng-model="params.aggnombres"
												ng-options="item for item in agg.aggnombres"
												ng-change="filterList()"></select>
										</div>
									</form>
								</th>
								
																
								<th class="text-center" style="min-width: 100px;">
									<p>
										Fecha&nbsp;ultimo&nbsp;acceso&nbsp;&nbsp;
									</p>
								</th>
								
								<th class="text-center" style="min-width: 150px;">
									<p class="sort-icon" ng-click="sort('correo')">
										Correo&nbsp;&nbsp;<span class="glyphicon"
											ng-show="sortKey=='correo'"
											ng-class="{'glyphicon-chevron-up':!reverse,'glyphicon-chevron-down':reverse}"></span>
									</p>
									<form>
										<div class="form-group has-feedback">
											<select class="form-control input-sm"
												ng-model="params.aggcorreo"
												ng-options="item for item in agg.aggcorreo"
												ng-change="filterList()"></select>
										</div>
									</form>
								</th>
								
								<th class="text-center" style="min-width: 150px;">
									<p class="sort-icon" ng-click="sort('direccion_ip')">
										Dirección IP&nbsp;&nbsp;<span class="glyphicon"
											ng-show="sortKey=='direccion_ip'"
											ng-class="{'glyphicon-chevron-up':!reverse,'glyphicon-chevron-down':reverse}"></span>
									</p>
									<form>
										<div class="form-group has-feedback">
											<select class="form-control input-sm"
												ng-model="params.aggdireccion_ip"
												ng-options="item for item in agg.aggdireccion_ip"
												ng-change="filterList()"></select>
										</div>
									</form>
								</th>
								
								<th class="text-center" style="min-width: 150px;">
									<p class="sort-icon" ng-click="sort('actividad')">
										Actividad&nbsp;&nbsp;<span class="glyphicon"
											ng-show="sortKey=='actividad'"
											ng-class="{'glyphicon-chevron-up':!reverse,'glyphicon-chevron-down':reverse}"></span>
									</p>
									<form>
										<div class="form-group has-feedback">
											<select class="form-control input-sm"
												ng-model="params.aggactividad"
												ng-options="item for item in agg.aggactividad"
												ng-change="filterList()"></select>
										</div>
									</form>
								</th>
								
								<th class="text-center" style="min-width: 150px;">
									<p class="sort-icon" ng-click="sort('tipo_evento')">
										Tipo&nbsp;Evento&nbsp;&nbsp;<span class="glyphicon"
											ng-show="sortKey=='tipo_evento'"
											ng-class="{'glyphicon-chevron-up':!reverse,'glyphicon-chevron-down':reverse}"></span>
									</p>
									<form>
										<div class="form-group has-feedback">
											<select class="form-control input-sm"
												ng-model="params.aggtipo_evento"
												ng-options="item for item in agg.aggtipo_evento"
												ng-change="filterList()"></select>
										</div>
									</form>
								</th>
								
								<th class="text-center" style="min-width: 100px;">
									<p>
										Fecha&nbsp;Transaccion&nbsp;&nbsp;
									</p>
								</th>

								<th class="text-center" style="min-width: 150px;">
									<p class="sort-icon" ng-click="sort('descripcionr')">
										Descripcion&nbsp;&nbsp;<span class="glyphicon"
											ng-show="sortKey=='descripcionr'"
											ng-class="{'glyphicon-chevron-up':!reverse,'glyphicon-chevron-down':reverse}"></span>
									</p>
									<form>
										<div class="form-group has-feedback">
											<select class="form-control input-sm"
												ng-model="params.aggdescripcionr"
												ng-options="item for item in agg.aggdescripcionr"
												ng-change="filterList()"></select>
										</div>
									</form>
								</th>
						
								<th class="text-center" style="min-width: 150px;">
									<p class="sort-icon" ng-click="sort('nombre')">
										Nombre&nbsp;&nbsp;<span class="glyphicon"
											ng-show="sortKey=='nombre'"
											ng-class="{'glyphicon-chevron-up':!reverse,'glyphicon-chevron-down':reverse}"></span>
									</p>
									<form>
										<div class="form-group has-feedback">
											<select class="form-control input-sm"
												ng-model="params.aggnombre"
												ng-options="item for item in agg.aggnombre"
												ng-change="filterList()"></select>
										</div>
									</form>
								</th>
								
								<th class="text-center" style="min-width: 150px;">
									<p class="sort-icon" ng-click="sort('intentosFallidos')">
										Intentos&nbsp;Fallidos&nbsp;&nbsp;<span class="glyphicon"
											ng-show="sortKey=='intentosFallidos'"
											ng-class="{'glyphicon-chevron-up':!reverse,'glyphicon-chevron-down':reverse}"></span>
									</p>
									<form>
										<div class="form-group has-feedback">
											<select class="form-control input-sm"
												ng-model="params.aggintentosFallidos"
												ng-options="item for item in agg.aggintentosFallidos"
												ng-change="filterList()"></select>
										</div>
									</form>
								</th>
								
								<th class="text-center" style="min-width: 150px;">
									<p class="sort-icon" ng-click="sort('modulo_acceso')">
										Modulo&nbsp;Acceso&nbsp;&nbsp;<span class="glyphicon"
											ng-show="sortKey=='modulo_acceso'"
											ng-class="{'glyphicon-chevron-up':!reverse,'glyphicon-chevron-down':reverse}"></span>
									</p>
									<form>
										<div class="form-group has-feedback">
											<select class="form-control input-sm"
												ng-model="params.aggmodulo_acceso"
												ng-options="item for item in agg.aggmodulo_acceso"
												ng-change="filterList()"></select>
										</div>
									</form>
								</th>
								
								<th class="text-center" style="min-width: 150px;">
									<p class="sort-icon" ng-click="sort('descripcione')">
										Descripcione&nbsp;&nbsp;<span class="glyphicon"
											ng-show="sortKey=='descripcione'"
											ng-class="{'glyphicon-chevron-up':!reverse,'glyphicon-chevron-down':reverse}"></span>
									</p>
									<form>
										<div class="form-group has-feedback">
											<select class="form-control input-sm"
												ng-model="params.aggdescripcione"
												ng-options="item for item in agg.aggdescripcione"
												ng-change="filterList()"></select>
										</div>
									</form>
								</th>
								<th class="text-center" style="min-width: 100px;">
									<p>
										Acciones&nbsp;&nbsp;
									</p>
								</th>
								
								
							</tr>

							<tr ng-repeat="elem in list">
								<td style="text-align: center"><span>{{((params.itemsperpage
										* currentPage)+($index+1))-params.itemsperpage}}</span></td>
								<td class="text-left" style="min-width: 150px;">{{
									elem.usuarioUsername }}</td>

								<td class="text-left" style="min-width: 150px;" ng-if="elem.statusActivos== 0" >
								Inactivo</td>
									
								<td class="text-left" style="min-width: 150px;" ng-if="elem.statusActivos== 1" >
								Activo</td>
								
								<td class="text-left" style="min-width: 150px;">{{
									elem.usuarioNombres }}</td>
								<td class="text-left" style="min-width: 150px;">{{
									elem.fechaUltimoAcceso|date:"medium" }}</td>
								<td class="text-left" style="min-width: 150px;">{{
									elem.usuarioCorreo }}</td>
								<td class="text-left" style="min-width: 150px;">{{
									elem.direccionIp }}</td>	
								<td class="text-left" style="min-width: 150px;">{{
									elem.actividad }}</td>
								<td class="text-left" style="min-width: 150px;">{{
									elem.tipoEvento }}</td>
								<td class="text-left" style="min-width: 150px;">{{
									elem.fechaTransaccion|date:"medium" }}</td>	
								<td class="text-left" style="min-width: 150px;">{{
									elem.descripcionRole }}</td>
								<td class="text-right" style="min-width: 150px;">{{
									elem.nombreEvento }}</td>	
								<td class="text-right" style="min-width: 150px;">{{
									elem.intentosFallidos}}</td>
								<td class="text-right" style="min-width: 150px;">{{
									elem.moduloAcceso }}</td>	
								<td class="text-right" style="min-width: 150px;">{{
									elem.descripcionEvento}}</td>
								<td >
								<button type="button" class="btn btn-primary" ng-if= "elem.detalleBitacoraAtividadVO!= null"
									ng-click="openModalVerDetalle(elem.idBitacora)">&nbsp;&nbsp;Ver
									Detalle</button>
								</td>
							</tr>
						</table>
				</small></small></small>
		</div>

		<div class="row">
			<div class="col-md-6">
				<ul uib-pagination class="pagination-sm" boundary-links="true"
					previous-text="&lsaquo;" next-text="&rsaquo;" first-text="&laquo;"
					last-text="&raquo;" total-items="totalItems" ng-model="currentPage"
					items-per-page="params.itemsperpage" max-size="maxSize"
					ng-change="pageChanged()"></ul>
			</div>
			<div class="col-md-6">
				<button type="button" class="btn btn-sm btn-default"
					style="margin-top: 18px;" ng-click="exportar()">
					<span class="glyphicon glyphicon-save"></span>&nbsp;&nbsp;Exportar
				</button>
			</div>
		</div>

		<br>
	</div>
	<!-- Modal ver log -->
	<script type="text/ng-template" id="modalVerDetalle.html">
			<div class="modal-dialog" >
				<div class="modal-content">
					<div class="modal-header float-right">
						<h3>Detalle</h3>
						<div class="text-right">
							<i data-dismiss="modal" aria-label="Close" class="fa fa-close"></i>
						</div>
					</div>
					<div class="modal-body" style = "font-size: 13px table-layout: fixed;" >

							<h4>Tipo Operacion: {{detalleBitacora.tipo_operacion}}</h4>
							<h4>Descripción: {{detalleBitacora.descripcionEvento}}</h4>

							<h4>Entidad: {{detalleBitacora.nombreEntidad}}</h4>
							<h4>Registro Afectado: {{detalleBitacora.idRegistroModificado}}</h4>
							<h4>Fecha de Operación: {{detalleBitacora.fechaRegistro|date:"medium" }}</h4>


							<table class="table table-striped table-bordered" style = "font-size: 13px table-layout: fixed;"  >
    							<thead class="thead-light" >
	   								<tr style="background-color: #e5e5e5">
	   									<th class="text-center" style = "max-width: 150px;">
			    							Antes
			    						</th>
			    						<th class="text-center" style = "max-width: 150px;">
			    							Despues
			    						</th>
									</tr>
			    				</thead>
			    				<tbody>
			    					<tr style="width: 130px;" >
			    						<td class="text-center" style = "max-width: 150px;">
			    							{{ detalleBitacora.estadoAnterior }}
			    						</td>
			    						<td class="text-center" style = "max-width: 150px;">
			    							{{ detalleBitacora.estadoPosterior }}
			    						</td>
									</tr>
			    				</tbody>
			    			</table>
					</div>
					<div class="modal-footer">

						<button type="button" class="btn btn-primary" ng-click="cancel()">Cerrar</button>
					</div>
				</div>
			</div>
	</script>
	<%@ include file="/footerPAD.jsp"%>
</body>
</html>
