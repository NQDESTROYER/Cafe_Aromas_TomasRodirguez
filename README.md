Prueba POO – MVC
Estudiante: Tomás Rodríguez – Ingeniería en Informática (DUOC UC)

Este proyecto corresponde a la Evaluación Parcial de la asignatura Desarrollo Orientado a Objetos.
El trabajo consiste en crear una aplicación básica en Java que utilice el patrón Modelo – Vista – Controlador (MVC) y que se conecte a una base de datos MySQL para realizar operaciones CRUD.

Descripción General

La aplicación permite administrar registros de Tipos de Café para el caso “Café Aromas”.
Desde un formulario en Java Swing se pueden:

Agregar nuevos registros

Listarlos

Editarlos

Eliminarlos

La idea es aplicar la estructura MVC, separar bien el código y mantener un funcionamiento simple pero completo.

Tecnologías Usadas

Java y NetBeans

Swing (interfaz)

JDBC

MySQL

Base de Datos

Conexión local a MySQL:

Host: localhost

Puerto: 3306

Usuario: PRUEBAPOO

Contraseña: Rut216143418$

Tabla utilizada: tipo_cafe, con los campos:

id (auto incremental)

nombre

cantidad_ingredientes

precio

Estructura del Proyecto

El proyecto está ordenado en packages para respetar MVC:

modelo: clase TipoCafe

dao: consultas y operaciones SQL

controlador: maneja la lógica entre la vista y el DAO

vista: formulario principal en Swing

util: conexión a la base de datos

Objetivo del Trabajo

Aplicar los contenidos de POO, organizar bien el código y demostrar el uso del patrón MVC junto a una interfaz funcional que se comunique con una base de datos real.

Autor

Tomás Rodríguez
Ingeniería en Informática – DUOC UC
