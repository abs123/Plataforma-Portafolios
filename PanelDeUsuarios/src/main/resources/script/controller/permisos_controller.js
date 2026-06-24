'use strict';
app.controller('PermisoController',function($scope,RolService,SecurityFunctionService,$location){
	
	$scope.roles = [];
	$scope.funciones  = [];
	$scope.form = {};
	$scope.selectedRol = {};
	$scope.seleccionGuardada = false;
	$scope.selectedFunction = {};
	$scope.recursos = [];
	$scope.editarFunciones = false;
	
	$scope.inicio = function(){
		RolService.fetchAllRoles().then(function(response){
			$scope.roles  = response;
			console.log(response);
		});
		
		
		
	}
	
	
	$scope.getFunctions = function(){
		
		console.log($scope.form)
		
		SecurityFunctionService.getSecurityFunctionByIdRol($scope.form.rol).then(function(response){
			  console.log(response);
			  $scope.funciones = response;
			  $scope.selectedRol = $scope.rolSeleccionado(parseInt($scope.form.rol));
		});
		
		
	}
	
	
	$scope.rolSeleccionado = function(idrol){
		
		for(var index in  $scope.roles){
			  var rol = $scope.roles[index];
			  if(rol.idRol === idrol){
				  console.log(rol)
				 return rol;
			  }
		}
		
	}
	
	
	$scope.filtroDeActivo  = function(){
		if($scope.activo != true){
			$scope.activo = undefined;
		}
		
	}
	
	$scope.filtroDeActivoRecurso  = function(){
		if($scope.activoRecurso != true){
			$scope.activoRecurso = undefined;
		}
		
	}
	
	$("#cambioAplicado").hide();
	$scope.seleccionarDeSeleccionar = function(funcion){
		
		funcion.idRol = parseInt($scope.form.rol);
		funcion.url = 'permisos.html';
		//funcion.nombreRol = $scope.rolSeleccionado (funcion.idRol).rol;
		funcion.nombreRol = $scope.rolSeleccionado(parseInt($scope.form.rol)).nombre;
		console.log(funcion);
		
		SecurityFunctionService.seleccionarDeseleccionar(funcion).then(function(response){
			console.log(response.idError);
			
			if(response.idError === 0){
				$scope.seleccionGuardada = true;
				$("#cambioAplicado").show();
				
			}else{
				alert("Error contacte al administrador.")
			}
			
			
			
		});
		
		setTimeout(function(){ $("#cambioAplicado").hide();}, 3000);
	}
	
	
	$scope.editarfuncion = function(selectedFunction){
		
		$scope.selectedFunction = selectedFunction;
		$scope.recursos = [];
		if($scope.editarFunciones == true){
			SecurityFunctionService.getSecurityPermissionByIdFunction({idFunction:selectedFunction.idSecurityFucntion}).then(function(response){
				$scope.recursos = response;
				$('#myModal').modal('show');
				
			});
		}

		
		
	}
	
	
	$scope.descargarReporteDePermisosPorRol = function(){
		
		RolService.
			generarReporteRol()
				.then(function(res){
					
				});
	}
	
	
	$scope.seleccionarDeSeleccionarRecurso = function(recurso){
		
		recurso.idFunction = $scope.selectedFunction.idSecurityFucntion;
		recurso.idRol = parseInt($scope.form.rol);
		recurso.url = 'permisos.html';
		recurso.nombreRol = $scope.rolSeleccionado(parseInt($scope.form.rol)).nombre;
		console.log(recurso);
		
		SecurityFunctionService.seleccionarDeseleccionarPermission(recurso).then(function(response){
			if(response.idError == 0){
				alert("Guardado correctamente.");
			}else{
				alert("Error contacte al administrador.")
			}
		});
		
	}
	
	$scope.inicio();
	
});