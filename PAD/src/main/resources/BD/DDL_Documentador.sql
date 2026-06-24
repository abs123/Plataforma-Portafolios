/*CREACION DE TABLAS DOCUMENTADOR*/ 
/*
1.fuente_datos
2.cat_periodicidad
3.cat_estatus
4.archivo
5.bitacora
6.proveedores
*/


/*1. CREAR LA TABLA DE fuente_datos*/
IF (EXISTS (SELECT *
    FROM INFORMATION_SCHEMA.TABLES
    WHERE TABLE_SCHEMA = 'dbo'
    AND TABLE_NAME = 'fuente_datos'))
    BEGIN
        PRINT 'LA TABLA  fuente_datos YA EXISTE'
    END;
ELSE
    BEGIN       
        PRINT 'CREANDO LA TABLA fuente_datos'
       CREATE TABLE [dbo].[fuente_datos](
	[id_fuente_datos] [bigint] IDENTITY(1,1) NOT NULL,
	[host] [varchar](100) NOT NULL,
	[proveedor] [varchar](100) NOT NULL,
	[usuario] [varchar](50) NOT NULL,
	[puerto] [int] NOT NULL,
	[password] [varchar](500) NOT NULL,
	[activo] [int] NULL,
	[id_usuario_modificacion] [int] NULL,
	[fecha_modificacion] [datetime] NULL,

	PRIMARY KEY CLUSTERED 
	(
	[id_fuente_datos] ASC
	)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
	) ON [PRIMARY]
	END;

	ALTER TABLE [dbo].[fuente_datos]  WITH CHECK ADD  CONSTRAINT [FK_fuente_datos_SecurityUser] FOREIGN KEY([id_usuario_modificacion])
	REFERENCES [dbo].[SecurityUser] ([Id])
	GO

	ALTER TABLE [dbo].[fuente_datos] CHECK CONSTRAINT [FK_fuente_datos_SecurityUser]
	GO

/*2. CREAR LA TABLA DE cat_periodicidad */

IF (EXISTS (SELECT *
    FROM INFORMATION_SCHEMA.TABLES
    WHERE TABLE_SCHEMA = 'dbo'
    AND TABLE_NAME = 'cat_periodicidad'))
    BEGIN
        PRINT 'LA TABLA  cat_periodicidad YA EXISTE'
    END;
ELSE
    BEGIN       
        PRINT 'CREANDO LA TABLA cat_periodicidad'
      
	CREATE TABLE [dbo].[cat_periodicidad](
		[id_periodicidad] [int] IDENTITY(1,1) NOT NULL,
		[periodicidad] [varchar](100) NULL,
		[valor] [varchar](100) NULL,
		[activo] [int] NULL,
	PRIMARY KEY CLUSTERED 
	(
		[id_periodicidad] ASC
	)WITH (PAD_INDEX = OFF,STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
	) ON [PRIMARY]
	END;



/*3. CREAR LA TABLA DE */
/*cat_estatus*/
IF (EXISTS (SELECT *
    FROM INFORMATION_SCHEMA.TABLES
    WHERE TABLE_SCHEMA = 'dbo'
    AND TABLE_NAME = 'cat_estatus'))
    BEGIN
        PRINT 'LA TABLA  cat_estatus YA EXISTE'
    END;
ELSE
    BEGIN       
        PRINT 'CREANDO LA TABLA cat_estatus'
	CREATE TABLE [dbo].[cat_estatus](
	[id_estatus] [int] NOT NULL,
	[descripcion] [varchar](100) NULL,
PRIMARY KEY CLUSTERED 
(
	[id_estatus] ASC
)WITH (STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
) ON [PRIMARY]
    END;


/*4. archivo*/
IF (EXISTS (SELECT *
    FROM INFORMATION_SCHEMA.TABLES
    WHERE TABLE_SCHEMA = 'dbo'
    AND TABLE_NAME = 'archivo'))
    BEGIN
        PRINT 'LA TABLA  archivo YA EXISTE'
    END;
ELSE
    BEGIN       
        PRINT 'CREANDO LA TABLA archivo'
       CREATE TABLE [dbo].[archivo](
	[id_archivo] [bigint] IDENTITY(1,1) NOT NULL,
	[id_usuario_modificacion] [int] NOT NULL,
	[acronimo] [varchar](100) NULL,
	[nombre_archivo_origen] [varchar](100) NULL,
	[nombre_archivo_destino] [varchar](100) NULL,
	[extension] [varchar](10) NULL,
	[id_fuente_datos_origen] [bigint] NULL,
	[id_fuente_datos_destino] [bigint] NULL,
	[id_periodicidad] [int] NULL,
	[fecha_modificacion] [datetime] NULL,
	[activo] [int] NULL,
	[ruta_origen] [varchar](100) NOT NULL,
	[ruta_destino] [varchar](100) NOT NULL,
	[descripcion] [varchar](250) NULL,
	[borrar_del_origen] [int] NULL,
	[hora_inicial] [time](7) NULL,
	[hora_final] [time](7) NULL,
	CONSTRAINT [PK__archivo] PRIMARY KEY CLUSTERED 
	(
		[id_archivo] ASC
	)WITH (STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
	) ON [PRIMARY]

    END;

	ALTER TABLE [dbo].[archivo]  WITH CHECK ADD  CONSTRAINT [FK_archivo_cat_periodicidad] FOREIGN KEY([id_periodicidad])
	REFERENCES [dbo].[cat_periodicidad] ([id_periodicidad])


	ALTER TABLE [dbo].[archivo] CHECK CONSTRAINT [FK_archivo_cat_periodicidad]


	ALTER TABLE [dbo].[archivo]  WITH CHECK ADD  CONSTRAINT [FK_archivo_fuente_datos_destino] FOREIGN KEY([id_fuente_datos_destino])
	REFERENCES [dbo].[fuente_datos] ([id_fuente_datos])
	
	ALTER TABLE [dbo].[archivo] CHECK CONSTRAINT [FK_archivo_fuente_datos_destino]


	ALTER TABLE [dbo].[archivo]  WITH CHECK ADD  CONSTRAINT [FK_archivo_fuente_datos_origen] FOREIGN KEY([id_fuente_datos_origen])
	REFERENCES [dbo].[fuente_datos] ([id_fuente_datos])
	

	ALTER TABLE [dbo].[archivo] CHECK CONSTRAINT [FK_archivo_fuente_datos_origen]
	

	ALTER TABLE [dbo].[archivo]  WITH CHECK ADD  CONSTRAINT [FK_archivo_SecurityUser] FOREIGN KEY([id_usuario_modificacion])
	REFERENCES [dbo].[SecurityUser] ([Id])
	

	ALTER TABLE [dbo].[archivo] CHECK CONSTRAINT [FK_archivo_SecurityUser]



/*bitacora*/
IF (EXISTS (SELECT *
    FROM INFORMATION_SCHEMA.TABLES
    WHERE TABLE_SCHEMA = 'dbo'
    AND TABLE_NAME = 'bitacora'))
    BEGIN
        PRINT 'LA TABLA  bitacora YA EXISTE'
    END;
ELSE
    BEGIN       
        PRINT 'CREANDO LA TABLA bitacora'
   CREATE TABLE [dbo].[bitacora](
	[id_bitacora] [bigint] IDENTITY(1,1) NOT NULL,
	[id_archivo] [bigint] NULL,
	[id_estatus] [int] NULL,
	[id_usuario] [int] NULL,
	[fecha_carga] [date] NULL,
	[tamanio] [int] NULL,
	[fecha_modificacion_archivo] [datetime] NULL,
PRIMARY KEY CLUSTERED 
(
	[id_bitacora] ASC
)WITH (STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
) ON [PRIMARY]
    END;

	ALTER TABLE [dbo].[bitacora]  WITH NOCHECK ADD  CONSTRAINT [FK_bitacora_archivo] FOREIGN KEY([id_archivo])
	REFERENCES [dbo].[archivo] ([id_archivo])


	ALTER TABLE [dbo].[bitacora] CHECK CONSTRAINT [FK_bitacora_archivo]


	ALTER TABLE [dbo].[bitacora]  WITH NOCHECK ADD  CONSTRAINT [FK_bitacora_cat_estatus] FOREIGN KEY([id_estatus])
	REFERENCES [dbo].[cat_estatus] ([id_estatus])


	ALTER TABLE [dbo].[bitacora] CHECK CONSTRAINT [FK_bitacora_cat_estatus]


	/*proveedores*/
	
IF (EXISTS (SELECT *
    FROM INFORMATION_SCHEMA.TABLES
    WHERE TABLE_SCHEMA = 'dbo'
    AND TABLE_NAME = 'proveedores'))
    BEGIN
        PRINT 'LA TABLA  proveedores YA EXISTE'
    END;
ELSE
    BEGIN       
        PRINT 'CREANDO LA TABLA proveedores'

	CREATE TABLE [dbo].[proveedores](
	[id_proveedor] [int] IDENTITY(1,1) NOT NULL,
	[userName] [varchar](80) NULL,
	[correo] [varchar](80) NULL,
	[telefono] [varchar](12) NULL,
	[direccion] [varchar](150) NULL,
	[activo] [int] NULL,
PRIMARY KEY CLUSTERED 
(
	[id_proveedor] ASC
)WITH (STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
) ON [PRIMARY]
END;
