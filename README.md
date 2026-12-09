# PSP 2.1 — regresión múltiple

Aplicación Java 21 con ventana `JFileChooser`. Selecciona un TXT con filas históricas (`añadidas,reutilizadas,modificadas,horas`) y una fila de estimación (`añadidas,reutilizadas,modificadas`). Se aceptan comas, punto y coma, tabuladores o espacios; las líneas que comienzan con `#` son comentarios. Se requieren al menos cinco filas históricas.

## Ejecutar

Compilar, ejecutar pruebas y generar cobertura JaCoCo:

```sh
mvn clean verify
```

Ejecutar la aplicación:

```sh
java -jar target/psp-regression-1.0.0.jar
```

El selector permite elegir `datos/tabla-1.txt` o `datos/tabla-3.txt`. La cobertura HTML queda en `target/site/jacoco/index.html`. Jenkins ejecuta `mvn clean verify`; configura en Jenkins las herramientas `Java 21` y `Maven 3` con esos nombres.
