app.factory('SecurityFunctionService', ['$http', '$q', function($http, $q){

	return {
		
		getSecurityFunctionByIdRol: function(idRol) {
			return $http
			.post
			('../securityFunction/getByIdRol',idRol)
			.then(
					function(response){
						return response.data;
					}, 
					function(errResponse){
						console.error('Error while fetching operations');
						return $q.reject(errResponse);
					}
			);
		},
		
		seleccionarDeseleccionar: function(object) {
			console.log('Entra seleccionarDeseleccionar' + object)
			return $http
			.post
			('../securityFunction/seleccionarDecseleccion',object)
			.then(
					function(response){
						return response.data;
					}, 
					function(errResponse){
						console.error('Error while fetching operations');
						return $q.reject(errResponse);
					}
			);
		},
		getSecurityPermissionByIdFunction: function(object) {
			return $http
			.post
			('../securityFunction/getPermissionByIdFunction',object)
			.then(
					function(response){
						return response.data;
					}, 
					function(errResponse){
						console.error('Error while fetching operations');
						return $q.reject(errResponse);
					}
			);
		},
		seleccionarDeseleccionarPermission: function(object) {
			return $http
			.post
			('../securityFunction/seleccionarDeseleccionarPermission',object)
			.then(
					function(response){
						return response.data;
					}, 
					function(errResponse){
						console.error('Error while fetching operations');
						return $q.reject(errResponse);
					}
			);
		}
		

	
	};

}]);