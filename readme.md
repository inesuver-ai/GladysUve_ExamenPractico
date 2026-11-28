# 🎮 Buscaminas

Proyecto del juego Buscaminas desarrollado en Java siguiendo la arquitectura **MVC (Modelo-Vista-Controlador)**.

## 📋 Descripción
Implementación del clásico juego Buscaminas con las siguientes funcionalidades:
- Tablero de 10x10 casillas con 10 minas
- Descubrir casillas y ver el número de minas adyacentes
- Colocar/retirar banderas
- Detección automática de áreas vacías
- Sistema de puntuación del jugador
- Guardado y carga de partidas

## 📂 Estructura del Proyecto

Buscaminas

Proyecto del juego Buscaminas desarrollado en Java siguiendo la arquitectura **MVC (Modelo-Vista-Controlador)**.

##  Descripción
Implementación del clásico juego Buscaminas con las siguientes funcionalidades:
- Tablero de 10x10 casillas con 10 minas
- Descubrir casillas y ver el número de minas adyacentes
- Colocar/retirar banderas
- Detección automática de áreas vacías
- Sistema de puntuación del jugador
- Guardado y carga de partidas

##  Estructura del Proyecto
Buscaminas/
├── src/
│   ├── excepciones/     # Excepciones personalizadas
│   │   ├── CasillaDescubierta.java
│   │   ├── CoordenadasInvalidas.java
│   │   └── MinaEncontrada.java
│   ├── modelo/          # Lógica del negocio
│   │   ├── Casilla.java
│   │   ├── Jugador.java
│   │   └── Tablero.java
│   ├── vista/           # Interfaz con el usuario
│   │   └── ConsolaVista.java
│   ├── controlador/     # Coordinación
│   │   └── JuegoControlador.java
│   ├── persistencia/    # Guardado de datos
│   │   └── GestorPersistencia.java
│   └── Main.java        # Punto de entrada
├── README.md
└── .gitignore

##  Cómo ejecutar el proyecto

### Requisitos previos
- Java JDK 11 o superior
- Eclipse IDE (o cualquier IDE compatible con Java)

### Pasos
1. Clona o descarga este repositorio
2. Importa el proyecto en Eclipse: `File → Import → Existing Projects into Workspace`
3. Ejecuta el archivo `Main.java` (clic derecho → **Run As → Java Application**)

##  Instrucciones del juego
- Ingresa coordenadas con **letra de fila + número de columna** (ej: `A3`, `C7`)
- Para poner/quitar una bandera, agrega una **B** al final (ej: `A3 B`)
- Escribe **`SALIR`** para guardar y salir del juego
- ¡Descubre todas las casillas seguras sin tocar ninguna mina para ganar!


