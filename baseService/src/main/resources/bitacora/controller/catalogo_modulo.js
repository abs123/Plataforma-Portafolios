var App = angular.module('myApp', ['ngAnimate', 'ui.bootstrap', 'blockUI']);

App.controller(
	'CatalogoModuloCtrl', ['$scope', '$timeout', '$http', 'blockUI', '$uibModal', '$log',
	function($scope, $timeout, $http, $blockUI, $uibModal, $log) {

		$scope.alerts = [];
		$scope.listaCatalogoModulo = [];
		$scope.idModulo = "";
		$scope.nombre = "";
		$scope.modulo = "";
		$scope.usuario = "";
		$scope.idModulo = "";


		//FUNCION MSG 
		$scope.addAlert = function(type, msg, time) {
			$scope.alerts.push({ type: type, msg: msg, time: time });
		};

		$scope.closeAlert = function(index) {
			$scope.alerts.splice(index, 1);
		};

		//FUNCION ASIGNAR TITULO A LA PAGINA  
		$scope.setMenu = function() {
				document.getElementById("titulo_plataforma_teso").innerHTML = "<div style='float:left;'> Catalogo de modulos de bitacora </div>  <div class='collapsedash' data-toggle='collapse' data-target='#dashBoard' style='float:left;'> </div>";
			};
			
		


		//OBTENER FUENTE DE DATOS
		$scope.obtenerCatalogoModulo = function() {
			console.log("obtener lista de modulos");
			$http.get('./obtenerCatalogoModulo').success(
				function(resp) {
					$scope.listaCatalogoModulo = resp;
					console.log($scope.listaCatalogoModulo);
				});
		};
		$scope.obtenerCatalogoModulo();


		//FUNCION LIMPIAR 
		$scope.limpiarFormulario = function() {
			console.log("Entro limpiar datos");
			document.getElementById("miForm").reset();
			$scope.idFuenteDatos = "" ;
		};
		
		$timeout($scope.setMenu, 0);
		

	}]);




