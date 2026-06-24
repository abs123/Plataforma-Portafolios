var App = angular.module('myApp', ['ngAnimate', 'ui.bootstrap', 'blockUI']);

App.controller(
	'FuenteDatosCtrl', ['$scope', '$timeout', '$http', 'blockUI', '$uibModal', '$log','AccionesBotonesService',
	function($scope, $timeout, $http, $blockUI, $uibModal, $log,AccionesBotonesService) {

		$scope.alerts = [];
		$scope.listafuenteDatos = [];
		$scope.fuenteDatosVO = {};
		$scope.idFuenteDatos = "";
		$scope.host = "";
		$scope.proveedor = "";
		$scope.usuario = "";
		$scope.puerto = "";
		$scope.password = "";
		$scope.txtBotton = 'Guardar';
		$scope.habilitarBotonEliminar = true;


		//FUNCION MSG 
		$scope.addAlert = function(type, msg, time) {
			$scope.alerts.push({ type: type, msg: msg, time: time });
		};

		$scope.closeAlert = function(index) {
			$scope.alerts.splice(index, 1);
		};

		//FUNCION ASIGNAR TITULO A LA PAGINA  
		$scope.setMenu = function() {
				document.getElementById("titulo_plataforma_teso").innerHTML = "<div style='float:left;'> Fuente de Datos </div>  <div class='collapsedash' data-toggle='collapse' data-target='#dashBoard' style='float:left;'> </div>";
			};
			
		$timeout($scope.setMenu, 0)


		//OBTENER FUENTE DE DATOS
		$scope.obtenerFuenteDatos = function() {
			console.log("obtener lista de fuente de datos");
			$http.get('./obtenerFuenteDatos').success(
				function(resp) {
					$scope.listafuenteDatos = resp;
					$scope.deshabilitarBotonEliminar();
					console.log("listaFuenteDatos: " + $scope.listafuenteDatos);
				});
		};

		//GUARDAR FUENTE DE DATOS 
		$scope.guardarFuenteDatos = function() {
			console.log("Entro guardar datos");
			console.log ("idFuenteDatos:" +  $scope.idFuenteDatos);
			var fuenteDatosVO = {};
			
			if ($scope.idFuenteDatos != '') {
				fuenteDatosVO.idFuenteDatos = $scope.idFuenteDatos;
			} 
			
			
			else {
				fuenteDatosVO.idFuenteDatos = null;
			}
			
			console.log("guardar datos:" +fuenteDatosVO.idFuenteDatos );
			fuenteDatosVO.host = $scope.host;
			fuenteDatosVO.proveedor = $scope.proveedor;
			fuenteDatosVO.usuario = $scope.usuario;
			fuenteDatosVO.puerto = $scope.puerto;
			fuenteDatosVO.password = $scope.password;
			
			
			

			$http.post('./guardarFuenteDatos', fuenteDatosVO).success(function(resp) {
				$scope.fuenteDatosVO = {};
				
				if (resp != '') {
					$scope.addAlert('success', 'El registro se guardo de manera correcta.', 60000);
					
				} else {
					$scope.addAlert('danger', 'No se guardo el registro de manera correcta.');
				}
				
				
				$scope.obtenerFuenteDatos();
				$scope.limpiarFormulario();
				
				
			});
		};


		//FUNCION LIMPIAR 
		$scope.limpiarFormulario = function() {
			console.log("Entro limpiar datos");
			document.getElementById("miForm").reset();
			$scope.idFuenteDatos = "" ;
			$scope.enviaEventoBitacora(40, "Limpiar formulario", "Limpiar formulario");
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


		//FUNCION EDITAR FUENTE DE DATOS
		$scope.editarFuenteDatos = function(fuenteDatosVO) {
			$scope.idFuenteDatos = fuenteDatosVO.idFuenteDatos;
			$scope.host = fuenteDatosVO.host;
			$scope.proveedor = fuenteDatosVO.proveedor;
			$scope.usuario = fuenteDatosVO.usuario;
			$scope.puerto = fuenteDatosVO.puerto;
			$scope.password = fuenteDatosVO.password;
			console.log("editar : " + fuenteDatosVO.idFuenteDatos);
			
			$scope.obtenerFuenteDatos();
			
		};
		
	

		//FUNCION DEL MODAL DE ELIMINAR
		$scope.openModalEliminar = function(objetofuenteDatosVO) {
			console.log("obj: " + objetofuenteDatosVO.idFuenteDatos);
			var modalInstance = $uibModal.open({
				animation: true,
				templateUrl: 'modalEliminar.html',
				controller: 'ModalElminarCtrl',
				size: 100,
				resolve: {
					objetofuenteDatosVO: function() {
						return objetofuenteDatosVO;
					}
				}

			});
			modalInstance.result.then(function(info) {
				/** Esta funcion es ejecuta cuando se ejecuta la fuuncion $scope.ok() del modal ModalPropuestaCtrl*/

				$scope.obtenerFuenteDatos();

			}, function(info) {

				$scope.obtenerFuenteDatos();
				$log.info('se ejecuta cuando cancela');
			});
		};

		//FUNCION OBTENER ARCHIVOS 
		$scope.obtenerArchivos= function(){
				$http.post('./obtenerArchivoVOActivos').success(function(resp) {
					console.log(resp);
					if(resp!= null){
						$scope.listaArchivo =  resp;
						console.log($scope.listaArchivo);
					}
				});	
			};
			
		//FUNCION DESHABILITAR BOTON ELIMINAR 
			$scope.deshabilitarBotonEliminar = function() {
			$scope.listaArchivo = {};
			$scope.idFuenteDatosOrigen = $scope.listaArchivo.idFuenteDatosOrigen;
			console.log ("Entro deshabilitar" + $scope.listaArchivo );
			if ($scope.listaArchivo.idFuenteDatosOrigen == $scope.listafuenteDatos.idFuenteDatos) {
				console.log ("idFuenteDatosOrigen: " + $scope.listaArchivo.idFuenteDatosOrigen);
				console.log ("idFuenteDatos: " + $scope.listafuenteDatos.idFuenteDatos );
				$scope.habilitarBotonEliminar = false;
			}else{
				$scope.habilitarBotonEliminar = true;
			}
			if ($scope.listaArchivo.idFuenteDatosDestino == $scope.listafuenteDatos.idFuenteDatos) {
				console.log ("idFuenteDatosDestino: " + $scope.listaArchivo.idFuenteDatosDestino );
				console.log ("idFuenteDatos: " + $scope.listafuenteDatos.idFuenteDatosDestino );
				$scope.habilitarBotonEliminar = false;
			}else{
				$scope.habilitarBotonEliminar = true;
			}
			
		};	

		//Entro	
		console.log("entro js");
		$scope.obtenerFuenteDatos();
		$scope.obtenerArchivos();
		
		
		

	}]);


//CONTROLLER MODAL ELIMINAR 
App.controller(
	'ModalElminarCtrl', ['$scope', '$uibModalInstance', '$http', '$timeout', '$log', '$uibModal', 'blockUI', 'objetofuenteDatosVO','AccionesBotonesService',
	function($scope, $uibModalInstance, $http, $timeout, $log, $uibModal, $blockUI, objetofuenteDatosVO,AccionesBotonesService) {

		$scope.fuenteDatosVO = objetofuenteDatosVO;

		console.log("obj: " + $scope.fuenteDatosVO);

		//ELIMINAR FUENTE DE DATOS
		$scope.eliminarFuenteDatos = function() {
			$http.post('./eliminarFuenteDatos', $scope.fuenteDatosVO).success(function(resp) {
				console.log(resp);
				$uibModalInstance.close('OK');
			});

		$scope.enviaEventoBitacora(9,'fuente_datos','DELETE');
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
		 * Esta funcion es ejecuta cuando se presiona el boton cancelar del modal ModalPropuestaCtrl
		 */
		$scope.cancel = function() {
			$uibModalInstance.dismiss('cancel premio en ModalPropuestaCtrl');
		};



		$scope.open1 = function() {
			$scope.popup1.opened = true;
		};

		$scope.popup1 = {
			opened: false
		};
	}]);









