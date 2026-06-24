'use strict';

app.factory('MenuService', ['$http', '$q', function($http, $q){

	return {
		isCollapsed: true,

		getMenuActivos: function() {
			return $http
			.get
			('./getMenuActivos/')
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
		,
		getMenuByUsuario: function() {
			return $http
			.get
			('./getMenuByUsuario/')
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
		,
		getMenuTodos: function() {
			return $http
			.get
			('./getMenuTodos/')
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
		,
		actualizarMenu: function(menus) {
			console.log('./actualizarMenu/');
			return $http
			.post
			('./actualizarMenu/', menus)
			.then(
					function(response){
						return response.data;
					}, 
					function(errResponse){
						console.error('Error while fetching autorizarOperaciones');
						return $q.reject(errResponse);
					}
				);
		}
		,
		getMenuByRol: function(roles) {
			return $http
			.post
			('./getMenuByRol/', roles)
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
		,
		getMenusActivosConEventos: function(roles) {
			return $http
			.post
			('./obtenerMenusActivosConEventos/', roles)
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