'use strict';

app.factory('UsuarioService', ['$http', '$q', function($http, $q){

	return {

		getUsuarioSistema: function() {
			return $http.get('./getUsuarioSistema/')
			.then(
					function(response){
						return response.data;
					}, 
					function(errResponse){
						console.error('Error while fetching el usuario de sistema');
						return $q.reject(errResponse);
					}
			);
		}
		,
		fetchUsuario: function(usuarioVO) {
			return $http
			.post
			('./getUsuario/', usuarioVO)
			.then(
					function(response){
						return response.data;
					}, 
					function(errResponse){
						console.error('Error while fetching fetchAllMensajeLibre');
						return $q.reject(errResponse);
					}
			);
		}
		,
		fetchAllUsuarios: function(usuarioVO) {
			return $http
			.post
			('./getUsuarios/', usuarioVO)
			.then(
					function(response){
						return response.data;
					}, 
					function(errResponse){
						console.error('Error while fetching fetchAllMensajeLibre');
						return $q.reject(errResponse);
					}
			);
		}
		,
		guardarUsuario: function(usuarioVO) {
			return $http
			.post
			('./guardarUsuario/', usuarioVO)
			.then(
					function(response){
						return response.data;
					}, 
					function(errResponse){
						console.error('Error while fetching fetchAllMensajeLibre');
						return $q.reject(errResponse);
					}
			);
		},
		actualizarUsuario: function(usuarioVO) {
			return $http
			.post
			('./actualizarUsuario/', usuarioVO)
			.then(
					function(response){
						return response.data;
					}, 
					function(errResponse){
						console.error('Error while fetching fetchAllMensajeLibre');
						return $q.reject(errResponse);
					}
			);
		}
		,
		actualizarUsuario2: function(usuarioVO) {
			console.log("entrando");
			return $http
			.post
			('./actualizarUsuario/', usuarioVO)
			.then(
					function(response){
						return response.data;
					}, 
					function(errResponse){
						console.error('Error while fetching fetchAllMensajeLibre');
						//return $q.reject(errResponse);
					}
			);
		}
		,
//		modificar: function(usuarioVO) {
//			return $http
//			.post
//			('./editarUsuario/')
//			.then(
//					function(response){
//						return response.data;
//					}, 
//					function(errResponse){
//						console.error('Error while fetching fetchAllMensajeLibre');
//						return $q.reject(errResponse);
//					}
//			);
//		}
//		,
		recuperarPassword: function(usuarioVO) {
				return $http
				.post
				('./recuperarPassword/', usuarioVO)
			.then(
					function(response){
						return response.data;
					}, 
					function(errResponse){
						console.error('Error while fetching fetchAllMensajeLibre');
						return $q.reject(errResponse);
					}
			);
		}
		,
		cambiarPaasword: function(usuarioVO) {
				return $http
				.post
				('./cambiarPassword/', usuarioVO)
			.then(
					function(response){
						return response.data;
					}, 
					function(errResponse){
						console.error('Error while fetching fetchAllMensajeLibre');
						return $q.reject(errResponse);
					}
			);
		}
		,
		desbloquePorIntentos: function(usuarioVO) {
				return $http
				.post
				('./desbloquePorIntentos/', usuarioVO)
			.then(
					function(response){
						return response.data;
					}, 
					function(errResponse){
						console.error('Error while fetching fetchAllMensajeLibre');
						return $q.reject(errResponse);
					}
			);
		}
		,
		activarUsuario: function(usuarioVO) {
				return $http
				.post
				('./activarUsuario/', usuarioVO)
			.then(
					function(response){
						return response.data;
					}, 
					function(errResponse){
						console.error('Error while fetching fetchAllMensajeLibre');
						return $q.reject(errResponse);
					}
			);
		}
		,
		desactivarUsuario: function(usuarioVO) {
				return $http
				.post
				('./desactivarUsuario/', usuarioVO)
			.then(
					function(response){
						return response.data;
					}, 
					function(errResponse){
						console.error('Error while fetching fetchAllMensajeLibre');
						return $q.reject(errResponse);
					}
			);
		}
		,
		generarNuevoPassword: function(usuarioVO) {
				return $http
				.post
				('./generarNuevoPassword/', usuarioVO)
			.then(
					function(response){
						return response.data;
					}, 
					function(errResponse){
						console.error('Error while fetching fetchAllMensajeLibre');
						return $q.reject(errResponse);
					}
			);
		},
		generarReporteDeUsuarios: function() {
			return $http
			.post
			('./generarReporteDeUsuarios', {},{responseType: 'arraybuffer'})
			.then(
					function(response){
						  var blob=new Blob([response.data],{type: "application/octet-stream"});
									var link=document.createElement('a');
									
									//si es internet explorer
									if (window.navigator && window.navigator.msSaveOrOpenBlob) {
										window.navigator.msSaveOrOpenBlob(new Blob([response.data], {type:"application/octet-stream"}), "reporte_usuarios.xlsx" );
									} else {
										link.href=window.URL.createObjectURL(blob);
										link.download= "reporte_usuarios.xlsx";
										document.body.appendChild(link);
										link.click();
									}
									return response.data;
					}, 
					function(errResponse){
						alert("No se puede generar el reporte")
						return errResponse;
					}
			);
	}
	
	};

}]);
