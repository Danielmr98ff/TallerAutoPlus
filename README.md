# los deplegables en video no se muestran pero funcionan.
# TallerAutoPlus

Aplicación de escritorio para la gestión de un taller de vehículos. Permite consultar el listado de vehículos, filtrar por matrícula y tipo, dar de alta nuevos vehículos, consultar su ficha y registrar reparaciones.

## Tecnologías utilizadas

- **Java** (proyecto configurado con `source/target` 9 en `pom.xml`).
- **JavaFX 21.0.6** (`javafx-controls`, `javafx-fxml`) para la interfaz gráfica de escritorio.
- **FXML** para definir las vistas de la interfaz.
- **CSS** para los estilos de la aplicación (`Estilo.css`).
- **Maven** con Maven Wrapper (`mvnw` / `mvnw.cmd`) para la gestión de dependencias y compilación.
- **JavaFX Maven Plugin** (`org.openjfx:javafx-maven-plugin`) para la ejecución del proyecto.
- **JUnit Jupiter 5.12.1** como dependencia de pruebas (configurada en el `pom.xml`).


## Estructura del proyecto

- `src/main/java/org/example/tallerautoplus/`: código fuente Java.
- `src/main/resources/org/example/tallerautoplus/view/`: vistas FXML.
- `src/main/resources/org/example/tallerautoplus/CSs/`: hojas de estilo CSS.
- `src/main/resources/org/example/tallerautoplus/img/`: recursos gráficos (logo).

## Función de cada clase

### `org.example.tallerautoplus.HelloApplication`
Clase principal de la aplicación (extiende `javafx.application.Application`).
- Carga la vista principal (`view/Principal.fxml`).
- Crea la escena y establece el título de la ventana ("Taller AutoPlus").
- Asigna el icono de la ventana (`img/LogoTaller.png`).
- Muestra la ventana principal.

### `org.example.tallerautoplus.Models.Launcher`
Punto de entrada alternativo de la aplicación.
- Contiene el método `main` que inicia la aplicación llamando a `Application.launch(HelloApplication.class, args)`.

### `org.example.tallerautoplus.Controller.PrincipalController`
Controlador de la ventana principal (`Principal.fxml`).
- Inicializa la tabla de vehículos y las opciones del filtro por tipo.
- Muestra el listado de vehículos y permite filtrarlos por matrícula y por tipo.
- Abre la ventana de alta de vehículo (`Alta.fxml`).
- Abre la ventana de ficha del vehículo seleccionado (`Ficha.fxml`).
- Elimina el vehículo seleccionado previa confirmación.
- Actualiza el resumen del taller (cantidad de turismos, furgonetas y motos, y total facturado).

### `org.example.tallerautoplus.Controller.AltaController`
Controlador de la ventana de alta de vehículo (`Alta.fxml`).
- Inicializa el formulario (tipos disponibles y fecha de matriculación por defecto).
- Restringe el campo de teléfono para aceptar solo dígitos.
- Valida que los campos obligatorios (matrícula, tipo y propietario) estén completos.
- Crea un nuevo objeto `Vehiculo` y lo registra mediante `TallerService`.
- Cierra la ventana al guardar o al cancelar.

### `org.example.tallerautoplus.Controller.FichaController`
Controlador de la ventana de ficha de vehículo (`Ficha.fxml`).
- Recibe el vehículo seleccionado y muestra sus datos.
- Carga y muestra la tabla de reparaciones asociadas al vehículo.
- Permite registrar una nueva reparación (fecha, motivo e importe).
- Valida los datos de la reparación (campos completos e importe positivo).
- Actualiza los totales mostrados (número de reparaciones y coste total).

### `org.example.tallerautoplus.Vehiculo`
Clase modelo que representa un vehículo del taller.
- Almacena los datos del vehículo: matrícula, tipo, fecha de matriculación, propietario y teléfono.
- Contiene una lista observable (`ObservableList<Reparacion>`) con las reparaciones del vehículo.
- Calcula el total facturado del vehículo sumando los importes de sus reparaciones.

### `org.example.tallerautoplus.Reparacion`
Clase modelo que representa una reparación.
- Almacena los datos de la reparación: fecha, motivo e importe.
- Proporciona métodos de acceso (getters/setters) para sus atributos.

### `org.example.tallerautoplus.TallerService`
Clase de servicio/datos en memoria (con miembros estáticos).
- Mantiene la lista observable de vehículos del taller.
- Carga datos de ejemplo al iniciarse.
- Permite obtener, agregar y eliminar vehículos.
- Proporciona cálculos de resumen: número de vehículos por tipo y total facturado del taller.

### `org.example.tallerautoplus.HelloController`
Controlador de ejemplo incluido por la plantilla inicial de JavaFX (`hello-view.fxml`).
- Gestiona un texto y un botón de demostración.
- No forma parte del flujo principal de la aplicación TallerAutoPlus.

## Ejecución

Con Maven Wrapper (Windows PowerShell):

```powershell
.\mvnw.cmd javafx:run
```

Con Maven Wrapper (Linux/macOS):

```bash
./mvnw javafx:run
```
