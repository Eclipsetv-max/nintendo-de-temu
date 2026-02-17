# Nintendo NSP Launcher (Java)

Aplicación de ejemplo en Java (Swing) para:

- Añadir juegos con extensión `.nsp` desde una interfaz gráfica.
- Mostrar una lista de juegos añadidos.
- Intentar lanzar el juego seleccionado usando un emulador externo instalado en tu sistema (por ejemplo, Ryujinx o Yuzu).

> ⚠️ Este proyecto **no implementa** emulación de Nintendo por sí mismo. Solo actúa como lanzador de archivos hacia un emulador externo compatible.

## Requisitos

- Java 17+
- Maven 3.9+
- Un emulador compatible instalado localmente

## Ejecutar

```bash
mvn clean package
java -jar target/nintendo-launcher-1.0.0.jar
```

## Flujo de uso

1. Clic en **Añadir juego (.nsp)**.
2. Seleccionar archivo `.nsp`.
3. Clic en **Jugar juego seleccionado**.
4. Indicar ruta del ejecutable del emulador cuando se solicite.

## Notas

- La carga y ejecución real del juego depende totalmente del emulador externo.
- Debes usar tus propios respaldos legales y respetar la legislación local.
