# Llanquihue Tour App

**Descripción del sistema:**  
Aplicación desarrollada en Java bajo el paradigma de Programación Orientada a Objetos para gestionar el registro de colaboradores (guías, operadores y proveedores) de la agencia Llanquihue Tour. Permite cargar datos desde un archivo de texto plano hacia una colección dinámica (`ArrayList`), validar errores de lectura y filtrar registros por rol.

**Paquetes utilizados y clases implementadas:**
- `model`: 
  - `Direccion.java`: Modela la ubicación física (utilizada mediante composición en `Persona`).
  - `Persona.java`: Clase base con atributos encapsulados, getters/setters y `toString()`.
  - `Colaborador.java`: Hereda de `Persona` e incorpora el rol operativo dentro de la agencia.
- `service`: 
  - `GestorPersonal.java`: Administra el `ArrayList`, lee el archivo externo con manejo de excepciones (`try-catch`) y ejecuta búsquedas filtradas.
- `app`: 
  - `Main.java`: Clase principal que coordina la carga, visualización y filtrado por consola.
- `resources`: 
  - `personal.txt`: Archivo fuente con los datos separados por punto y coma (`;`).

**Instrucciones para ejecutar el programa:**
1. Clonar o descargar este repositorio.
2. Abrir el proyecto `LlanquihueTourApp` en IntelliJ IDEA.
3. Verificar que el archivo `personal.txt` se encuentre en `src/resources/personal.txt`.
4. Abrir `src/app/Main.java` y ejecutar el método `main()`.
