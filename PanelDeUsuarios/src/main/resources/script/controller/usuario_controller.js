app.controller('UsuarioController', ['$scope', 'UsuarioService', 'RolService','$location', function($scope, UsuarioService, RolService,$location) {
	var self = this;
	self.usuarios=[];
	self.usuario={};
	$scope.alerts = [];
	self.pageno = 1; // initialize page no to 1
	self.total_count = 0;
	self.itemsPerPage = 5; //this could be a dynamic value from a drop down
	self.url= "usuario.html";

    self.rolOptions = [];
    $scope.typeOptions = [
                          { name: 'Todos', value: '0' }, 
                          { name: 'Activo', value: '1' }, 
                          { name: 'Inactivo', value: '2' }
                          ];
    
    $scope.typeOptionsBlock = [
                          { name: 'Todos', value: '0' }, 
                          { name: 'Si', value: '1' }, 
                          { name: 'No', value: '2' }
                          ];

    self.usuario.status = $scope.typeOptions[0].value;
    self.usuario.bloqueadoPorIntentos = $scope.typeOptionsBlock[0].value;
    self.usuario.url = self.url;
                          
	$scope.setMenu = function(){
//		document.getElementById('titulo_plataforma_teso').innerHTML = 'Administrar Usuarios';
	};
	
	$scope.setMenu();
	$scope.nuevoUsuario = function(){
		$location.path("/nuevoUsuario");
	}
	$scope.addAlert = function(type, msg, time) {
		$scope.alerts.push({type: type, msg: msg, time: time});
	};
	
	$scope.closeAlert = function(index) {
		$scope.alerts.splice(index, 1);
	};

	self.fetchAllUsuarios = function(){
		UsuarioService.fetchAllUsuarios()
		.then(
				function(d) {
					self.usuarios = d;
				},
				function(errResponse){
					console.error('Error while fetching Currencies');
				}
		);
	};
	

	$scope.getDataWithEnter = function(e) {
		// Backspace = 8, Enter = 13, '0' = 48, '9' = 57, '.' = 46
		var key=0;
		if(window.event) {// IE
			key = e.keyCode;
		} else if(e.which) {// Netscape/Firefox/Opera
			key = e.which;
		}
		if(key == 13)
			self.getData(self.pageno);
			
		return false;
	};
	
	self.fetchAllRoles = function(){
		RolService.fetchAllRoles()
		.then(
				function(d) {
					self.rolOptions = d;
					self.rolOptions.splice(0, 0, { idRol: '0', descripcion: 'Todos' }  );
				    self.usuario.idRol = self.rolOptions[0].idRol;
				},
				function(errResponse){
					console.error('Error while fetching Currencies');
				}
		);
	};
	self.fetchAllRoles();

	self.getData = function(pagenumber){ // This would fetch the data on page change.
		self.pageno = pagenumber;

		self.usuario.itemsPerPage = self.itemsPerPage;
		self.usuario.pageNumber = pagenumber;
		self.usuario.url = self.url;  

		UsuarioService.fetchAllUsuarios(self.usuario)
		.then(
				function(d) {
					self.usuarios = d.data; // data to be displayed on current page.
					self.total_count = d.total_count; // total data count.
				},
				function(errResponse){
					console.error('Error while fetching Currencies');
				}
		);
	};

/*	$scope.modificar = function(user){
		UsuarioService.modificar(user)
		.then(
				function(usuario) {
					console.log(usuario);
				},
				function(errResponse){
					$log.error('Error while fetching User');
				}
		);
	};*/

	self.getData(self.pageno); // Call the function to fetch initial data on page load.

	$scope.clear = function() {
		$scope.fecha = null;
	};

	$scope.inlineOptions = {
			customClass: getDayClass,
			minDate: new Date(),
			showWeeks: true
	};

	$scope.dateOptions = {
			dateDisabled: disabled,
			formatYear: 'yy',
			maxDate: new Date(2030, 1, 1),
			minDate: new Date(2000, 1, 1),
			startingDay: 1
	};

	// Disable weekend selection
	function disabled(data) {
		var date = data.date,
		mode = data.mode;
		return mode === 'day' && (date.getDay() === 0 || date.getDay() === 6);
	}

	$scope.open1 = function() {
		$scope.popup1.opened = true;
		$scope.popup2.opened = false;
	};
	$scope.open2 = function() {
		$scope.popup1.opened = false;
		$scope.popup2.opened = true;
	};

	$scope.format = 'yyyy-MM-dd';

	$scope.popup1 = {
			opened: false
	};
	$scope.popup2 = {
			opened: false
	};
	
	$scope.modificar = function(usuario){
		console.log(usuario);
//		 $("#paginacion").remove();
//		setTimeout(function(){ window.location = "./#!/editarUsuario/"+usuario.idUsuario; }, 13000);
		$location.path("/editarUsuario/"+usuario.idUsuario);
		
	}
	
	
	$scope.generarReporteUsuarios = function(){
		UsuarioService.
			generarReporteDeUsuarios()
				.then(function(res){
					
				});
	};
	
	
	
	
	
	

	function getDayClass(data) {
		var date = data.date,
		mode = data.mode;
		if (mode === 'day') {
			var dayToCheck = new Date(date).setHours(0,0,0,0);

			for (var i = 0; i < $scope.events.length; i++) {
				var currentDay = new Date($scope.events[i].date).setHours(0,0,0,0);

				if (dayToCheck === currentDay) {
					return $scope.events[i].status;
				}
			}
		}

		return '';
	}


}]);
