var App = angular.module('myApp', ['ngAnimate', 'ui.bootstrap', 'blockUI']);

App.controller(
	'CatalogoPaginaCtrl', ['$scope', '$timeout', '$http', 'blockUI', '$uibModal', '$log',
	function($scope, $timeout, $http, $blockUI, $uibModal, $log) {

		$scope.alerts = [];
		$scope.listaCatalogoPaginas = [];
		$scope.nombre = "";
		$scope.urlPantalla = "";
		$scope.usuario = "";
		$scope.idPantalla = "";
		$scope.modulo = "";


		//FUNCION MSG 
		$scope.addAlert = function(type, msg, time) {
			$scope.alerts.push({ type: type, msg: msg, time: time });
		};

		$scope.closeAlert = function(index) {
			$scope.alerts.splice(index, 1);
		};

		//FUNCION ASIGNAR TITULO A LA PAGINA  
		$scope.setMenu = function() {
				document.getElementById("titulo_plataforma_teso").innerHTML = "<div style='float:left;'> Catalogo de paginas de  bitacora </div>  <div class='collapsedash' data-toggle='collapse' data-target='#dashBoard' style='float:left;'> </div>";
			};
			
		


		//OBTENER FUENTE DE DATOS
		$scope.obtenerCatalogoPagina = function() {
			console.log("obtener lista de paginas");
			$http.get('./obtenerCatalogoPagina').success(
				function(resp) {
					$scope.listaCatalogoPaginas = resp;
					console.log( $scope.listaCatalogoPaginas);
				});
		};
		$scope.obtenerCatalogoPagina();


		//FUNCION LIMPIAR 
		$scope.limpiarFormulario = function() {
			console.log("Entro limpiar datos");
			document.getElementById("miForm").reset();
			$scope.idFuenteDatos = "" ;
		};
		
		$timeout($scope.setMenu, 0);
		

	}]);







