# Ejemplo: Guardar y leer datos en archivos CSV

Este proyecto muestra como leer y escribir objetos en un archivo `.csv` usando Java, organizando el codigo en **capas** segun su responsabilidad.
<img width="1536" height="1024" alt="ChatGPT Image Jun 3, 2026, 12_20_03 PM" src="https://github.com/user-attachments/assets/b08de291-c0f9-4387-a6a6-8de5dd458e63" />

## Orden sugerido de lectura

1. `src/modelos/Mascota.java`
2. `src/lib/ManipuladorArchivos.java`
3. `src/daos/MascotaDAO.java`
4. `src/Main.java`

## Estructura del proyecto

```
src/
├── Main.java                    (la aplicacion)
├── modelos/
│   └── Mascota.java             (modelo de dominio)
├── daos/
│   └── MascotaDAO.java          (acceso a datos)
└── lib/
    └── ManipuladorArchivos.java (acceso a archivos)
```

Cada carpeta agrupa las clases segun su responsabilidad (capa). El flujo de uso es:

```
Main  ──►  MascotaDAO  ──►  ManipuladorArchivos  ──►  archivo .csv
                │
                └──►  Mascota  (objeto del dominio)
```

Cada flecha significa "usa a". `Main` no toca archivos directamente, y `ManipuladorArchivos` no sabe que existen las Mascotas.

## Las capas y el porque de cada clase

### 1. `Mascota` — el dato (modelo)
Representa **qué** es una mascota: id, nombre, fecha de nacimiento, especie, color.
Sabe convertirse a CSV (`toCSV`) y crearse desde una linea de CSV (`fromCSV`).

> Es la "cosa" que queremos guardar. No sabe nada de archivos.

### 2. `ManipuladorArchivos` — acceso a archivos (capa de infraestructura)
Solo sabe leer y escribir **lineas de texto** en un archivo.
No sabe que esas lineas son mascotas, ni que son CSV. Para el, son strings.

> Si mañana cambiamos a guardar en JSON, en una base de datos, o en la nube, esta es la unica clase que cambia.

### 3. `MascotaDAO` — traductor (capa de acceso a datos)
Conecta el mundo de los objetos (`Mascota`) con el mundo de los archivos (`ManipuladorArchivos`).
- `cargar()` → lee lineas del archivo y las convierte en objetos `Mascota`.
- `guardar()` → toma objetos `Mascota` y los convierte en lineas para escribir.

> DAO = **Data Access Object**. Es un patron muy comun.

### 4. `Main` — la aplicacion
Usa el `MascotaDAO` para cargar, modificar y guardar. No sabe nada de archivos ni de CSV.

## Por que separar en capas?

Imagina que mezclamos todo en una sola clase `Main` que abre el archivo, parsea el CSV, modifica las mascotas y lo vuelve a escribir. Funciona, pero:

- **Cambiar es dificil.** Si quieres pasar de CSV a base de datos, hay que reescribir todo el `Main`.
- **Repetir es facil.** Cada vez que necesites leer un archivo en otra parte del programa, copias y pegas codigo.
- **Probar es imposible.** No puedes probar la logica de mascotas sin tener un archivo real.
- **Entender cuesta.** Una clase que hace 4 cosas es 4 veces mas dificil de leer que 4 clases que hacen 1.

**Regla:** cada clase deberia tener **una sola razon para cambiar**.

| Clase | Razon para cambiar |
|---|---|
| `Mascota` | Cambian los datos de una mascota (ej: agregar `peso`) |
| `ManipuladorArchivos` | Cambia el modo de guardar (CSV → JSON, BD, etc.) |
| `MascotaDAO` | Cambia el formato del CSV de mascotas |
| `Main` | Cambia el flujo del programa |

## Como agregar "Alumnos" al proyecto?

Supongamos que queremos guardar tambien alumnos en `alumnos.csv`. Gracias a las capas, **NO** hay que tocar lo que ya existe. Solo agregamos:

### Paso 1: crear `src/modelos/Alumno.java` (modelo)
Igual que `Mascota`, pero con los campos del alumno (ej: `id`, `nombre`, `curso`, `email`).
Con sus metodos `toCSV()` y `fromCSV()`.

### Paso 2: crear `src/daos/AlumnoDAO.java` (acceso a datos)
Igual que `MascotaDAO`, pero trabajando con `Alumno`:
```java
public class AlumnoDAO {
  private String csvFilename;

  public AlumnoDAO(String csvFilename) { this.csvFilename = csvFilename; }

  public ArrayList<Alumno> cargar() throws IOException { ... }
  public void guardar(ArrayList<Alumno> alumnos) throws IOException { ... }
}
```

### Paso 3: usarlo desde `Main`
```java
AlumnoDAO alumnoDAO = new AlumnoDAO("alumnos.csv");
ArrayList<Alumno> alumnos = alumnoDAO.cargar();
// ... modificar ...
alumnoDAO.guardar(alumnos);
```

### Lo que NO hay que tocar
- `ManipuladorArchivos` ya hace su trabajo (leer/escribir lineas), funciona igual para alumnos.
- `Mascota` y `MascotaDAO` no se enteran que ahora existen alumnos.

> Esa es la ventaja de separar responsabilidades: agregar funcionalidad **suma** codigo, no obliga a modificar el que ya funciona.

## Como ejecutar

```bash
javac src/Main.java
java src/Main
```

Luego revisa el contenido de `mascotas.csv` para ver el cambio.
