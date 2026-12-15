# Llanquihue Tour App

**Descripción:**  
Ampliación del sistema Llanquihue Tour para la Semana 8, incorporando la interfaz `Registrable`, herencia y polimorfismo mediante la superclase abstracta `EntidadAgencia` y las subclases `GuiaTuristico`, `Vehiculo` y `ColaboradorExterno`, colección dinámica `ArrayList<Registrable>` con validación de tipos mediante `instanceof` en `GestorEntidades`, e interfaz gráfica con `JOptionPane` en `Main`.

**Clases e interfaces utilizadas:**
- `model.Registrable`: Interfaz con el contrato `mostrarResumen()`.
- `model.EntidadAgencia`: Superclase abstracta que implementa `Registrable` y define atributos y comportamientos comunes (`id`, `nombre`).
- `model.GuiaTuristico`, `model.Vehiculo`, `model.ColaboradorExterno`: Subclases que extienden `EntidadAgencia` y sobrescriben `mostrarResumen()`.
- `data.GestorEntidades`: Gestiona el `ArrayList<Registrable>`, recorre los elementos y aplica lógica diferenciada con `instanceof`.
- `ui.Main`: Interfaz gráfica mediante `JOptionPane` para ingresar nuevas entidades y mostrar el resumen.

**Instrucciones para compilar y ejecutar en NetBeans:**
1. Abrir el proyecto en Apache NetBeans.
2. Verificar la organización de los paquetes `model`, `data` y `ui` dentro de *Source Packages*.
3. Hacer clic derecho sobre `Main.java` (en el paquete `ui`) y seleccionar **Run File** (o presionar `Shift + F6`).
