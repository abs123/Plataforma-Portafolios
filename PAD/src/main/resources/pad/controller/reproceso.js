var App = angular.module('myApp', ['ngAnimate', 'ui.bootstrap', 'blockUI']);

App.controller(
	'ReprocesoCtrl', ['$scope', '$timeout', '$http', 'blockUI', '$uibModal', '$log','$filter','AccionesBotonesService',
	function($scope, $timeout, $http, $blockUI, $uibModal, $log,$filter,AccionesBotonesService) {
		
		$scope.fecha = '';
		$scope.fecha = new Date();
		$scope.pageIdentifier = 'propuesta';
		
		$scope.itemsPerPage = 10;
		$scope.currentPage = 1;
		$scope.totalItems = 0;
		$scope.itemsQty = [5, 10, 15, 20, 25, 30, 35, 40, 50, 70, 100];
		$scope.mostrartabla = false ;
		
		//FUNCION ASIGNAR TITULO A LA PAGINA  
		$scope.setMenu = function() {
				document.getElementById("titulo_plataforma_teso").innerHTML = "<div style='float:left;'> Reprocesar por Fecha </div>  <div class='collapsedash' data-toggle='collapse' data-target='#dashBoard' style='float:left;'> </div>";
			};
			
		$timeout($scope.setMenu, 0)
		
		
		$scope.alerts = [];

		//FUNCION ALERTAS
		$scope.addAlert = function(type, msg, time) {
			$scope.alerts.push({ type: type, msg: msg, time: time });
		};

		$scope.closeAlert = function(index) {
			$scope.alerts.splice(index, 1);
		};
		
	
		
		//DATE PICKER
		$scope.today = function() {
			$scope.fecha = new Date();
		};

		$scope.clear = function() {
			$scope.fecha = null;
		};

		$scope.inlineOptions = {
			customClass: getDayClass,
			minDate: new Date(),
			showWeeks: true
		};

		$scope.dateOptions = {
			dateDisabled: disabled,
			formatYear: 'yy',
			maxDate: new Date(2020, 5, 22),
			minDate: new Date(),
			startingDay: 1
		};

		// Disable weekend selection
		function disabled(data) {
			var date = data.date,
				mode = data.mode;
			return mode === 'day' && (date.getDay() === 0 || date.getDay() === 6);
		}

		$scope.toggleMin = function() {
			$scope.inlineOptions.minDate = $scope.inlineOptions.minDate ? null : new Date();
			$scope.dateOptions.minDate = $scope.inlineOptions.minDate;
		};

		$scope.toggleMin();

		$scope.open1 = function() {
			$scope.popup1.opened = true;
		};

		$scope.setDate = function(year, month, day) {
			$scope.fecha = new Date(year, month, day);
		};

		$scope.popup1 = {
			opened: false
		};
		
		function getDayClass(data) {
		var date = data.date,
		mode = data.mode;
		if (mode === 'day') {
			var dayToCheck = new Date(date).setHours(0,0,0,0);

			for (var i = 0; i < $scope.events.length; i++) {
				var currentDay = new Date($scope.events[i].date).setHours(0,0,0,0);

				if (dayToCheck === currentDay) {
					return $scope.events[i].status;
				}
			}
		}

		return '';
	}

		//OBTENER FECHA SISTEMA			
		$scope.obtenerFechaSistema = function() {
			FechaService.getFechaSistema()
				.then(
					function(d) {
						$scope.fecha = d;
					},
					function(errResponse) {
						console.error('Error while fetching getFechaSistema');
					}
				);
		};
			

		//OBTENER LISTA BITACORA

		$scope.reprocesar = function() {
			$scope.mostrartabla = false ;
			$http.post('./reprocesaTodoDeFecha',  $scope.fecha).success(function(resp) {
				$scope.listaReproceso = resp;
				$scope.mostrartabla = true ;
				console.log("listaReproceso: " + $scope.listaReproceso);
				
				    $scope.enviaEventoBitacora(44,'Procesar','Reproceso de fechas');

			});
		};
		
		//FUNCION PARA ACCION DE BOTONES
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
		
		
		
	}]);