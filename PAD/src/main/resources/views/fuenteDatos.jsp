<%@ page language="java" pageEncoding="UTF-8"%>
<%@ page contentType="text/html;charset=UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!doctype html>
<html lang="es-MX" ng-app="myApp">

<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<link rel="icon" type="image/vnd.microsoft.icon" href="images/favicon.ico" />	

<link rel="stylesheet" href="<c:url value='/css/bootstrap.min.css' />">
<link rel="stylesheet" type="text/css" href="<c:url value='/css/theonlyone.css' />">
<link href="<c:url value='/css/modal.css' />" rel="stylesheet" type="text/css">
<link rel="stylesheet"
	href="<c:url value='/css/angular-block-ui/angular-block-ui.min.css' />" />

<script src="<c:url value='/js/angular.min.js' />"></script>
<script src="<c:url value='/js/angular-animate.min.js' />"></script>
<script src="<c:url value='/js/ui-bootstrap-tpls-1.2.4.min.js' />"></script>
<script src="<c:url value='/js/angular-block-ui/angular-block-ui.min.js' />"></script>
<script src="<c:url value='/js/dirPagination.js' />"></script>
<script src="<c:url value='/js/angular-sanitize.min.js' />"></script>
<script src="<c:url value='/js/jquery-1.7.1.min.js' />"></script>
<script src="<c:url value='/js/jquery.pageslide.min.js' />"></script>
<!-- angular locale -->
<script src="<c:url value='/js/i18n/angular-locale_es-mx.js' />"></script>
<script src="<c:url value='/resources/apps/app.js'/>"></script>
<script src="./resources/pad/controller/fuente_datos.js"></script>
<script src="<c:url value='/resources/apps/service/acciones_botones.js' />"></script>
<title>Fuente Datos</title>
</head>

<body>
<br>

	<%@ include file="/WEB-INF/jsp/layouts/headerPAD.jsp" %>
	<script>
		$(".first").pageslide();
	</script>
	
	<div id="div-body" ng-app="myApp"
		ng-controller="FuenteDatosCtrl as Ctrl" >
		
	
		
		<div>
			<div class="col-md-12" align="center">
				<uib-alert ng-repeat="alert in alerts" type="{{alert.type}}"
					close="closeAlert($index)" dismiss-on-timeout="{{alert.time}}">
				<p ng-bind-html="alert.msg"></p>
				</uib-alert>
			</div>
		</div>
		<script type="text/ng-template" id="alert.html">
			<div class="alert" style="background-color:#fa39c3;color:white" role="alert">
				<div ng-transclude></div>
			</div>
		</script>

		<!-- MODAL ELIMINAR-->
		<script type="text/ng-template" id="modalEliminar.html">
		<div align="center" style="text-align: center;  border-style: solid; overflow-y:scroll; padding: 10px;  text-align: center; ">
		<br>
				<span class="lead">¿Desea elminar el registro?<b> {{objetofuenteDatosVO.host}}</br></span>
		
		<br>
		<div align="center"    style="width: 90%; height: 40%; text-align: center; display: inline-block;  ">
			
        <div class="modal-footer">
    		<button class="btn btn-primary btn-sm" type="button" ng-click="eliminarFuenteDatos(fuenteDatosVO)"  ng-disabled="myForm.$invalid">Aceptar</button> 
            <button class="btn btn-primary btn-sm" type="button" ng-click="cancel()">Cancelar</button> 
        </div>

  		</div>
		</script>


		<div class="row">
			<div class="col-md-12" align="center"
				style="vertical-align: middle; text-align: center;">
				<small><small><small>
							<form id="miForm">
								<table class="table table-hover table-bordered table-striped">
									<thead style="font-size: 13px;">
										<tr style="background-color: #e5e5e5;">
											<th class="text-center">Proveedor</th>
											<th class="text-center">Host</th>
											<th class="text-center">Usuario</th>
											<th class="text-center">Puerto</th>
											<th class="text-center">Password</th>
											<th class="text-center">Fecha modificaci&oacute;n</th>
											<th class="text-center"
												style="min-width: 30%; max-width: 30%; width: 30%;"
												colspan="3">Acciones</th>
										</tr>
									</thead>

									<thead style="font-size: 13px;">
										<tr>


											<th align="center" style="max-width: 90px"><small>
													<input type="text" class="form-control input-sm"
													ng-model="proveedor" />
											</small></th>


											<th align="center" style="max-width: 90px"><small>
													<input type="text" class="form-control input-sm"
													ng-model="host" />
											</small></th>

											<th align="center" style="max-width: 90px"><small>
													<input type="text" class="form-control input-sm"
													ng-model="usuario" />
											</small></th>
											<th align="center" style="max-width: 90px"><small>
													<input type="text" class="form-control input-sm"
													ng-model="puerto" />
											</small></th>
											<th align="center" style="max-width: 90px"><small>
													<input type="password" class="form-control input-sm"
													ng-model="password" />
											</small></th>
											<th></th>
											<td align="center">
												<button type="button" class="btn btn-primary btn-sm"
													ng-click="guardarFuenteDatos()">
													Guardar <span class="glyphicon glyphicon-floppy-disk"></span>
												</button>
											</td>
											<td alingn="center"><button type="button"
													class="btn btn-primary btn-sm"
													ng-click="limpiarFormulario()">
													Limpiar <span class="glyphicon glyphicon-remove"></span>
												</button></td>
										</tr>
									</thead>

									<tbody style="font-size: 13px">
										<tr
											ng-repeat="o in listafuenteDatos 
									 									|filter:   { proveedor: o.proveedor }
																		|filter:   { host: o.host }
																		|filter:   { usuario: o.usuario }
																		|filter:   { puerto: o.puerto }">

											<td alingn="center">{{o.proveedor}}</td>
											<td alingn="center">{{o.host}}</td>
											<td alingn="center">{{o.usuario}}</td>
											<td alingn="center">{{o.puerto}}</td>
											<td alingn="center">*******</td>
											<td alingn="center">{{o.fechaModificacion |
												date:'yyyy-MM-dd HH:mm:ss'}}</td>

											<td alingn="center"><button type="button"
													class="btn btn-primary btn-sm"
													ng-click="editarFuenteDatos(o)">
													Editar <span class="glyphicon glyphicon-edit"></span>
												</button></td>
											<td alingn="center"><button type="button"
													class="btn btn-primary btn-sm"
													ng-click="openModalEliminar(o)" data-dismiss="modal"
													ng-disabled="habilitarBotonEliminar">

													Eliminar <span class="glyphicon glyphicon-remove"></span>
												</button></td>

										</tr>
									</tbody>

									
								</table>
							</form>
				</small>
				</small>
				</small>			
							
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
		<div>
		<footer>
			<%@ include file="/footerPAD.jsp"%>
		</footer>
		</div>
</html>






