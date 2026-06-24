var app = angular.module("myApp", ["ngRoute","ngTableExport",'ui.router','ngTable','angularUtils.directives.dirPagination','datePicker','angularModalService','ui.bootstrap']);

app.config(function($routeProvider,$stateProvider,$urlRouterProvider) {
    $routeProvider
    .when("/", {
        templateUrl : "../usuario/templates/views/usuario.html"
    })
    .when("/editarUsuario/:user_id", {
        templateUrl : "../usuario/templates/views/editarUsuario.html"
    })
     .when("/nuevoUsuario", {
        templateUrl : "../usuario/templates/views/nuevoUsuario.html"
    })
     .when("/permisos", {
        templateUrl : "../usuario/templates/views/permisos.html"
    })
     .when("/recursos/:funcion_id", {
        templateUrl : "../usuario/templates/views/recursos.html"
    })

    .when("/red", {
        templateUrl : "red.htm"
    })
    .when("/green", {
        templateUrl : "green.htm"
    })
    .when("/blue", {
        templateUrl : "blue.htm"
    });
    
//    $stateProvider
//    .state('editarUsuario', {
//		url: 'editarUsuario?usuario', 
//		templateProvider: ['$templateRequest', '$stateParams',  function($templateRequest,$stateParams){
//		      var pathToTemplate = "../usuario/templates/views/editarUsuario.html";
//		      // get the proper path from any IoC injected here
//		      pathToTemplate = pathToTemplate + '?usuario=' + $stateParams.usuario;
//		      return $templateRequest(pathToTemplate);
//		}]
//	})
    
});