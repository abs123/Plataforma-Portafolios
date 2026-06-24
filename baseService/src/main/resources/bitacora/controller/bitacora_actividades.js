'use strict';

App.controller(
	'BitacoraActividadesCtrl', ['$scope', '$timeout', '$http', 'blockUI', '$uibModal', '$log','FechaService', '$filter','$location',  
	function ($scope, $timeout, $http, $blockUI, $uibModal, $log,FechaService, $filter, $location ) {
	
	$scope.pageIdentifier = 'reportepreciostitulos';
	
	$scope.totalItems = 10;
	$scope.currentPage = 1;
	$scope.maxSize = 10;
	$scope.itemsPerPage = 20;
	$scope.filteredEvents = [];
	$scope.alerts = [];
	$scope.daysBack = 10;
	$scope.fechaSistema 
	
	$scope.checkedList = false;
	
	$scope.popdate = {};
	$scope.params = {};
	$scope.storedparams = {};
	
	$scope.sortKey = 'id';
	$scope.reverse = true;
	
	$scope.setMenu = function(){
		document.getElementById('titulo_plataforma_teso').innerHTML = 'Bitacora de actividades';
	};
	

	
	$scope.itemsQty = [5, 10, 15, 20, 25, 30, 35, 40, 50, 70, 100];
		
	$scope.options = [
	                  {
	                    name: '10',
	                    value: '10'
	                  }, 
	                  {
	                    name: '20',
	                    value: '20'
	                  }
	              ];
	

	$scope.fillFirstUndefined = function(aggs){
		for (var key in aggs) {
			aggs[key].unshift(undefined);
		}
	}
	

	
	$scope.resetParams = function(){
		
		$scope.params = {
				pagenum: $scope.currentPage,
				itemsperpage: $scope.itemsPerPage,
				orderby: 'id',
				ascdesc: 'asc'
		};
		
		$scope.storedparams = {};
		$scope.initDates($scope.fecha);


	}
	
	$scope.initDates = function(fecha){
		$scope.fechaSistema = fecha;
		$scope.params.dfechaFin = moment(fecha).toDate();
		$scope.params.dfechaIni = moment(fecha).subtract(30, 'days').toDate();

	};
	

	$scope.pageChanged = function() {
		$scope.params.pagenum = $scope.currentPage;
		$scope.checkedList = false;
		$scope.obtenerGenericList();	
	};
	
	$scope.itemsPerPageChanged = function() {
		$scope.params.pagenum = 1;
		$scope.currentPage = 1;
		$scope.checkedList = false;
		$scope.storeFilters();
		$scope.obtenerGenericList();	
	};
	
	$scope.sort = function( keyname ){
		$scope.sortKey = keyname;
		$scope.currentPage = 1;
		$scope.reverse = !$scope.reverse;
		$scope.params.orderby = keyname;
		$scope.params.ascdesc = $scope.reverse ? 'desc' : 'asc';
		$scope.checkedList = false;
		$scope.obtenerGenericList();
	}
	
	$scope.filterList = function() {
		$scope.params.pagenum = 1;
		$scope.currentPage = 1;
		$scope.checkedList = false;
		$scope.storeFilters();
		$scope.obtenerGenericList();
	};
	
	$scope.storeFilters = function() {
		if(typeof(Storage)) {
			for(var key in $scope.params){
				if($scope.params[key] instanceof Date){
					$scope.storedparams[key] = moment($scope.params[key]).format('YYYY-MM-DDTHH:mm:ss');
				}else{
					$scope.storedparams[key] = $scope.params[key];
				}
			}
			sessionStorage.setItem($scope.pageIdentifier, JSON.stringify($scope.storedparams));
		}
	}
	
	$scope.loadStoredFilters = function() {
		if(typeof(Storage)) {
			if(sessionStorage.getItem($scope.pageIdentifier)){
				$scope.storedparams = JSON.parse(sessionStorage.getItem($scope.pageIdentifier));

				for(var key in $scope.storedparams){
					var pattern = /\d{4}-\d{2}-\d{2}T\d{2}:\d{2}:\d{2}/g;
					if( pattern.test($scope.storedparams[key]) ){
						$scope.params[key] = moment($scope.storedparams[key], 'YYYY-MM-DDTHH:mm:ss').toDate();
					}else{
						$scope.params[key] = $scope.storedparams[key];
					}
				}
				
				$scope.params.pagenum = $scope.currentPage;
				$scope.params.orderby = 'id';
				$scope.params.ascdesc = 'asc';
			}
		}
	}
	
	$scope.clearStoredFilters = function() {
		if(typeof(Storage)) {
			sessionStorage.removeItem($scope.pageIdentifier);
		}
	}
	
	$scope.verifySelected = function(){
		for(var x=0; x<$scope.list.length; x++){
			if($scope.list[x].chk == true){
				return true;
			}
		}
		return false;
	}
	
	$scope.clearFilters = function(){
		$scope.sortKey = 'id';
		$scope.reverse = false;
		$scope.currentPage = 1;
		$scope.resetParams();
		$scope.checkedList = false;
		$scope.clearStoredFilters();
		$scope.obtenerGenericList();
	};
	
	$scope.refreshFilters = function(){
		$scope.loadStoredFilters();
		$scope.obtenerGenericList();
	};

	$scope.openDatePicker = function(popDateItem){
		$scope.popdate[popDateItem] = true;
	};
	
	$scope.changeCheckedList = function(key){
		for(var x=0; x<$scope.list.length; x++){
			$scope.list[x][key] = $scope.checkedList;
		}
	};
	
	$scope.serialize = function(obj){
		var str = '';
		for( var name in obj ) {
			if(obj[name] instanceof Date){
				str += (name + '=' + obj[name].toJSON() + '&');
			}else{
		    	str += (name + '=' + obj[name] + '&');
			}
		}
		str = str.slice(0,-1);
		return str
	}
	
	$scope.addAlert = function(type, msg, time) {
		$scope.alerts.push({type: type, msg: msg, time: time});
	};

	$scope.closeAlert = function(index) {
		$scope.alerts.splice(index, 1);
	};
	
	
	//Codes particulares
	
	
	$scope.exportar = function() {
		console.log($scope.params); 
		$http.post('extraerListaBitacoraActividades', $scope.params).success( function(resp) {
			$scope.listExport = resp.list;
			console.log($scope.listExport); 
			var template = '<meta http-equiv="content-type" content="application/vnd.ms-excel; charset=UTF-8">' + document.getElementById('divTableBitacoraActividades').innerHTML;
			var blob = new Blob([template], {
			type: "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet;charset=utf-8"});

			saveAs(blob, "BitacoraActividades"+"_"+ $filter('date')(new Date(), 'yyyy-MM-dd') + ".xls");

			
		});
	}
	
	$scope.obtenerFechaSistema = function() {
				console.log("busca fecha "); 
				$http.post('getFechaSistema').success( function(resp) {	
					$scope.fechaSistema= resp
					console.log(resp + ", date:" + $scope.fechaSistema); 
					$scope.resetParams();
					$scope.obtenerGenericList(); 
					
				});	
			}
	
	$scope.dateOptions = {
		showWeeks : false
	};
	
	$scope.obtenerGenericList = function() {
		console.log($scope.params); 
		$http.post('obtenerListaBitacoraActividades', $scope.params).success( function(resp) {
			$scope.list = resp.list;
			console.log($scope.list);
			$scope.totalItems = resp.totalItems;
			$scope.sums = resp.sums;
			$scope.agg = resp.agg;
			console.log($scope.agg);
			$scope.fillFirstUndefined($scope.agg);
		});
	}
	
	//Modal ver log 
		$scope.openModalVerDetalle = function(resp) {
			console.log('entra obtener lista de logs' + resp.idBitacora);

				console.log(resp);

				if (resp != null) {
					
					let detalleBitacora = resp.detalleBitacoraAtividadVO; 
					
					console.log(detalleBitacora.estadoAnterior);
					let myMap = new Map(Object.entries(detalleBitacora.estadoAnterior));
					console.log(myMap);
					
					var modalInstance = $uibModal.open({
					animation: true,
					templateUrl: 'modalVerDetalle.html',
					controller: 'ModalVerDetalleCtrl',
					size: 100,
					resolve: {
							detalleBitacora: function() {
							
							return detalleBitacora;
								}
						}
					});
					
					
					modalInstance.result.then(function(info) {
						if (info){
							/** Esta funcion es ejecuta cuando se ejecuta la fuuncion $scope.ok() del modal ModalPropuestaCtrl*/
							$scope.verLog();
						}
						
					}, function(info) {
		
						$log.info('se ejecuta cuando cancela');
					});
				} 

		};
		
		$scope.openModalVerQuery = function(detalleBitacoraAtividadVO) {
			console.log('entra modal query' + detalleBitacoraAtividadVO  );

			let detalleBitacora = detalleBitacoraAtividadVO
			
			console.log(detalleBitacora);
			
			var modalInstance = $uibModal.open({
			animation: true,
			templateUrl: 'modalVerQuery.html',
			controller: 'ModalVerQueryCtrl',
			size: 100,
			resolve: {
					detalleBitacora: function() {
					
					return detalleBitacora;
						}
				}
			});
		};

	//Se ejecuta despues de hacer render de DOM
	$timeout($scope.obtenerFechaSistema, 0);
	$timeout($scope.setMenu, 0);
	
}]);

// Ctrl ver log 
App.controller(
	'ModalVerDetalleCtrl', ['$scope', '$uibModalInstance', '$http', '$timeout', '$log', '$uibModal', 'blockUI','detalleBitacora',
	function($scope, $uibModalInstance, $http, $timeout, $log, $uibModal, $blockUI,detalleBitacora ) {
	
	
	$scope.detalleBitacora = detalleBitacora;
	console.log($scope.detalleBitacora);
	
	$scope.convertirStringMap = function(cadenaStr){
		let jsonObject = JSON.parse(cadenaStr);
		let jsonMap = new Map();
		for (let key in jsonObject) {
	    	jsonMap.set(key, jsonObject[key]);
		}
		return jsonMap;
	}
	let jsonMapAntes =  $scope.convertirStringMap($scope.detalleBitacora.estadoAnterior); 
	console.log(jsonMapAntes);
	let jsonMapDespues =  $scope.convertirStringMap($scope.detalleBitacora.estadoPosterior); 
	console.log(jsonMapDespues);
	
	$scope.bitacora =[];
	//json origen destino, usado en updates
	jsonMapAntes.forEach((valueAntes, keyAntes) => {
    	console.log(keyAntes +":"+valueAntes);
    	jsonMapDespues.forEach((valueDespues , keyDespues) => {
    		console.log(keyDespues +":"+ valueDespues);
    		if(keyAntes===keyDespues){
				console.log("key: " + keyAntes+ "  ,valorAntes:" + valueAntes +" , valorDespues:"+ valueDespues);
				//se encuentran los valores en los dos mapas
				if(valueAntes!==valueDespues){
				//se encuentran los valores en los dos mapas
					$scope.bitacora.push({campo : keyAntes, estadoAnterior:valueAntes , estadoPosterior: valueDespues });
				}	
			}
		});
	});
	console.log($scope.bitacora);
	
	
		$scope.finAllOrdenes = function (){
			$uibModalInstance.close(true);
		}
		

		/*
		 * Esta funcion es ejecuta cuando se presiona el boton cancelar del modal ModalPropuestaCtrl
		 */
		$scope.cancel = function() {
			$uibModalInstance.dismiss(false);
		};

		$scope.open1 = function() {
			$scope.popup1.opened = true;
		};

		$scope.popup1 = {
			opened: false
		};
	}]);

// Ctrl ver query
App.controller(
	'ModalVerQueryCtrl', ['$scope', '$uibModalInstance', '$http', '$timeout', '$log', '$uibModal', 'blockUI','detalleBitacora',
	function($scope, $uibModalInstance, $http, $timeout, $log, $uibModal, $blockUI,detalleBitacora ) {
	
	
	$scope.detalleBitacora = detalleBitacora;
	console.log($scope.detalleBitacora);
	
		$scope.finAllOrdenes = function (){
			$uibModalInstance.close(true);
		}
		

		/*
		 * Esta funcion es ejecuta cuando se presiona el boton cancelar del modal ModalPropuestaCtrl
		 */
		$scope.cancel = function() {
			$uibModalInstance.dismiss(false);
		};

		$scope.open1 = function() {
			$scope.popup1.opened = true;
		};

		$scope.popup1 = {
			opened: false
		};
	}]);


