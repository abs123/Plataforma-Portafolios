<%@ page language="java" pageEncoding="UTF-8"
	contentType="text/html;charset=UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!doctype html>
<html lang="es-MX" ng-app="myApp">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<link rel="icon" type="image/vnd.microsoft.icon" href="images/favicon.ico"/>


<link rel="stylesheet" href="<c:url value='/css/bootstrap.min.css' />">
<link rel="stylesheet" type="text/css" href="<c:url value='/css/theonlyone.css' />">
<link href="<c:url value='/css/modal.css' />" rel="stylesheet" type="text/css">
<link rel="stylesheet"	href="<c:url value='/css/angular-block-ui/angular-block-ui.min.css' />" />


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

<script src="./resources/pad/controller/periodicidad.js"></script>
<title>Peridiocidad</title>
</head>
<body>

	<%@ include file="/WEB-INF/jsp/layouts/headerPAD.jsp"%>
	<script>
		$(".first").pageslide();
	</script>


	<div id="div-body" ng-app="myApp"
		ng-controller="PeriodicidadCtrl as Ctrl"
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
		
		<script type="text/ng-template" id="modalEliminarPeriodo.html">
		<div align="center" style="text-align: center;  border-style: solid; overflow-y:scroll; padding: 10px;  text-align: center; ">
		<br>
				<span class="lead">¿Desea eliminar el registro?<b> {{objetoperiodicidadVO.idPeriodicidad}}</br></span>
		
		<br>
		<div align="center"    style="width: 90%; height: 40%; text-align: center; display: inline-block;  ">
			
        <div class="modal-footer">
    		<button class="btn btn-primary btn-sm" type="button" ng-click="eliminarPeriodicidad(periodicidadVO)"  ng-disabled="myForm.$invalid">Aceptar</button> 
            <button class="btn btn-primary btn-sm" type="button" ng-click="cancel()">Cancelar</button> 
        </div>

  		</div>
	</script>


		<div class="row">
			<div class="col-md-12" align="center"
				style="vertical-align: middle; text-align: center;">

				<div class="col-md-6">
					<b>Dias a ejecutar</b> </br>
					<div class="btn-group" role="group" aria-label="Basic checkbox toggle button group" >
						 <label ng-repeat="a in valores"  class="btn btn-outline-primary" >
	      					<input class="btn-check" type="checkbox"  ng-model="mat" value="{{a.Codigo}}"> {{a.Nombre}}
	   					 </label>
   					 </div>
   					 
					
					
				</div>
				<div class="col-md-4">
					<b>Periodicidad</b> <input class="form-control form-control-sm"
						type="text" placeholder="Periodicidad" ng-model="periodicidad">
				</div>
				<div class="col-md-2">
				<b>Accion</b>
				</br>
					<button type="button" class="btn btn-primary btn-sm"
						ng-click="guardarPeriodicidad()">
						Guardar <span class="glyphicon glyphicon-floppy-disk"></span>
					</button>
				</div>
			</div>
		</div>
		</br> </br>




		<div class="row">
			<div class="col-md-12" align="center"
				style="vertical-align: middle; text-align: center;">

				<table class="table table-striped table-bordered">
					<tr style="background-color: #e5e5e5;">
						<th class="text-center">ID</th>
						<th class="text-center">Peridiocidad</th>
						<th class="text-center">Valor</th>
						<th class="text-center">Accion</th>

					</tr>

					<tr ng-repeat="o in lstPeriodicidad">
						<td alingn="center">{{o.idPeriodicidad}}</td>
						<td alingn="center">{{o.periodicidad}}</td>
						<td alingn="center">{{o.valor}}</td>
						<td alingn="center">
							<button type="button"
								class="btn btn-primary btn-sm"
								ng-click="openModalEliminarPeriodicidad(o)"	
								data-dismiss="modal"
								ng-disabled="habilitarBotonEliminar">
								Eliminar <span class="glyphicon glyphicon-remove"></span>
							</button>	
						</td>


					</tr>
				</table>
			</div>

		</div>

	</div>
	<br>
	<br>

	<%@ include file="/footerPAD.jsp"%>
</body>
</html>