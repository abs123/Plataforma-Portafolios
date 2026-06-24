<%@ page language="java" pageEncoding="UTF-8" contentType="text/html;charset=UTF-8"%>

<!doctype html>
<html lang="es-MX" ng-app="myApp">

<head>	
	<meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <link rel="icon" type="image/vnd.microsoft.icon" href="images/faviconAniversario.ico"/>
    
    <link rel="stylesheet" href="<c:url value='/css/bootstrap.min.css' />">
	<link rel="stylesheet" type="text/css" href="<c:url value='/css/theonlyone.css' />">
    <link href="<c:url value='/css/modal.css' />" rel="stylesheet" type="text/css">
	<link rel="stylesheet" href="<c:url value='/css/angular-block-ui/angular-block-ui.min.css' />"/>
	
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

	<script src="./js-ctrls/cuentas/app.js"></script>




	<title>Permisos PAD</title>
</head>
<body>
	
	<%@ include file="/WEB-INF/jsp/layouts/headerPAD.jsp"%>
	<script>
		$(".first").pageslide();
	</script>

	<script src="./resources/pad/controller/permisosPAD.js"></script>


	<div id="div-body" ng-app="myApp"
		ng-controller="PermisosPADCtrl as Ctrl"
		style="width: 99%; text-center: center; padding-left: 1%; padding-top: 7px;">
		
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
		
		
		<div class="row">
			<div class="col-md-12" align="center"
				style="vertical-align: middle; text-align: center;">
				
				<table class="table table-striped table-bordered">
				<tr style="background-color: #e5e5e5;">
    				<th align="center" style="max-width: 90px">Nombre usuario</th>
    				<th align="center" style="max-width: 90px">Tipo usuario</th>
    				<th align="center" style="max-width: 90px"> </th>
 				</tr>
 					
				<tr>
    				<td align="left" style="max-width: 120px">
    				<label for="Name">Usuario</label>
    				<select name="usuario" id="usuario" ng-model = "selectUsuarioPermiso"  ng-change = "obtenerArchivosUsuarioPermisos()" class="form-control form-control-sm" 
    				ng-options = "x.userName for x in listaUsuariosPermisos"  >
  					<option value="">Seleccione usuario</option>
					</select></td>
    				<td align="left" style="max-width: 90px"> <label for="Name">Interno / Externo</label></td>
    				<td> </td>
    				
 				</tr>
 				
 				
 				<tr>
 					<th align="center" style="max-width: 90px">Archivo</th>
    				<th align="center" style="max-width: 90px">Carga</th>
    				<th align="center" style="max-width: 90px">Descarga</th>
 				</tr>
 				
 				
 				<tr ng-repeat= "x in listaArchivosUsuariosPermisos">
 					<td align="left" style="max-width: 90px"> {{x.nombreArchivo}}</td>
    				<td align="left" style="max-width: 90px"> <input type="checkbox" id="cbox1" ng-model ="x.permisoCarga" ng-change= guardarUsuariosPermisos(x,1) > </td>
    				<td align="left" style="max-width: 90px"> <input type="checkbox" id="cbox2" ng-model ="x.permisoDescarga" ng-change= guardarUsuariosPermisos(x,2) > </td>
 				</tr>
 				
 				
				</table>
			</div>
		</div>
	</div>

	<%@ include file="/footerPAD.jsp"%>
</body>
</html>