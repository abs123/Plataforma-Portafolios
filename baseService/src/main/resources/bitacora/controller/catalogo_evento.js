var App = angular.module('myApp', ['ngAnimate', 'ui.bootstrap', 'blockUI']);

App.controller(
	'CatalogoEventoCtrl', ['$scope', '$timeout', '$http', 'blockUI', '$uibModal', '$log',
	function($scope, $timeout, $http, $blockUI, $uibModal, $log) {

		$scope.alerts = [];
		$scope.listaCatalogoEvento = [];
		$scope.catalogoEventoVO = {};
		$scope.idEvento = "";
		$scope.nombre = "";
		$scope.descripcion = "";
		$scope.usuario = "";
		$scope.codigo = "";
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
				document.getElementById("titulo_plataforma_teso").innerHTML = "<div style='float:left;'> Catalogo de eventos bitacora </div>  <div class='collapsedash' data-toggle='collapse' data-target='#dashBoard' style='float:left;'> </div>";
			};
			
		


		//OBTENER FUENTE DE DATOS
		$scope.obtenerCatalogoEvento = function() {
			console.log("obtener lista de fuente de datos");
			$http.get('./obtenerCatalogoEvento').success(
				function(resp) {
					$scope.listaCatalogoEvento = resp;
					//$scope.deshabilitarBotonEliminar();
					console.log("listaCatalogoEvento: " + $scope.listaCatalogoEvento);
				});
		};
		$scope.obtenerCatalogoEvento();

		//GUARDAR FUENTE DE DATOS 
		$scope.guardarCatalogoEventos = function() {
			console.log("Entro guardar datos" );
			var catalogoEventoVO = {};
			
			if ($scope.idEvento != '') {
				catalogoEventoVO.idEvento = $scope.idEvento;
			}else {
				catalogoEventoVO.idEvento = null;
			}
			
			console.log("guardar datos:" +catalogoEventoVO.idEvento );
			catalogoEventoVO.nombre = $scope.nombre;
			catalogoEventoVO.descripcion = $scope.descripcion;
			catalogoEventoVO.codigo = $scope.codigo;
			catalogoEventoVO.activo = $scope.activo;
			catalogoEventoVO.usuario = $scope.usuario;

			$http.post('./guardarCatalogoEvento', catalogoEventoVO).success(function(resp) {
				$scope.catalogoEventoVO = {};
				
				if (resp != '') {
					$scope.addAlert('success', 'El registro se guardo de manera correcta.', 60000);
					
				} else {
					$scope.addAlert('danger', 'No se guardo el registro de manera correcta.');
				}
				
				
				$scope.obtenerCatalogoEvento();
				$scope.limpiarFormulario();
				
				
			});
		};


		//FUNCION LIMPIAR 
		$scope.limpiarFormulario = function() {
			console.log("Entro limpiar datos");
			document.getElementById("miForm").reset();
			$scope.idFuenteDatos = "" ;
		};


		//FUNCION EDITAR FUENTE DE DATOS
		$scope.editarFuenteDatos = function(catalogoEventoVO) {
			$scope.idEvento = catalogoEventoVO.idEvento;
			$scope.nombre = catalogoEventoVO.nombre;
			$scope.descripcion = catalogoEventoVO.descripcion;
			$scope.usuario = catalogoEventoVO.usuario;
			$scope.codigoTransaccion = catalogoEventoVO.codigoTransaccion;
			$scope.password = catalogoEventoVO.password;
			
			$scope.idEvento = "";
		$scope.nombre = "";
		$scope.descripcion = "";
		$scope.usuario = "";
		$scope.codigoTransaccion = "";
			console.log("editar : " + catalogoEventoVO.idEvento);
			
			$scope.obtenerCatalogoEvento();
			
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


		
		$timeout($scope.setMenu, 0);
		

	}]);


//CONTROLLER MODAL ELIMINAR 
App.controller(
	'ModalElminarCtrl', ['$scope', '$uibModalInstance', '$http', '$timeout', '$log', '$uibModal', 'blockUI', 'objetofuenteDatosVO',
	function($scope, $uibModalInstance, $http, $timeout, $log, $uibModal, $blockUI, objetofuenteDatosVO) {

		$scope.fuenteDatosVO = objetofuenteDatosVO;

		console.log("obj: " + $scope.fuenteDatosVO);

		//ELIMINAR FUENTE DE DATOS
		$scope.eliminarFuenteDatos = function() {
			$http.post('./eliminarFuenteDatos', $scope.fuenteDatosVO).success(function(resp) {
				console.log(resp);
				$uibModalInstance.close('OK');
			});


		};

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









