'use strict';

app.controller('EditarUsuarioController', ['$scope', 'RolService', 'MenuService', 'UsuarioService', '$http','$uibModal', '$timeout','$routeParams','$location',  
                                           function($scope, RolService, MenuService, UsuarioService, $http,$uibModal, $timeout,$routeParams,$location ) {
	
	var self = this;
	self.usuario={};
	self.usuarioTemp={};
	$scope.usuario={};
	$scope.alerts = [];
	$scope.alerts2 = [];
	$scope.roles=[];
	$scope.menuDTO=[];
	self.url = "editarUsuario.html"; 
	$scope.usuario.url = self.url;
	
	
	setTimeout(function(){ $("dir-pagination-controls").remove(); }, 300);
	
//	var Api = $resource('./getUsuario/');
//	Api.save({},self.usuarioTemp).$promise.then(function(data) {
//		return data.content;		
//	});
	
	$scope.actualizarUsuario2 = function() {
		self.usuarioTemp.usuario =  document.getElementsByName("username2")[0].value;
		$http({
			url : './editarUsuario2/',
			method : "POST",
			data : self.usuarioTemp.usuario,
			headers : {
				'Content-Type' : 'application/json'
			}
		}).success(function(data, status, headers, config) {

			console.log(data);
			$scope.usuario = data.content;
			

		}).error(function(data, status, headers, config) {

			console.log(data);

		});

	}
	
	//Se ejecuta despues de hacer render de DOM
//	$timeout($scope.actualizarProspecto(), 0);
	
	$scope.setMenu = function(){

	};
	
	$scope.setMenu();
	
	$scope.addAlert = function(type, msg, time) {
		$scope.alerts.push({type: type, msg: msg, time: time});
	};
	
	$scope.closeAlert = function(index) {
		$scope.alerts.splice(index, 1);
	};

	
	$scope.addAlert2 = function(type, msg, time) {
		$scope.alerts2.push({type: type, msg: msg, time: time});
	};
	
	$scope.closeAlert2 = function(index) {
		$scope.alerts2.splice(index, 1);
	};
	
	self.fetchAllRoles = function(){
		
		RolService.fetchAllRoles()
		.then(
				function(d) {
					//$scope.roles = d;
					$scope.usuario.roles = d;
					
					for(var i in $scope.usuario.roles){
						 var roles = $scope.usuario.roles[i];
						 if($scope.usuario.idRol === roles.idRol){
							 roles.seleccionado = true
						 }else{
							 roles.seleccionado = false;
						 }
						 
						 
					}

					
					$scope.getMenuByRol();
					 
					
				},
				function(errResponse){
					console.error('Error while fetching Currencies');
				}
		);
	};

	

	$scope.getMenuByRol = function(){
		
		self.rolesChecked = [];
		angular.forEach($scope.usuario.roles, function (rol) {
			if (rol.seleccionado == true){
				self.rolesChecked.push(rol);
			}
		});
//		
//		MenuService.getMenuByRol(self.rolesChecked)
//		.then(
//				function(d) {
//					$scope.menuDTO  = d;
//				},
//				function(errResponse){
//					$log.error('Error while fetching User');
//				}
//		);
	};
	

	$scope.actualizarUsuario = function(){
		
		self.rolesChecked = [];
		var rolSeleccionado = false;
		angular.forEach($scope.usuario.roles, function (rol) {
			if (rol.seleccionado == true){
				self.rolesChecked.push(rol);
				rolSeleccionado = true;
			}
		});
		
		
		
					

		
		if(rolSeleccionado){
			UsuarioService.actualizarUsuario($scope.usuario)
			.then(
					function(usuario) {
						
						if(usuario.idError == '0'){
							$scope.addAlert("success", " Se guardo el usuario " + usuario.nombre, 2000);
							window.location.href = "#usuario";
						}else{
							$scope.addAlert("danger", " Hubo un error al guardar el usuario " + usuario.descripcionError);
						}
						
					},
					function(errResponse){
						$log.error('Error while fetching User');
					}
			);
		}else{
			$scope.addAlert("danger", " Seleccione almenos un rol " );
		}
	};
	
	
	
	$scope.actualizarUsuario3 = function(){
		
		console.log($scope.usuario.roles)
		var rolSeleccionado = false;
		for(var i in $scope.usuario.roles){
			 var roles = $scope.usuario.roles[i];
			 if(roles.seleccionado === true  ){
				 self.rolesChecked.push(roles);
				 rolSeleccionado = true;
			 }
		}
		
		
		if(rolSeleccionado){
			UsuarioService.actualizarUsuario($scope.usuario)
			.then(
					function(usuario) {
						
						if(usuario.idError == '0'){
							$scope.addAlert("success", " Se guardo el usuario " + usuario.nombre, 2000);
							window.location.href = "#usuario";
						}else{
							$scope.addAlert("danger", " Hubo un error al guardar el usuario " + usuario.descripcionError);
						}
						
					},
					function(errResponse){
						$log.error('Error while fetching User');
					}
			);
		}else{
			$scope.addAlert("danger", " Seleccione almenos un rol " );
		}
		
		
		
	}

//	self.usuarioTemp = {};
	
	
	self.usuarioTemp.usuario =  document.getElementsByName("username2")[0].value;
	
	
	$scope.actualizarRol = function(rol){
		
		for(var i in $scope.usuario.roles){
			 var roles = $scope.usuario.roles[i];
			 if(roles.idRol !== rol  ){
				 roles.seleccionado = false;
			 }else{
				 roles.seleccionado = true;
			 }
			
			 
		}
		
		console.log(rol);
	}
	
	
	UsuarioService.fetchUsuario($routeParams.user_id)
	.then(
			function(usuario) {
				$scope.usuario = usuario;
				$scope.usuario.url =self.url;
				console.log($scope.usuario)
				if($scope.usuario.roles){
					console.log("tiene roles")
					
					self.fetchAllRoles();
					
				}
			},
			function(errResponse){
//				$log.error('Error while fetching User');
			}
	);

	$scope.cambiarPaasword = function(){
		
		UsuarioService.cambiarPaasword($scope.usuario)
		.then(
				function(usuario) {
					
					if(usuario.idError == '0'){
						$scope.usuario.password = '';
					    alert( " Se cambio la contraseña de manera correcta del usuario " + usuario.nombre);
					}else{
						alert( " Hubo un error al cambiar el contraseña, " + usuario.descripcionError);
					}
					
				},
				function(errResponse){
					$log.error('Error while fetching User');
				}
		);
	};
	
	$scope.desbloquePorIntentos = function(){
		
		UsuarioService.desbloquePorIntentos($scope.usuario)
		.then(
				function(usuario) {
					
					if(usuario.idError == '0'){
						alert( " Se desbloqueo por intentos de manera correcta del usuario " + usuario.nombre);
					}else{
						alert(" Hubo un error al desbloquear el usuario " + usuario.descripcionError);
					}
					
				},
				function(errResponse){
					$log.error('Error while fetching User');
				}
		);
	};
	
	$scope.activarUsuario = function(){
		
		UsuarioService.activarUsuario($scope.usuario)
		.then(
				function(usuario) {
					
					if(usuario.idError == '0'){
						$scope.usuario.status = 1;
						alert( " Se activo de manera correcta el usuario " + usuario.nombre);
						location.reload();
					}else{
						alert(" Hubo un error al activar el usuario " + usuario.descripcionError);
					}
					
				},
				function(errResponse){
					$log.error('Error while fetching User');
				}
		);
	};
	
	$scope.desactivarUsuario = function(){
		
		UsuarioService.desactivarUsuario($scope.usuario)
		.then(
				function(usuario) {
					
					if(usuario.idError == '0'){
						$scope.usuario.status = 0;
						alert( " Se desactivo de manera correcta del usuario " + usuario.nombre);
						location.reload();
					}else{
						alert( " Hubo un error al desactivar el usuario " + usuario.descripcionError);
					}
					
				},
				function(errResponse){
					$log.error('Error while fetching User');
				}
		);
	};
	
	$scope.generarNuevoPassword = function(){
		if($scope.usuario.correo ===""){
			alert("Escriba un correo electronico valido.");
			return;
		}
		UsuarioService.generarNuevoPassword($scope.usuario)
		.then(
				function(usuario) {
					
					if(usuario.idError == '0'){
						//$scope.addAlert2("success", " Se genero una nueva contraseña para el usuario " + usuario.nombre, 2000);
						alert(" Se genero una nueva contraseña para el usuario : "+usuario.nombre)
					}else{
						//$scope.addAlert2("danger", " Hubo un error al generar la contraseña para el usuario, " + usuario.descripcionError);
						alert(" Hubo un error al generar la contraseña para el usuario : \""+usuario.descripcionError+"\"")
					}
					
				},
				function(errResponse){
					$log.error('Error while fetching User');
				}
		);
	};

	
	$scope.cancelar = function(){
		 window.history.back();
		
	}
	

	/*
	 * Esta funcion es llamada cuando se presiona el boton ok del modal ModalConfirmarCtrl, ya que es llamada
	 * desde el then cuando se presiona el boton aceptar de ModalConfirmarCtrl
	 */
	$scope.ok = function (opcion) {
		switch(opcion){
		case 1:
		    $scope.generarNuevoPassword();
		    break;
		case 2:
		    $scope.desactivarUsuario();
		    break;
		case 3:
		    $scope.activarUsuario();
		    break;
		case 4:
		    $scope.desbloquePorIntentos();
		    break;
		case 5:
		    $scope.cambiarPaasword();
		    break;
		    
			default:
				console.log("Sorry, we are out of " + opcion + ".");
		}
//		$uibModal.close();
	};

	 /* 
	  * Esta funcion es ejecuta cuando se presiona el boton cancelar del modal ModalCuponCtrl
	  */
	$scope.cancel = function () {
//		$uibModal.dismiss('cancel cupon en ModalCuponCtrl');
	};
	
	$scope.openModalConfirmar = function (size, mensaje, opcion) {
		var modalInstance = $uibModal.open({
			animation: true,
			templateUrl: 'modalConfirmar.html',
			controller: 'ModalConfirmarCtrl',
			size: size,
		    resolve: {
			    fecha: function () {
		          return $scope.fecha;
		        },
			    mensaje: function () {
			          return mensaje;
			        },
			    opcion: function () {
			          return opcion;
			        }
		      }
		});

		modalInstance.result.then(function (info) {
			/*
			 * Esta funcion es ejecuta cuando se ejecuta la funcion $scope.ok() del modal ModalConfirmarCtrl
			 * Al ejecutar esta funcion le estamos diciendo que cierre el modal abierto
			 */
			$scope.ok(info);
		}, function (info) {
			/*
			 * Esta funcion es ejecuta cuando se ejecuta la funcion $scope.cancel() del modal ModalConfirmarCtrl
			 */
		});
	};
}]);

app.controller('ModalConfirmarCtrl',['$scope', '$uibModalInstance', 'mensaje', 'opcion', 
                                     function ($scope, $uibModalInstance, mensaje, opcion) {
	/*
	 * Esta funcion es ejecuta cuando se presiona el boton aceptar del modal ModalConfirmarCtrl
	 */
	$scope.mensaje = mensaje;
	$scope.ok = function () {
		$uibModalInstance.close(opcion);
	};

	/*
	 * Esta funcion es ejecuta cuando se presiona el boton cancelar del modal ModalConfirmarCtrl
	 */
	$scope.cancel = function () {
		$uibModalInstance.dismiss('cancel confirmacion en ModalConfirmarCtrl');
	};
	
}]);
