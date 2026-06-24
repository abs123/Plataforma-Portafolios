'use strict';

app.factory('RolService', ['$http', '$q', function($http, $q){

	return {

		fetchAllRoles: function() {
			return $http.get('./getRoles/')
			.then(
					function(response){
						return response.data;
					}, 
					function(errResponse){
						console.error('Error while fetching los roles');
						return $q.reject(errResponse);
					}
			);
		}
	,
	guardarRol: function(rol) {
		return $http
		.post
		('./guardarRol/', rol)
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
	actualizarRol: function(rol) {
		return $http
		.post
		('./actualizarRol/', rol)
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
	eliminarRol: function(rol) {
		return $http
		.post
		('./eliminarRol/', rol)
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
	fetchRol: function(rol) {
		return $http
		.post
		('./obtenerRolConMenuSeleccionado/', rol)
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
	
	generarReporteRol: function(object) {
		return $http
		.post
		('../securityFunction/generarReporteRol/', object,{responseType: 'arraybuffer'})
		.then(
				function(response){
					  var blob=new Blob([response.data],{type: "application/octet-stream"});
								var link=document.createElement('a');
								
								//si es internet explorer
								if (window.navigator && window.navigator.msSaveOrOpenBlob) {
									window.navigator.msSaveOrOpenBlob(new Blob([response.data], {type:"application/octet-stream"}), "reporte_roles.xlsx" );
								} else {
									link.href=window.URL.createObjectURL(blob);
									link.download= "reporte_roles.xlsx";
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
