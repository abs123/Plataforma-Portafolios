App.controller(
	'ProveedoresCtrl', ['$scope', '$timeout', '$http', 'blockUI', '$uibModal', '$log','AccionesBotonesService',
	function($scope, $timeout, $http, $blockUI, $uibModal, $log,AccionesBotonesService) {

		$scope.alerts = [];
		$scope.listaProveedores= [];
		$scope.ProveedoresVO = {};
		$scope.idproveedor = "";
		$scope.nombre = "";
		$scope.corereo = "";
		$scope.telefono = "";
		$scope.direccion = "";
		$scope.txtBotton = 'Guardar';



		//FUNCION MSG 
		$scope.addAlert = function(type, msg, time) {
			$scope.alerts.push({ type: type, msg: msg, time: time });
		};

		$scope.closeAlert = function(index) {
			$scope.alerts.splice(index, 1);
		};

		//FUNCION ASIGNAR TITULO A LA PAGINA  
		$scope.setMenu = function() {
				document.getElementById("titulo_plataforma_teso").innerHTML = "<div style='float:left;'> Proveedores </div>  <div class='collapsedash' data-toggle='collapse' data-target='#dashBoard' style='float:left;'> </div>";
		};
			
		$timeout($scope.setMenu, 0)	

		//OBTENER provedores
		$scope.obtenerProveedores= function() {
			console.log("obtener lista de fuente de datos");
			$http.get('./obtenerProveedores').success(
				function(resp) {
					$scope.listaProveedores = resp;
					console.log("listaProveedores: " + $scope.listaProveedores);
				});
		};

		//GUARDAR Provedores
		$scope.guardarProveedores = function() {
		
			var proveedoresVO = {};
				console.log($scope.idproveedor);
			
			if ($scope.idproveedor != '') {
				proveedoresVO.idproveedor = $scope.idproveedor;
			} else {
				proveedoresVO.idproveedor = 0;
			}
			proveedoresVO.nombre = $scope.Nombre;
			proveedoresVO.correo = $scope.Correo;
			proveedoresVO.telefono = $scope.Telefono;
			proveedoresVO.direccion = $scope.Direccion;
		$http.post('./guardarProveedores', proveedoresVO).success(function(resp) {
				$scope.guardar = resp;

				if (resp != '') {
					$scope.addAlert('success', 'El registro se guardo de manera correcta.', 60000);
				} else {
					$scope.addAlert('danger', 'No se guardo el registro de manera correcta.');
				}

				$scope.obtenerProveedores();
				$scope.limpiarFormulario();
			});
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


		

		//FUNCION LIMPIAR 
		$scope.limpiarFormulario = function() {
			console.log("Entro limpiar datos");
			document.getElementById("miForm").reset();
			$scope.enviaEventoBitacora(40,'Limpiar formulario','Limpiar formulario');
		};


			//FUNCION EDITAR FUENTE DE DATOS
		$scope.editarProveedores = function(proveedoresVO) {
			$scope.idproveedor = proveedoresVO.idproveedor;
			$scope.Nombre = proveedoresVO.nombre;
			$scope.Correo = proveedoresVO.correo;
			$scope.Telefono = proveedoresVO.telefono;
			$scope.Direccion = proveedoresVO.direccion;
			
		
			console.log("editar : " + $scope.idproveedor );


		};
		
				//FUNCION DEL MODAL DE ELIMINAR
		$scope.openmodalEliminarProveedores = function(objproveedoresVO) {
			console.log("obj: entro");
			var modalInstance = $uibModal.open({
				animation: true,
				templateUrl: 'modalEliminarProveedores.html',
				controller: 'ModalElminarCtrl',
				size: 100,
				resolve: {
					objproveedoresVO: function() {
						return objproveedoresVO;
					}
				}

			});
			modalInstance.result.then(function(info) {
				/** Esta funcion es ejecuta cuando se ejecuta la fuuncion $scope.ok() del modal ModalPropuestaCtrl*/

				$scope.obtenerProveedores();

			}, function(info) {

				$scope.obtenerProveedores();
				$log.info('se ejecuta cuando cancela');
			});
		};
		
		//Entro	
		console.log("entro js");
		$scope.obtenerProveedores();

	}]);
	
	
	
//CONTROLLER MODAL ELIMINAR 
App.controller(
	'ModalElminarCtrl', ['$scope', '$uibModalInstance', '$http', '$timeout', '$log', '$uibModal', 'blockUI', 'objproveedoresVO',
	function($scope, $uibModalInstance, $http, $timeout, $log, $uibModal, $blockUI, objproveedoresVO) {

		$scope.proveedoresVO = objproveedoresVO;

		console.log("obj entro a  controller de borrar: ");

		//ELIMINARProveedores
		$scope.eliminarProveedores = function() {
			$http.post('./eliminarProveedores', $scope.proveedoresVO).success(function(resp) {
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










	
	


	
	
	
	
	
	
	
	
	