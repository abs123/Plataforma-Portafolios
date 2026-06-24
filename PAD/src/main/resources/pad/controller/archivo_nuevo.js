'use strict';

App.controller(
	'ArchivoNuevoCtrl', ['$scope', '$uibModal', '$http', '$log', '$filter', '$location', '$timeout', 'FechaService','AccionesBotonesService',
	function($scope, $uibModal, $http, $log, $filter, $location, $timeout, FechaService,AccionesBotonesService) {


		$scope.alerts = [];
		$scope.archivoVO = [];
		$scope.idArchivo = 0;
		$scope.txtBotton = "Guardar";
		$scope.acronimo = "";
		$scope.nombreArchivoOrigen = "";
		$scope.nombreArchivoDestino = "";
		$scope.extensionArchivo = "";
		$scope.rutaOrigen = "";
		$scope.rutaDestino = "";
		$scope.usuario = "NA";
		$scope.fechaModificacion = null;
		$scope.descripcion = "";
		$scope.archivoVO = "";
		$scope.formatosFechas = "@@yyyy@@,@@MMMM@@,@@ddMMyyyy@@,@@yyyyMMdd@@,@@MMMMyyyy@@,AAAAMMDD";
		$scope.selectPeriodicidad;
		$scope.selectFuenteDatosDestino;
		$scope.selectFuenteDatosOrigen;

		$scope.horaInicial;
		$scope.horaFin;

		$scope.diasDiferencia = "";

		$scope.lstFuenteDatosOrigen = [];
		$scope.lstFuenteDatosDestino = [];
		$scope.lstPeriodicidad = [];


		//Titulo página 
		$scope.setMenu = function() {
			document.getElementById("titulo_plataforma_teso").innerHTML = "<div style='float:left;'> Nuevo Archivo </div>  <div class='collapsedash' data-toggle='collapse' data-target='#dashBoard' style='float:left;'> </div>";
		};

		$timeout($scope.setMenu, 0)

		$scope.addAlert = function(type, msg, time) {
			$scope.alerts.push({ type: type, msg: msg, time: time });
			 
			
		};

		$scope.closeAlert = function(index) {
			$scope.alerts.splice(index, 1);
						 
		};

		$scope.closeAllAlert = function() {
		
		if($scope.alerts.length>=1){
		 	$scope.enviaEventoBitacora(55,'Borra alertas','Borra alertas');
		 }
		 
		 $scope.alerts = [];
			
		 
		};

		$scope.inicial = function() {
			if (sessionStorage.getItem('archivoVO')) {
				$scope.archivoVO = JSON.parse(sessionStorage.getItem('archivoVO'));
				if ($scope.archivoVO != null) {
					$scope.idArchivo = $scope.archivoVO.idArchivo;
					$scope.acronimo = $scope.archivoVO.acronimo;
					$scope.nombreArchivoOrigen = $scope.archivoVO.nombreArchivoOrigen;
					$scope.nombreArchivoDestino = $scope.archivoVO.nombreArchivoDestino;
					$scope.extensionArchivo = $scope.archivoVO.extension;
					$scope.rutaOrigen = $scope.archivoVO.rutaOrigen;
					$scope.rutaDestino = $scope.archivoVO.rutaDestino;
					$scope.usuario = $scope.archivoVO.usuarioModificacion;
					$scope.fechaModificacion = $scope.archivoVO.fechaModificacion;
					$scope.descripcion = $scope.archivoVO.descripcion;
					$scope.diasDiferencia = $scope.archivoVO.diasDiferencia;

					for (let i = 0; i < $scope.lstFuenteDatosOrigen.length; i++) {
						if ($scope.lstFuenteDatosOrigen[i].idFuenteDatos == $scope.archivoVO.idFuenteDatosOrigen) {
							$scope.selectFuenteDatosOrigen = $scope.lstFuenteDatosOrigen[i];
							break;
						}
					}

					for (let i = 0; i < $scope.lstFuenteDatosDestino.length; i++) {
						if ($scope.lstFuenteDatosDestino[i].idFuenteDatos == $scope.archivoVO.idFuenteDatosDestino) {
							$scope.selectFuenteDatosDestino = $scope.lstFuenteDatosDestino[i];
							break;
						}
					}

					for (let i = 0; i < $scope.lstPeriodicidad.length; i++) {
						if ($scope.lstPeriodicidad[i].idPeriodicidad == $scope.archivoVO.idPeriodicidad) {
							$scope.selectPeriodicidad = $scope.lstPeriodicidad[i];
							break;
						}
					}
					console.log($scope.archivoVO.horaInicial);
					console.log($scope.fechaActual);
					if ($scope.archivoVO.horaInicial == null) {
						$scope.horaInicial = new Date();
					} else {
						$scope.horaInicial = new Date();
					}

					console.log($scope.archivoVO.horaFinal);
					if ($scope.archivoVO.horaFinal == null) {
						$scope.horaFinal = new Date();
					} else {
						$scope.horaFinal = new Date();
					}

					$scope.borrarDelOrigen = $scope.archivoVO.borrarDelOrigen;

					$scope.txtBotton = "Actualizar";
				} else {
					$scope.idArchivo = 0;
					$scope.acronimo = "";
					$scope.nombreArchivoOrigen = "";
					$scope.nombreArchivoDestino = "";
					$scope.extensionArchivo = "";
					$scope.rutaOrigen = "";
					$scope.rutaDestino = "";
					$scope.usuario = "";
					$scope.fechaModificacion = "";
					$scope.descripcion = "";

					$scope.selectPeriodicidad = [];
					$scope.selectFuenteDatosOrigen = [];
					$scope.selectFuenteDatosDestino = [];

					$scope.horaInicial = new Date();
					$scope.horaFinal = new Date();


					$scope.txtBotton = "Guardar";
				}
			} else {
				$scope.addAlert('danger', 'No se encontro el objeto, favor de comunicar con sistemas');
			}
		};

		$scope.obtenerFuenteDatos = function() {
			$http.get('./obtenerFuenteDatos').success(
				function(resp) {
					$scope.lstFuenteDatosOrigen = resp;
					$scope.lstFuenteDatosDestino = resp;

					$scope.obtenerPeriodicidad();
				});
		};

		$scope.obtenerPeriodicidad = function() {
			$http.get('./obtenerPeriodicidad').success(
				function(resp) {
					$scope.lstPeriodicidad = resp;
					$scope.inicial();
					console.log($scope.lstPeriodicidad)
				});
		};


		$scope.obtenExtension = function(valor) {
			if (valor != "" && valor.includes('.')) {
				$scope.extensionArchivo = valor.slice(valor.indexOf('.') + 1);
				$scope.nombreArchivoDestino = valor;
			} else {
				$scope.extensionArchivo = "";
				$scope.nombreArchivoDestino = "";
			}
			console.log("nombre contiene formato? " + $scope.validaFormatoFechaEnCadena(valor));
		};

		$scope.guardarArchivo = function() {
		 	$scope.closeAllAlert();
			console.log("ENTRO guardarArchivo");

        

			if ($scope.acronimo != "" &&
				($scope.nombreArchivoOrigen != "" && $scope.validaFormatoFechaEnCadena($scope.nombreArchivoOrigen)) &&
				($scope.nombreArchivoDestino != "" && $scope.validaFormatoFechaEnCadena($scope.nombreArchivoDestino)) &&
				$scope.extensionArchivo != "" &&
				($scope.rutaOrigen != "" && $scope.rutaOrigen.substr($scope.rutaOrigen.length - 1, 1) == "/" && $scope.validaFormatoFechaEnCadena($scope.rutaOrigen)) &&
				($scope.rutaDestino != "" && $scope.rutaDestino.substr($scope.rutaDestino.length - 1, 1) == "/" && $scope.validaFormatoFechaEnCadena($scope.rutaDestino)) &&
				($scope.selectPeriodicidad != null && $scope.selectPeriodicidad.idPeriodicidad > 0) &&
				($scope.selectFuenteDatosDestino != null && $scope.selectFuenteDatosDestino.idFuenteDatos > 0) &&
				($scope.selectFuenteDatosOrigen != null && $scope.selectFuenteDatosOrigen.idFuenteDatos > 0) &&
				(($scope.selectFuenteDatosOrigen.idFuenteDatos != $scope.selectFuenteDatosDestino.idFuenteDatos && $scope.rutaOrigen == $scope.rutaDestino)
					|| ($scope.selectFuenteDatosOrigen.idFuenteDatos == $scope.selectFuenteDatosDestino.idFuenteDatos && $scope.rutaOrigen != $scope.rutaDestino)
					|| ($scope.selectFuenteDatosOrigen.idFuenteDatos != $scope.selectFuenteDatosDestino.idFuenteDatos && $scope.rutaOrigen != $scope.rutaDestino))
			) {
				console.log("registro valido");

				var archivoVO = {};

				if ($scope.idArchivo != 0) {
					archivoVO.idArchivo = $scope.idArchivo;
				}
				archivoVO.acronimo = $scope.acronimo;
				archivoVO.nombreArchivoOrigen = $scope.nombreArchivoOrigen;
				archivoVO.extension = $scope.extensionArchivo;
				archivoVO.nombreArchivoDestino = $scope.nombreArchivoDestino;
				archivoVO.idFuenteDatosOrigen = $scope.selectFuenteDatosOrigen.idFuenteDatos;
				archivoVO.idFuenteDatosDestino = $scope.selectFuenteDatosDestino.idFuenteDatos;
				archivoVO.idPeriodicidad = $scope.selectPeriodicidad.idPeriodicidad;
				archivoVO.descripcion = $scope.descripcion;
				archivoVO.borrarDelOrigen = $scope.borrarDelOrigen;
				archivoVO.activo = 1;
				archivoVO.horaInicial = $scope.horaInicial;
				archivoVO.horaFinal = $scope.horaFinal;
				archivoVO.rutaOrigen = $scope.rutaOrigen;
				archivoVO.rutaDestino = $scope.rutaDestino;
				archivoVO.diasDiferencia = $scope.diasDiferencia;
				console.log(">>>>>>> idPeriodicidad" + archivoVO.idPeriodicidad);
				console.log(">>>>>>> diasDiferencia" + archivoVO.diasDiferencia);

				$http.post('./guardarArchivo', archivoVO).success(function(resp) {
					if (resp.idArchivo != null) {
						console.log(resp);
						$scope.idArchivo = resp.idArchivo;
						$scope.txtBotton = "Actualizar";
						$scope.usuario = resp.usuarioModificacion;
						$scope.fechaModificacion = resp.fechaModificacion;
						console.log($scope.idArchivo + " usuario " + $scope.usuario + "  fechaMod" + $scope.fechaModificacion +
							"idPeriodicidad" + $scope.selectPeriodicidad.idPeriodicidad);
						$scope.addAlert('success', 'El Registro se guardo de manera correcta.', 60000);
						$scope.enviaEventoBitacora(54,'archivo','guarda archivo');
						
					} else {
						if (resp.errorDescripcion != "") {
							$scope.addAlert('danger', resp.errorDescripcion);
						} else {
							$scope.addAlert('danger', 'No se guardo el monto de manera correcta.');
						}
					}
				});


			}
			if ($scope.selectFuenteDatosOrigen == null) {
				$scope.addAlert('danger', 'Seleccione fuente de datos Origen.');
			}
			if ($scope.selectFuenteDatosDestino == null) {
				$scope.addAlert('danger', 'Seleccione fuente de datos Destino.');
			}
			if ($scope.selectPeriodicidad == null) {
				$scope.addAlert('danger', 'Seleccione Periodicidad.');
			}
			if ($scope.selectFuenteDatosOrigen != null && $scope.selectFuenteDatosOrigen.idFuenteDatos == 0) {
				$scope.addAlert('danger', 'Seleccione fuente de datos Origen.');
			}
			if ($scope.selectFuenteDatosDestino != null && $scope.selectFuenteDatosDestino.idFuenteDatos == 0) {
				$scope.addAlert('danger', 'Seleccione fuente de datos Destino.');
			}
			if ($scope.selectPeriodicidad != null && $scope.selectPeriodicidad.idPeriodicidad == 0) {
				$scope.addAlert('danger', 'Seleccione periodicidad.');
			}
			if ($scope.acronimo == "") {
				$scope.addAlert('danger', 'Indique el acronimo');
			}
			if ($scope.nombreArchivoOrigen == "") {
				$scope.addAlert('danger', 'Indique el nombre del Archivo Origen');
			}
			if ($scope.nombreArchivoOrigen != "" && !$scope.validaFormatoFechaEnCadena($scope.nombreArchivoOrigen)) {
				$scope.addAlert('danger', 'Los formatos validos para el formato de fecha en el nombre Origen son:"@@yyyy@@,@@MMMM@@,@@ddMMyyyy@@,@@yyyyMMdd@@,@@MMMMyyyy@@,AAAAMMDD"  ');
			}
			if ($scope.nombreArchivoOrigen != "" && $scope.extensionArchivo == "") {
				$scope.addAlert('danger', 'El nombre del archivo no contiene la extension');
			}
			if ($scope.nombreArchivoDestino == "") {
				$scope.addAlert('danger', 'Indique el nombre del Archivo Destino');
			}
			if ($scope.nombreArchivoDestino != "" && !$scope.validaFormatoFechaEnCadena($scope.nombreArchivoDestino)) {
				$scope.addAlert('danger', 'Los formatos validos para el formato de fecha en el nombre Destino son:"@@yyyy@@,@@MMMM@@,@@ddMMyyyy@@,@@yyyyMMdd@@,@@MMMMyyyy@@,AAAAMMDD"  ');
			}
			if ($scope.rutaOrigen == "") {
				$scope.addAlert('danger', 'Indique la Ruta del origen donde se buscara el archivo ');
			}
			if ($scope.rutaOrigen != "" && !$scope.validaFormatoFechaEnCadena($scope.rutaOrigen)) {
				$scope.addAlert('danger', 'Los formatos validos para el formato de fecha en la Ruta Origen son:"@@yyyy@@,@@MMMM@@,@@ddMMyyyy@@,@@yyyyMMdd@@,@@MMMMyyyy@@,AAAAMMDD"  ');
			}
			if ($scope.rutaDestino == "") {
				$scope.addAlert('danger', 'Indique la Ruta del Destino donde se depositar el archivo ');
			}
			if ($scope.rutaDestino != "" && !$scope.validaFormatoFechaEnCadena($scope.rutaDestino)) {
				$scope.addAlert('danger', 'Los formatos validos para el formato de fecha en la Ruta Destino son:"@@yyyy@@,@@MMMM@@,@@ddMMyyyy@@,@@yyyyMMdd@@,@@MMMMyyyy@@,AAAAMMDD"  ');
			}
			if ($scope.rutaOrigen != "" && $scope.rutaOrigen.substr($scope.rutaOrigen.length - 1, 1) !== "/") {
				$scope.addAlert('danger', 'La ruta origen no cumple con el formato .../ ');
			}
			if ($scope.rutaDestino != "" && $scope.rutaDestino.substr($scope.rutaDestino.length - 1, 1) !== "/") {
				$scope.addAlert('danger', 'La ruta destino no cumple con el formato .../ ');
			}

			if ($scope.selectFuenteDatosOrigen.idFuenteDatos == $scope.selectFuenteDatosDestino.idFuenteDatos && $scope.rutaOrigen == $scope.rutaDestino) {
				$scope.addAlert('danger', 'La fuente de datos y ruta del origen deben ser distintos al destino ');
			}
			
		};
		
		
		$scope.enviaEventoBitacora= function (idEvento, pagina, query) {
		console.log("idEvento" + idEvento +  " ,pagina: " +  pagina +  " ,query: " + query );
		var bitacoraActividadVO = {};
    	bitacoraActividadVO.idEvento=idEvento;
    	bitacoraActividadVO.tabla=pagina;
    	bitacoraActividadVO.query=query;
    	console.log (bitacoraActividadVO);
    	AccionesBotonesService.botonGenerico(bitacoraActividadVO)
		.then(
				function(d) {
					console.log(d);
					
				},
				function(errResponse){
					console.error('Error while fetching Currencies');
				}
		);
	}
	

		/*
		Valida si la cadena recibida contiene un formato de fecha valido para que al momento de procesar el archivo
		con la fecha del sistema pueda ser reemplazado correctamente se toman como base los formatos de Autoservicio
		se aplica para nombreOrigen, destino, rutaOrigen y destino
		 */
		$scope.validaFormatoFechaEnCadena = function(valor) {
			console.log("Entra validacion cadena");
			if (valor != "" && valor.includes("AAAAMMDD")) {
				if (valor.includes("@@"))
					return false;
				else
					return true;
			} else if (valor != "" && valor.includes("@@")) {
				var iniciaFormato = valor.indexOf('@@');
				var terminaFormato = valor.indexOf('@@', iniciaFormato + 2);
				var formatoFecha = valor.substr(iniciaFormato, (terminaFormato + 2) - iniciaFormato);
				console.log("Cadena:" + valor + " ini:" + iniciaFormato + " fin: " + terminaFormato + " formato: " + formatoFecha);
				return $scope.formatosFechas.includes(formatoFecha);
			} else {

				return true;
			}
		};


		/* Código perteneciente al datePicker */
		$scope.dateOptions = {
			formatYear: 'hh:mm',
			startingDay: 1,
			minMode: 'year'
		};

		$scope.formats = ['hh:mm'];
		$scope.format = $scope.formats[0];

		$scope.popupIni = {
			opened: false
		};

		$scope.openDatePickerIni = function() {
			$scope.popupIni.opened = true;
		};

		$scope.popupFin = {
			opened: false
		};

		$scope.openDatePickerFin = function() {
			$scope.popupFin.opened = true;
		};

		//fin

		$scope.popupHIni = {
			opened: false
		};

		$scope.openDatePickerIni = function() {
			$scope.popupHIni.opened = true;
		};

		$scope.popupHFin = {
			opened: false
		};

		$scope.openDatePickerHFin = function() {
			$scope.popupHFin.opened = true;
		};

		function setInput(val) {
			// set the value of the element and force validation.
			console.log(document.getElementById('exampleInput'));
		};



		/* ********************************** */

		//FUNCION FECHA SISTEMA 			
		$scope.obtenerFechaSistema = function() {
			FechaService.getFechaSistema()
				.then(
					function(d) {
						$scope.fechaActual = d;
					},
					function(errResponse) {
						console.error('Error while fetching getFechaSistema');
					}
				);
		};
		$scope.obtenerFechaSistemaA = function() {
			FechaService.getFechaSistemaA()
				.then(
					function(d) {
						$scope.fechaActual = d;
					},
					function(errResponse) {
						console.error('Error while fetching getFechaSistema');
					}
				);
		};;
		$scope.obtenerFechaSistemaB = function() {
			FechaService.getFechaSistemaB()
				.then(
					function(d) {
						var date = d.split("-").join("/");
						$scope.fechaActual = Date.parse(date);
					},
					function(errResponse) {
						console.error('Error while fetching getFechaSistema');
					}
				);
		};;
		$scope.obtenerFechaSistemaC = function() {
			FechaService.getFechaSistemaC()
				.then(
					function(d) {
						var date = d.split("-").join("/");
						$scope.fechaActual = Date.parse(date);
					},
					function(errResponse) {
						console.error('Error while fetching getFechaSistema');
					}
				);
		};

		console.log("entro js");
		$scope.obtenerFechaSistema();
		$scope.obtenerFuenteDatos();
	}]);