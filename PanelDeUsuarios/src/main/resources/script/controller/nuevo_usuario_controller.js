'use strict';

app.controller('NuevoUsuarioController', ['$scope', 'RolService', 'MenuService', 'UsuarioService', function($scope, RolService, MenuService, UsuarioService) {
	var self = this;
	self.usuario={usuario:'',nombre:'',correo:'',generarPassword:false,password:'',url:'nuevoUsuario.html'};
	$scope.alerts = [];
	$scope.roles=[];
	$scope.menuDTO=[];
	
	setTimeout(function(){ $("dir-pagination-controls").remove(); }, 300);
	
	$scope.setMenu = function(){
		console.log('set titulo');
		//document.getElementById('titulo_pase').innerHTML = 'Nuevo Usuario';
	};
	
	$scope.setMenu();
	
	$scope.addAlert = function(type, msg, time) {
		$scope.alerts.push({type: type, msg: msg, time: time});
	};
	
	$scope.closeAlert = function(index) {
		$scope.alerts.splice(index, 1);
	};

	self.fetchAllRoles = function(){
		RolService.fetchAllRoles()
		.then(
				function(d) {
					$scope.roles = d;
					
					for(var i in $scope.roles){
						 var roles = $scope.roles[i];
						
							 roles.seleccionado = false;
						 
						 
						 
					}
					
					
				},
				function(errResponse){
					console.error('Error while fetching Currencies');
				}
		);
	};

	self.fetchAllRoles();

	$scope.getMenuByRol = function(){
		console.log('getMenuByRol');
		
		self.rolesChecked = [];
		angular.forEach($scope.roles, function (rol) {
			if (rol.seleccionado == true){
				self.rolesChecked.push(rol);
			}
		});
		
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
	
	$scope.getRoles = function(){
		$scope.getMenuByRol();
	};
	
	
	$scope.actualizarRol = function(rol){
		
		for(var i in $scope.roles ){
			 var roles = $scope.roles[i];
			 if(roles.idRol !== rol  ){
				 roles.seleccionado = false;
			 }else{
				 roles.seleccionado = true;
			 }
			
			 
		}
		
		console.log(rol);
	}
	
	$scope.guardarUsuario = function(){
		
		self.rolesChecked = [];
		var rolSeleccionado = false;
		angular.forEach($scope.roles, function (rol) {
			if (rol.seleccionado == true){
				self.rolesChecked.push(rol);
				rolSeleccionado = true;
			}
		});
		self.usuario.roles = self.rolesChecked;
		
		if(rolSeleccionado){		
			UsuarioService.guardarUsuario(self.usuario)
			.then(
					function(usuario) {
						
						if(usuario.idError == '0'){
							alert( " Se guardo el usuario " + usuario.nombre);
							window.location.href = "#";
						}else{
							alert(" Hubo un error al guardar el usuario " + usuario.descripcionError);
						}
						
					},
					function(errResponse){
						$log.error('Error while fetching User');
					}
			);
		}else{
			alert( " Seleccione almenos un rol " );
		}
	};
	
	


}]);
