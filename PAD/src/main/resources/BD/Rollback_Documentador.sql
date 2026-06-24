/*Borrar tablas
1.bitacora
2.fuente_datos
3.cat_periodicidad
4.cat_estatus
5.proveedores
6.archivo

*/


/*1. ELIMINAR BITACORA*/
IF (EXISTS (SELECT *
    FROM INFORMATION_SCHEMA.TABLES
    WHERE TABLE_SCHEMA = 'dbo'
    AND TABLE_NAME = 'bitacora'))
    BEGIN
        DROP TABLE [dbo].[bitacora] ;
        PRINT 'LA TABLA bitacora SE BORRO'
    END;
ELSE
    BEGIN
      PRINT 'LA TABLA bitacora NO EXISTE'
    END;

/*6. ELIMINAR LA TABLA DE ARCHIVO */


IF (EXISTS (SELECT *
    FROM INFORMATION_SCHEMA.TABLES
    WHERE TABLE_SCHEMA = 'dbo'
    AND TABLE_NAME = 'archivo'))
    BEGIN
        DROP TABLE [dbo].[archivo] ;
        PRINT 'LA TABLA  archivo  SE BORRO'
    END;
ELSE
    BEGIN
      PRINT 'LA TABLA archivo  NO EXISTE'
    END;





/*2 ELIMINAR CAT_PERIODICIDAD*/
IF (EXISTS (SELECT *
    FROM INFORMATION_SCHEMA.TABLES
    WHERE TABLE_SCHEMA = 'dbo'
    AND TABLE_NAME = 'cat_periodicidad'))
    BEGIN
        DROP TABLE [dbo].[cat_periodicidad] ;
        PRINT 'LA TABLA  cat_periodicidad SE BORRO'
    END;
ELSE
    BEGIN
      PRINT 'LA TABLA cat_periodicidad NO EXISTE'
    END;


/*3. ELIMINAR FUENTE DE DATOS */

IF (EXISTS (SELECT *
    FROM INFORMATION_SCHEMA.TABLES
    WHERE TABLE_SCHEMA = 'dbo'
    AND TABLE_NAME = 'fuente_datos'))
    BEGIN
        DROP TABLE [dbo].[fuente_datos] ;
        PRINT 'LA TABLA  fuente_datos SE BORRO'
    END;
ELSE
    BEGIN
      PRINT 'LA TABLA fuente_datos NO EXISTE'
    END;




/*4. ELIMINAR LA TABLA DE CAT_ESTATUS*/
IF (EXISTS (SELECT *
    FROM INFORMATION_SCHEMA.TABLES
    WHERE TABLE_SCHEMA = 'dbo'
    AND TABLE_NAME = 'cat_estatus'))
    BEGIN
        DROP TABLE [dbo].[cat_estatus] ;
        PRINT 'LA TABLA  cat_estatus SE BORRO'
    END;
ELSE
    BEGIN
      PRINT 'LA TABLA cat_estatus NO EXISTE'
    END;


/*5. ELIMINAR LA TABLA DE PROVEEDORES*/

IF (EXISTS (SELECT *
    FROM INFORMATION_SCHEMA.TABLES
    WHERE TABLE_SCHEMA = 'dbo'
    AND TABLE_NAME = 'proveedores'))
    BEGIN
        DROP TABLE [dbo].[proveedores] ;
        PRINT 'LA TABLA  proveedores SE BORRO'
    END;
ELSE
    BEGIN
      PRINT 'LA TABLA proveedores NO EXISTE'
    END;












	



