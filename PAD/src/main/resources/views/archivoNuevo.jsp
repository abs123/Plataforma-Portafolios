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

<script src="./resources/pad/controller/archivo_nuevo.js"></script>
<script type="text/javascript" src="<c:url value='/resources/apps/service/acciones_botones.js' />"></script>
<title>Archivo Nuevo</title>
</head>
<body>

	<%@ include file="/WEB-INF/jsp/layouts/headerPAD.jsp"%>
	<script>
		$(".first").pageslide();
	</script>

	<div id="div-body" ng-app="myApp"
		ng-controller="ArchivoNuevoCtrl as Ctrl"
		style="width: 100%; text-center: center; padding-left: 1%; padding-top: 7px;">

		<div class="row">

			<div class="form-group">
				<uib-alert ng-repeat="alert in alerts" type="{{alert.type}}"
					close="closeAlert($index)" dismiss-on-timeout="{{alert.time}}">
				<p ng-bind-html="alert.msg"></p>
				</uib-alert>
			</div>
			<script type="text/ng-template" id="alert.html">
				<div class="alert" style="background-color:#fa39c3;color:white" role="alert">
					<div ng-transclude></div>
				</div>
			</script>
			<div class="row" style="padding-left: 50px; padding-right: 50px;"
				style="background-color: #e5e5e5;">
				<div class="control-label col-sm-5" style="text-align: left"
					ng-show="idArchivo == 0">
					<h2>
						<span class="glyphicon glyphicon-file"></span> Nuevo Archivo
					</h2>
				</div>
				<div class="control-label col-sm-5" style="text-align: left"
					ng-show="idArchivo != 0">
					<h2>
						<span class="glyphicon glyphicon-file"></span> Editar Archivo
					</h2>
				</div>
				<label class="control-label col-sm-2" style="text-align: rigth"
					for="usuarioModificacion" ng-show="idArchivo != 0">Usuario
					modificacion:</label> <label class="control-label col-sm-1"
					style="text-align: rigth" for="usuarioModificacion"
					ng-show="idArchivo != 0">{{ usuario }}</label> <label
					class="control-label col-sm-2" style="text-align: rigth"
					for="fechaModificacion" ng-show="idArchivo != 0">fecha
					modificacion:</label> <label class="control-label col-sm-2"
					style="text-align: igth" for="fechaModificacion"
					ng-show="idArchivo != 0">{{ fechaModificacion |
					date:"yyyy-MM-dd HH:mm"}}</label>

			</div>

			<div class="row" style="padding-left: 50px; padding-right: 50px;">
				<table class="table table-striped table-bordered">
					<tr style="background-color: #e5e5e5;">
						<th class="text-left" style="padding: 4px">Datos</th>
						<th class="text-left" style="padding: 4px">Capturar Datos</th>
					</tr>

					<tr>
						<td td alingn="left"><label for="acronimo">Acr&oacute;nimo:</label></td>					 
						<td><input type="text" class="form-control form-control-sm"
							style="width: 400px; heigth: 1px" id="acronimo"
							placeholder="Acronimo" ng-model="acronimo"></td>
					</tr>

					<tr>
						<td alingn="left"><label for="nombreOrigen">Nombre
								del archivo origen:</label></td>
						<td><input type="text" class="form-control form-control-sm"
							style="width: 400px; heigth: 1px" id="nombreOrigen"
							placeholder="Nombre del archivo" ng-model="nombreArchivoOrigen"
							ng-blur="obtenExtension( nombreArchivoOrigen)"></td>
					</tr>

					<tr>
						<td alingn="left"><label for="nombreOrigen">Extensi&oacute;n
								del archivo:</label></td>
						<td><input type="text" class="form-control form-control-sm"
							style="width: 400px; heigth: 1px" id="nombreOrigen"
							placeholder="Extensión del archivo" ng-model="extensionArchivo"
							disabled></td>
					</tr>

					<tr>
						<td alingn="left"><label for="nombreDestino">Nombre
								del archivo destino:</label></td>
						<td><input type="text" class="form-control form-control-sm"
							style="width: 400px; heigth: 1px" id="nombreDestino"
							placeholder="Nombre del archivo" ng-model="nombreArchivoDestino">
						</td>
					</tr>

					<tr>
						<td alingn="left"><label for="rDestino">Descripci&oacute;n:</label></td>
						<td><input type="text" class="form-control form-control-sm"
							style="width: 400px; heigth: 1px" id="rDestino"
							placeholder="Descripción del Archivo" ng-model="descripcion"></td>

					</tr>

					<tr>
						<td alingn="left"><label for="fuenteDatosOrigen">Fuente
								de datos origen:</label></td>
						<td><select name="fuenteDatosOrigen" id="fuenteDatosOrigen"
							ng-model="selectFuenteDatosOrigen"
							class="form-control form-control-sm"
							style="width: 400px; heigth: 1px"
							ng-options="x.proveedor for x in lstFuenteDatosOrigen">
								<option value="">---seleccione---</option>
						</select></td>
					</tr>

					<tr>
						<td alingn="left"><label for="rDestino">Ruta origen:</label></td>
						<td><input type="text" class="form-control form-control-sm"
							style="width: 400px; heigth: 1px" id="rDestino"
							placeholder="Ruta del origen" ng-model="rutaOrigen"></td>
					</tr>

					<tr>
						<td alingn="left"><label for="fuenteDatosDestino">Fuente
								de datos destino:</label></td>
						<td><select name="fuenteDatosDestino" id="fuenteDatosDestino"
							ng-model="selectFuenteDatosDestino"
							class="form-control form-control-sm"
							style="width: 400px; heigth: 1px"
							ng-options="x.proveedor for x in lstFuenteDatosDestino">
								<option value="">---seleccione---</option>
						</select></td>
					</tr>

					<tr>
						<td alingn="left"><label for="rDestino">Ruta destino:</label></td>
						<td><input type="text" class="form-control form-control-sm"
							style="width: 400px; heigth: 1px" id="rDestino"
							placeholder="Ruta del destino" ng-model="rutaDestino"></td>
					</tr>

					<tr>
						<td alingn="left"><label for="periodicidad">Periodicidad:</label></td>
						<td><select name="periodicidad" id="periodicidad"
							periodicidad""
						ng-model="selectPeriodicidad"
							class="form-control form-control-sm"
							style="width: 400px; heigth: 1px"
							ng-options="x.periodicidad for x in lstPeriodicidad">
								<option value="">---seleccione---</option>
						</select></td>
					</tr>

					<tr>
						<td alingn="left"><label for="dateHoraInicial">Hora
								Inicio:</label></td>
						<td><input type="time" class="form-control form-control-sm"
							style="width: 400px; heigth: 1px" id="dateHoraInicial"
							name="dateHoraInicial" ng-model="horaInicial" placeholder="HH:mm"
							required /></td>
					</tr>

					<tr>
						<td alingn="left"><label for="dateHoraFinal">Hora
								Final:</label></td>
						<td><input type="time" class="form-control form-control-sm"
							style="width: 400px; heigth: 1px" id="dateHoraFinal"
							name="dateHoraFinal" ng-model="horaFinal" placeholder="HH:mm"
							required /></td>
					</tr>
					<tr>
					<td alingn="left"><label for="diasDiferencia">D&iacute;as diferencia</label></td>
						<td><input type="text" class="form-control form-control-sm"
							style="width: 400px; heigth: 1px" id="diasDiferencia"
							placeholder="Días diferencia" ng-model="diasDiferencia"></td>
					</tr>

					<tr>
						<td alingn="left"><label><input
								class="form-check-input" type="checkbox" value=""
								ng-model="borrarDelOrigen" id="borrarDelOrigen" checked />
								Borrar del Origen</label></td>

						<td><button type="button" class="btn btn-danger btn-sm"
								ng-click="guardarArchivo()">&nbsp;&nbsp;{{txtBotton}}</button>
							<button type="button" class="btn btn-danger btn-sm"
								ng-click="closeAllAlert()">&nbsp;&nbsp;Borrar alertas</button></td>
					</tr>



				</table>

			</div>




		</div>


	</div>



</body>
<%@ include file="/footerPAD.jsp"%>
</html>

