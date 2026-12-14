
# Geek Finder

Mapa de tiendas de videojuegos, figuras y cartas. Es una aplicación movil pensada para la comunidad gamer
y coleccionista. La aplicación es un mapa de tiendas y puntos de interes relacionados en forma mapa colaborativo
ofreciondo una serie de filtros para encontrar en tu zona lo que se busca de forma rapida

La aplicación esta pensada para que encontrar el tipo de tiendas antes mencionado sea un trabajo menos laborioso
asi como contar con la reseña o opinion de otras personas con gustos similares pudiendo informarse generalmente de
la tienda a visitar tomando en cuenta rasgos como precios,variedad de articulos, etc... así propiamente los usuarios
podrian dejar su reseña acompañada del articulo que compraron para colaborar con los busquedas de articulos del resto
de usuarios.

## Integrantes del proyecto

    Minor Godoy Zuñiga

    Gerson Sosa Chavarría

## Diseño preliminar - Mockups

### Pantalla mapa
![alt text](Mockups/pantalla-1.png)

### Listado de tiendas
![alt text](Mockups/pantalla-2.png)

### Detalle de tienda
![alt text](Mockups/pantalla-3.png)

### Formulario tienda
![alt text](Mockups/pantalla-4.png)

### Nueva reseña
![alt text](Mockups/pantalla-5.png)

### Dialogo agregar foto
![alt text](Mockups/pantalla-6.png)

### Dialogo eliminar tienda
![alt text](Mockups/pantalla-7.png)


# Task6

## Ultimo Cambios

- Se agregó el módulo data/local/ con StoreEntity, ReviewEntity, StoreDao, ReviewDao y GeekDatabase para la implemetación de la DB.

- Se implementó GeekDbRepository como nueva implementación de IGeekRepository, reemplazando el uso de GeekMemoryManager.

- Se implementaron las funciones de extensión toDomain() y toEntity() en las respectivas entidades para realizar la conversión entre los modelos de base de datos y los modelos de dominio.

- Se conectaron MainActivity, StoreFormActivity y StoreDetailActivity con GeekDbRepository, inicializando sus ViewModels con by lazy.

## Funcionalidades Completadas

- Create y Update: El sistema permite registrar nuevas tiendas y modificar la información de las existentes. Antes de guardar los cambios, valida que los datos principales, como el nombre y el teléfono, cumplan con los formatos establecidos.

- Read y Delete: Permite consultar los detalles de cada tienda, incluyendo sus reseñas. También permite eliminar tiendas, asegurando que sus reseñas asociadas se eliminen para mantener la integridad de los datos.

- Dialogos de confirmación: Las operaciones de actualización y eliminación requieren una confirmación previa del usuario mediante diálogos independientes, evitando cambios o borrados accidentales.

- Búsqueda y edición: Desde la pantalla principal se pueden buscar tiendas y acceder directamente a su formulario de edición, cargando la información correspondiente sin necesidad de pasar por la pantalla de detalles. Persistencia de datos con Room

- Se implementó una base de datos local utilizando Room (SQLite) pensado para almacenar y administrar la información de las tiendas y sus reseñas.

## Funcionalidades Pendientes

- CRUD de las actividades restantes StoreList y Review

- Queda pendiente usar el mapa para poder ubicar realmente un tienda en el

- Queda pendiente el uso real de imagenes dentro de la app

## Video demostración 

https://youtu.be/0KJIB_0ZRBU?si=gVCJ7MuK9KdGZd0U
