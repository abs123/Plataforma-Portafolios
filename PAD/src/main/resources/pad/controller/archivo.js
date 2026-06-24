'use strict';

App.controller(
		'ArchivoCtrl',['$scope', '$uibModal', '$http', '$log', '$filter', '$location','$timeout','AccionesBotonesService',
		function($scope, $uibModal, $http, $log, $filter, $location ,$timeout,AccionesBotonesService ) {

			$scope.alerts = [];
			$scope.listaArchivo = [];
			
			//FUNCION MSG 
			$scope.addAlert = function(type, msg, time) {
				$scope.alerts.push({type: type, msg: msg, time: time});
			};
			
			$scope.closeAlert = function(index) {
				$scope.alerts.splice(index, 1);
			};
			
			//FUNCION ASIGNAR TITULO A LA PAGINA  
			$scope.setMenu = function() {
				document.getElementById("titulo_plataforma_teso").innerHTML = "<div style='float:left;'> Archivos</div>  <div class='collapsedash' data-toggle='collapse' data-target='#dashBoard' style='float:left;'> </div>";
			};
			$timeout($scope.setMenu, 0)
			
			$scope.archivoEditaroNuevo = function (archivoVO){
				console.log("archivoVO: "+archivoVO);
				sessionStorage.setItem('archivoVO', JSON.stringify(archivoVO));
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

			$scope.borradoLogicoArchivo = function (archivoVO){
				console.log(archivoVO.idArchivo);
				$http.post('./borradoLogicoArchivo', archivoVO.idArchivo).success(function(resp) {
					if(resp != ''){
						
						$scope.addAlert('success', 'El Registro se elimino de manera correcta.', 60000 );
						
					}else {
					$scope.addAlert('danger', 'No se elimino el registro de manera correcta.');
					}
					
					$scope.obtenerArchivos();
					$scope.enviaEventoBitacora (9, 'archivo', "UPDATE ACTIVO");
				});	
			};
			
			$scope.obtenerArchivos= function(){
				$http.post('./obtenerArchivoVOActivos').success(function(resp) {
					console.log(resp);
					if(resp!= null){
						$scope.listaArchivo =  resp;
						console.log($scope.listaArchivo);
					}
				});	
			};

			$scope.obtenerArchivos();
			
			
			//FUNCION DOBLE SCROLL
			$(function(){
			  $(".wrapper1").scroll(function(){
			    $(".wrapper2").scrollLeft($(".wrapper1").scrollLeft());
			  });
			  $(".wrapper2").scroll(function(){
			    $(".wrapper1").scrollLeft($(".wrapper2").scrollLeft());
			  });
			});
			
			
			
			
		} ]);