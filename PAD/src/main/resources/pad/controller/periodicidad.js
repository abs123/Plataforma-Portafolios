App	.controller(
		'PeriodicidadCtrl',['$scope','$timeout','$http','blockUI','$uibModal','$log',
			function($scope, $timeout, $http, $blockUI, $uibModal,$log) {
			$scope.lstPeriodicidad= [];
			$scope.alerts = [];
			$scope.periodicidadVO = {};
			$scope.idperiodicidad = "";
			$scope.periodicidad = "";
			$scope.valores = [{
			       "Codigo": 1,
			       "Nombre": "Lun"
			    }, {
			       "Codigo": 2,
			       "Nombre": "Mar"
			    }, {
			       "Codigo": 3,
			       "Nombre": "Mier"
			       
			    }, {
			       "Codigo": 4,
			       "Nombre": "Jue"
			    }, {
			       "Codigo": 5,
			       "Nombre": "Vie"
			    }, {
			       "Codigo": 6,
			       "Nombre": "Sab"
			    }, {
			       "Codigo": 7,
			       "Nombre": "Dom"
			    }, {
			       "Codigo": 8,
			       "Nombre": "Fin De Mes"
			      
			  }];
			
			//Titulo pagina
			$scope.setMenu = function() {
				document.getElementById("titulo_plataforma_teso").innerHTML = "<div style='float:left;'> Periodicidad </div>  <div class='collapsedash' data-toggle='collapse' data-target='#dashBoard' style='float:left;'> </div>";
			};
			
			$timeout($scope.setMenu, 0)		
			
			//FUNCION MSG 
			$scope.addAlert = function(type, msg, time) {
				$scope.alerts.push({type: type, msg: msg, time: time});
			};
			
			$scope.closeAlert = function(index) {
				$scope.alerts.splice(index, 1);
			};
			//OBTENER PERIODICIDAD
			$scope.obtenerPeriodicidad = function() {
				console.log("obtener lista de Periodicidad");
					$http.get('./obtenerPeriodicidad').success(
						function(resp) {
							$scope.lstPeriodicidad= resp;
							$scope.deshabilitarBotonEliminar();
							console.log($scope.lstPeriodicidad);
						});
				};
				
				//FUNCION DESHABILITAR BOTON ELIMINAR 
			$scope.deshabilitarBotonEliminar = function() {
			$scope.listaArchivo = {};
			$scope.idperiodicidad = $scope.listaArchivo.idperiodicidad;
			console.log ("Entro deshabilitar" + $scope.listaArchivo );
			if ($scope.listaArchivo.idPeriodicidad == $scope.lstPeriodicidad.idPeriodicidad) {
				console.log ("idPeriodicidad: " + $scope.listaArchivo.idPeriodicidad);
				console.log ("idPeriodicidad: " + $scope.lstPeriodicidad.idPeriodicidad );
				$scope.habilitarBotonEliminar = false;
			}else{
				$scope.habilitarBotonEliminar = true;
			}
			
			
		};	
		
			//ELIMINAR FUENTE DE DATOS
		$scope.eliminarPeriodicidad = function(periodicidadVO) {
			periodicidadVO=$scope.periodicidadVO;
			$http.post('./eliminarPeriodicidad', $scope.periodicidadVO).success(function(resp) {
				
				
			});


		};		
				
		//GUARDAR Peridiocidad
		$scope.guardarPeriodicidad = function() {
		
			var periodicidadVO = {};
			
				
		$scope.codeMaterie = "";
        if ($scope.valores.length){
            // seleccionas los checkboxes que se hayan marcado
            var materiesSeleccionadas = document.querySelectorAll("input[type=checkbox]:checked");
            // concatenamos los valores en la cadena
            for (var x = 0; x < materiesSeleccionadas.length; x++) {
              $scope.codeMaterie += materiesSeleccionadas[x].value + ";";
            }
            
            console.log($scope.codeMaterie);
        }
			
	
			
			periodicidadVO.periodicidad = $scope.periodicidad;
			periodicidadVO.valor = $scope.codeMaterie;
		//	periodicidadVO.direccion = $scope.Direccion;
		$http.post('./guardarPeriodicidad', periodicidadVO).success(function(resp) {
				$scope.guardar = resp;
				   console.log(resp);
				if (resp != '') {
					$scope.addAlert('success', 'El registro se guardo de manera correcta.', 60000);
				} else {
					$scope.addAlert('danger', 'No se guardo el registro, los dias seleccionado ya existen ');
				}

				$scope.obtenerPeriodicidad();
				
			});
		};
		
	
		
		
		//FUNCION DEL MODAL DE ELIMINAR
		$scope.openModalEliminarPeriodicidad = function(objetoperiodicidadVO) {
			console.log("entra al boton de abrir modal "+objetoperiodicidadVO.idPeriodicidad);
			var modalInstance = $uibModal.open({
				animation: true,
				templateUrl: 'modalEliminarPeriodo.html',
				controller: 'ModalEliminarCtrl',
				size: 100,
				resolve: {
					objetoperiodicidadVO: function() {
						return objetoperiodicidadVO;
					}
				}

			});
			modalInstance.result.then(function(info) {
				/** Esta funcion es ejecuta cuando se ejecuta la fuuncion $scope.ok() del modal ModalPropuestaCtrl*/

				$scope.obtenerPeriodicidad();

			}, function(info) {

				$scope.obtenerPeriodicidad();
				$log.info('se ejecuta cuando cancela');
			});
		};

			
				
			
			//FUNCION ASIGNAR TITULO A LA PAGINA  
			$scope.setMenu = function() {
				document.getElementById("titulo_plataforma_teso").innerHTML = "<div style='float:left;'> Montos manuales ingresos </div>  <div class='collapsedash' data-toggle='collapse' data-target='#dashBoard' style='float:left;'> </div>";
			};
		
			$scope.obtenerPeriodicidad();
			
		} ]);
		
		
		
		//CONTROLLER MODAL ELIMINAR 
App.controller(
	'ModalEliminarCtrl', ['$scope', '$uibModalInstance', '$http', '$timeout', '$log', '$uibModal', 'blockUI', 'objetoperiodicidadVO',
	function($scope, $uibModalInstance, $http, $timeout, $log, $uibModal, $blockUI, objetoperiodicidadVO) {

		$scope.periodicidadVO = objetoperiodicidadVO;

		console.log("** ControllerApp: " + $scope.periodicidadVO.idPeriodicidad);
		
		
		
		//ELIMINARProveedores
		$scope.eliminarPeriodicidad = function() {
			$http.post('./eliminarPeriodicidad',  $scope.periodicidadVO).success(function(resp) {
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
