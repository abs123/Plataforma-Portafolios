'use strict';

App.controller(
		'PermisosPADCtrl',['$scope','$timeout','$http','blockUI','$uibModal','$log',
			function($scope, $timeout, $http, $blockUI, $uibModal,$log) {

			$scope.alerts = [];
			$scope.permisosPadVO = {};
			$scope.selectUsuarioPermiso = {};
			
			
			//FUNCION MSG 
			$scope.addAlert = function(type, msg, time) {
				$scope.alerts.push({type: type, msg: msg, time: time});
			};
			
			$scope.closeAlert = function(index) {
				$scope.alerts.splice(index, 1);
			};
			
			//FUNCION ASIGNAR TITULO A LA PAGINA  
			$scope.setMenu = function() {
				document.getElementById("titulo_plataforma_teso").innerHTML = "<div style='float:left;'> Permisos PAD </div>  <div class='collapsedash' data-toggle='collapse' data-target='#dashBoard' style='float:left;'> </div>";
			};
			
			$timeout($scope.setMenu, 0)	
			
			//FUNCION OBTENER LISTA USUARIOS
				$scope.obtenerUsuarioPermisos = function() {
				$scope.permisosPADVO = {};
				
					console.log("obtener  usuario" + $scope.permisosPADVO  );
					$http.post('./obtenerUsuarioPermisos').success(function(resp) {
							$scope.listaUsuariosPermisos = resp;
							$scope.obtenerArchivosUsuarioPermisos();
							console.log("listaUsuariosPermisos: " + $scope.listaUsuariosPermisos);
						});
				};
				
				//FUNCION OBTENER ARCHIVOS POR USUARIO
				$scope.obtenerArchivosUsuarioPermisos = function() {
					console.log($scope.selectUsuarioPermiso);
					$http.post('./obtenerArchivosUsuarioPermisos', $scope.selectUsuarioPermiso).success(function(resp) {
						$scope.listaArchivosUsuariosPermisos = resp;
						console.log("listaArchivosUsuariosPermisos: " + $scope.listaArchivosUsuariosPermisos);
					});

				};

				


		
			//FUNCION PARA GUARDAR EN USUARIO PERMISO
				$scope.guardarUsuariosPermisos = function(permisosPadVO,idPermiso) {
					console.log("Entro guardar datos");
					
					permisosPadVO.userName = $scope.selectUsuarioPermiso.userName;
					permisosPadVO.idPermiso = idPermiso;
					
					
					console.log(permisosPadVO);
					console.log($scope.selectUsuarioPermiso.userName);
					console.log(idPermiso);
					console.log(permisosPadVO.idArchivo);

					

					$http.post('./guardarUsuarioPermisos', permisosPadVO).success(function(resp) {
						$scope.guardar = resp;

						if (resp != '') {
							$scope.addAlert('success', 'El permiso se guardo de manera correcta.', 60000);
						} else {
							$scope.addAlert('danger', 'No se guardo el permiso de manera correcta.');
						}

						$scope.obtenerArchivosUsuarioPermisos();
						
					});
				};
			
			
			
			
			
			$scope.obtenerUsuarioPermisos();
			$scope.guardarUsuariosPermisos;
			
			
			
		} ]);