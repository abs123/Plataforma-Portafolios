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

<!-- angular locale -->
<script src="<c:url value='/js/i18n/angular-locale_es-mx.js' />"></script>

<script src="<c:url value='/resources/apps/app.js'/>"></script>
<script src="<c:url value='/resources/pad/controller/archivo.js'/>"></script>
<script src="<c:url value='/resources/apps/service/acciones_botones.js' />"></script>

</head>

<title>Archivo</title>
<%
System.out.println("555555555555555555555555555555555555555555555555555555555555555555555555555");
System.out.print(getServletContext().getContextPath());
%>
<body ng-app="myApp">
	<%@ include file="/WEB-INF/jsp/layouts/headerPAD.jsp"%>
	<script>
		$(".first").pageslide();
	</script>


	<div id="div-body" ng-controller="ArchivoCtrl as Ctrl"
		style="width: 97%; text-center: center; padding-left: 0%; padding-right: 2%; padding-top: 7px;">
		<br>
		<div class="row">


			<div id="divHijo">
				<div id="div-scroll">
					<table class="table table-hover table-bordered table-striped">

						<thead style="font-size: 13px;">
							<tr style="background-color: #e5e5e5;">
								<th class="text-center"
									style="min-width: 90px; max-width: 90px; border-bottom-width: 0px;">Acr&oacute;nimo</th>
								<th class="text-center"
									style="min-width: 90px; max-width: 90px; border-bottom-width: 0px;">Nom.
									Origen</th>
								<th class="text-center">Extensi&oacute;n</th>
								<th class="text-center"
									style="min-width: 90px; max-width: 90px; border-bottom-width: 0px;">Nom.
									Destino</th>
								<th class="text-center">Descripci&oacute;n</th>
								<th class="text-center">Proveedor origen</th>
								<th class="text-center"
									style="min-width: 90px; max-width: 90px; border-bottom-width: 0px;">Ruta
									origen</th>
								<th class="text-center">Borrar del origen</th>
								<th class="text-center">Proveedor destino</th>
								<th class="text-center"
									style="min-width: 90px; max-width: 90px; border-bottom-width: 0px;">Ruta
									destino</th>
								<th class="text-center">Periodicidad</th>
								<th class="text-center">Hora inicio</th>
								<th class="text-center">Hora fin</th>
								<th class="text-center">Usuario</th>
								<th class="text-center">Fecha modificaci&oacute;n</th>
								<th class="text-center">Dias diferencia</th>
								<th class="text-center"
									style="min-width: 30%; max-width: 30%; width: 30%;" colspan="3">Acciones</th>
							</tr>
						</thead>

						<tr>
							<th align="center"
								style="min-width: 90px; max-width: 90px; border-bottom-width: 0px;""><small>
									<input type="text" class="form-control input-sm"
									ng-model="o.acronimo" />
							</small></th>
							<th align="center" style="max-width: 90px"><small> <input
									type="text" class="form-control input-sm"
									ng-model="o.nombreArchivoOrigen" />
							</small></th>
							<th align="center" style="max-width: 90px"><small> <input
									type="text" class="form-control input-sm"
									ng-model="o.extension" />
							</small></th>
							<th align="center" style="max-width: 90px"><small> <input
									type="text" class="form-control input-sm"
									ng-model="o.nombreArchivoDestino" />
							</small></th>
							<th align="center" style="max-width: 90px"><small> <input
									type="text" class="form-control input-sm"
									ng-model="o.descripcion" />
							</small></th>
							<th align="center" style="max-width: 90px"><small> <input
									type="text" class="form-control input-sm"
									ng-model="o.proveedorOrigen" />
							</small></th>
							<th align="center" style="max-width: 90px"><small> <input
									type="text" class="form-control input-sm"
									ng-model="o.rutaOrigen" />
							</small></th>
							<th align="center" style="max-width: 90px"><small> <input
									type="text" class="form-control input-sm"
									ng-model="o.borrarDelOrigen" />
							</small></th>
							<th align="center" style="max-width: 90px"><small> <input
									type="text" class="form-control input-sm"
									ng-model="o.proveedorDestino" />
							</small></th>
							<th align="center" style="max-width: 90px"><small> <input
									type="text" class="form-control input-sm"
									ng-model="o.rutaDestino" />
							</small></th>
							<th align="center" style="max-width: 90px"><small> <input
									type="text" class="form-control input-sm"
									ng-model="o.desPeriodicidad" />
							</small></th>
							<th align="center" style="max-width: 90px"><small> <input
									type="text" class="form-control input-sm"
									ng-model="o.horaInicial" />
							</small></th>
							<th align="center" style="max-width: 90px"><small> <input
									type="text" class="form-control input-sm"
									ng-model="o.horaFinal" />
							</small></th>
							<th align="center" style="max-width: 90px"><small> <input
									type="text" class="form-control input-sm"
									ng-model="o.usuarioModificacion" />
							</small></th>
							<th align="center" style="max-width: 90px"><small> <input
									type="text" class="form-control input-sm"
									ng-model="o.fechaModificacion" />
							</small></th>
							<th align="center" style="max-width: 90px"><small> <input
									type="text" class="form-control input-sm"
									ng-model="o.diasDiferencia" />
							</small></th>
							<th class="text-center col-md-2" style="max-width: 90px"><small>
									<div class="col-md-6">
										<a href="./archivoNuevo" class="btn btn-primary btn-sm"
											ng-click="archivoEditaroNuevo(null)">Nuevo <span
											class="glyphicon glyphicon-file"></a>
							</small>
								</div></th>
							<th></th>
						</tr>

						<tbody style="font-size: 10.5px; padding: 6px;">
							<tr
								ng-repeat="o in listaArchivo

							|filter:   { acronimo: o.acronimo }
							|filter:   { nombreArchivoOrigen: o.nombreArchivoOrigen }
							|filter:   { extension: o.extension }
							|filter:   { nombreArchivoDestino: o.nombreArchivoDestino }
							|filter:   { descripcion: o.descripcion }
							|filter:   { fuenteDatosOrigen: o.proveedorOrigen }
							|filter:   { rutaOrigen: o.rutaOrigen }
							|filter:   { borrarDelOrigen: o.borrarDelOrigen }
							|filter:   { fuenteDatosDestino: o.proveedorDestino }
							|filter:   { rutaDestino: o.rutaDestino }
							|filter:   { periodicidad: o.desPeriodicidad }
							|filter:   { horaInicial: o.horaInicial }
							|filter:   { horaFinal: o.horaFinal }
							|filter:   { usuarioModificacion: o.usuarioModificacion }
							|filter:   { fechaModificacion: o.fechaModificacion}
							|filter:   { diasDiferencia: o.diasDiferencia}">

								<td alingn="center">{{o.acronimo}}</td>
								<td alingn="center">{{o.nombreArchivoOrigen}}</td>
								<td alingn="center">{{o.extension}}</td>
								<td alingn="center">{{o.nombreArchivoDestino}}</td>
								<td alingn="center">{{o.descripcion}}</td>
								<td alingn="center">{{o.proveedorOrigen}}</td>
								<td alingn="center">{{o.rutaOrigen}}</td>
								<td alingn="center" ng-show="o.borrarDelOrigen">Si</td>
								<td alingn="center" ng-show="!o.borrarDelOrigen">No</td>
								<td alingn="center">{{o.proveedorDestino}}</td>
								<td alingn="center">{{o.rutaDestino}}</td>
								<td alingn="center">{{o.periodicidad}}</td>
								<td alingn="center">{{o.horaInicial}}</td>
								<td alingn="center">{{o.horaFinal}}</td>
								<td alingn="center">{{o.usuarioModificacion}}</td>
								<td alingn="center">{{o.fechaModificacion| date:'yyyy-MM-dd
									HH:mm:ss'}}</td>
								<td alingn="center">{{o.diasDiferencia}}</td>
								<td class="text-center col-md-2">
									<div class="col-md-6">
										<a href="./archivoNuevo" class="btn btn-primary btn-sm"
											ng-click="archivoEditaroNuevo(o)">Editar <span
											class="glyphicon glyphicon-edit"></a>
									</div>

								</td>
								<td class="text-center col-md-2">
									<div class="col-md-6">
										<button type="button" class="btn btn-primary btn-sm"
											ng-click="borradoLogicoArchivo(o)">
											Eliminar <span class="glyphicon glyphicon-remove">
										</button>
									</div>
								</td>
							</tr>
						</tbody>
					</table>
				</div>
			</div>


		</div>
	</div>

</body>
<footer>
	<%@ include file="/footerPAD.jsp"%>
</footer>
</html>