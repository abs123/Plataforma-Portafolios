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
<script src="./resources/bitacora/controller/catalogo_evento.js"></script>
<title>Catalogo Evento </title>
</head>

<body>
<br>

	<%@ include file="/WEB-INF/jsp/layouts/headerPAD.jsp" %>
	<script>
		$(".first").pageslide();
	</script>
	
	<div id="div-body" ng-app="myApp"
		ng-controller="CatalogoEventoCtrl as Ctrl" >

		<div class="row">
			<div class="col-md-12" align="center"
				style="vertical-align: middle; text-align: center;">
				<small><small><small>
							<form id="miForm">
								<table class="table table-hover table-bordered table-striped">
									<thead style="font-size: 13px;">
										<tr style="background-color: #e5e5e5;">
											<th class="text-center">Codigo</th>
											<th class="text-center">Nombre</th>
											<th class="text-center">Descripcion</th>
											<th class="text-center">Usuario</th>
											<th class="text-center">Fecha modificaci&oacute;n</th>
										</tr>
									</thead>

									<thead style="font-size: 13px;">
										<tr>
											<th align="center" style="max-width: 90px"><small>
													<input type="text" class="form-control input-sm"
													ng-model="o.codigo" />
											</small></th>
											<th align="center" style="max-width: 90px"><small>
													<input type="text" class="form-control input-sm"
													ng-model="o.nombre" />
											</small></th>
											<th align="center" style="max-width: 90px"><small>
													<input type="text" class="form-control input-sm"
													ng-model="o.descripcion" />
											</small></th>
											<th align="center" style="max-width: 90px"><small>
													<input type="text" class="form-control input-sm"
													ng-model="o.usuario" />
											</small></th>
											<th></th>
										</tr>
									</thead>

									<tbody style="font-size: 13px">
										<tr
											ng-repeat="o in listaCatalogoEvento
									 									|filter:   { codigo: o.codigo }
																		|filter:   { nombre: o.nombre }
																		|filter:   { descripcion: o.descripcion }
																		|filter:   { usuario: o.usuario }">
											<td alingn="center">{{o.codigo}}</td>
											<td alingn="center">{{o.nombre}}</td>
											<td alingn="center">{{o.descripcion}}</td>
											<td alingn="center">{{o.usuario}}</td>
											<td alingn="center">{{o.fechaModificacion |date:'yyyy-MM-dd HH:mm:ss'}}</td>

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






