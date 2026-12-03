# Sistema de Tasación y Gestión de Inmuebles

## Descripción

Este proyecto consiste en un sistema desarrollado en Java que permite administrar y calcular la tasación comercial de diferentes tipos de propiedades inmobiliarias.

Mediante programación orientada a objetos, se implementa una clase principal `Inmueble` y tres clases derivadas: `Casa`, `Departamento` y `LocalComercial`.

Cada tipo de propiedad utiliza criterios específicos para calcular su valor, considerando factores como la superficie, la cantidad de plantas, el piso, las expensas, la zonificación y la presencia de una vidriera a la calle.

El programa genera fichas individuales de cada inmueble y realiza un análisis general de la cartera de propiedades.

## Funcionamiento del programa

El sistema realiza las siguientes operaciones:

1. Crea una cartera con cinco propiedades inmobiliarias.
2. Calcula la tasación comercial de cada inmueble.
3. Aplica los incrementos y descuentos correspondientes según el tipo de propiedad.
4. Calcula el valor estimado por metro cuadrado.
5. Muestra una ficha detallada de cada inmueble.
6. Calcula la tasación total de la cartera.
7. Obtiene el valor promedio de las propiedades.
8. Identifica el inmueble con la mayor tasación comercial.

## Clases principales

### 1. Inmueble.java

Es la clase base del sistema. Contiene los atributos comunes a todas las propiedades:

- `direccion`: ubicación del inmueble.
- `superficieMetros2`: superficie de la propiedad en metros cuadrados.
- `precioBase`: precio de referencia de mercado por metro cuadrado.

Sus principales métodos son:

- `calcularTasacion()`: calcula el valor comercial multiplicando la superficie por el precio base.
- `calcularValorPorM2()`: obtiene el valor de tasación por metro cuadrado.
- `getTipo()`: devuelve el tipo general de inmueble.
- `mostrarFicha()`: presenta los datos y la tasación de la propiedad.

### 2. Casa.java

Hereda de `Inmueble` y representa propiedades residenciales tipo casa.

Atributos adicionales:

- `superficiePatioM2`: superficie del patio.
- `cantidadPlantas`: cantidad de plantas de la vivienda.

Su cálculo de tasación contempla:

- Un incremento del 4 % por cada planta adicional.
- Una valorización del patio equivalente al 50 % del precio base por metro cuadrado.

Además, establece un mínimo de una planta mediante `Math.max()`.

### 3. Departamento.java

Hereda de `Inmueble` y representa departamentos ubicados en edificios.

Atributos adicionales:

- `expensasMensuales`: costo mensual de mantenimiento.
- `piso`: altura en la que se encuentra el departamento.

Su cálculo de tasación contempla:

- Un incremento del 1 % por cada piso, hasta un máximo de 20 pisos valorizados.
- Un descuento correspondiente a cinco años de expensas mensuales.

### 4. LocalComercial.java

Hereda de `Inmueble` y representa propiedades destinadas a actividades comerciales.

Atributos adicionales:

- `vidrieraCalle`: indica si el local posee vidriera a la calle.
- `zonificacion`: clasificación de la zona donde se encuentra.

Aplica los siguientes factores de valorización:

| Zonificación | Factor |
|---|---:|
| CENTRAL | 1,40 |
| MIXTA | 1,15 |
| RESIDENCIAL u otra | 1,00 |

También aplica un incremento adicional del 10 % cuando el local posee vidriera a la calle.

### 5. Main.java

Contiene el método principal y ejecuta la simulación.

Crea una cartera de cinco propiedades:

- Lote ubicado en Ruta 7 km 12.
- Casa ubicada en Calle Falsa 742.
- Departamento ubicado en Av. Central 1500, 8°B.
- Local comercial ubicado en Peatonal Comercio 120.
- Local comercial ubicado en Calle Norte 880.

Luego recorre el arreglo de tipo `Inmueble`, muestra las fichas de cada propiedad y calcula los indicadores generales de la cartera.

## Resultados esperados

La ejecución del programa produce los siguientes valores:

| Propiedad | Tasación comercial |
|---|---:|
| Lote Ruta 7 km 12 | US$150.000,00 |
| Casa Calle Falsa 742 | US$337.200,00 |
| Departamento Av. Central 1500, 8°B | US$142.200,00 |
| Local Peatonal Comercio 120 | US$173.250,00 |
| Local Calle Norte 880 | US$124.200,00 |

### Resumen de la cartera

- Propiedades en cartera: **5**.
- Tasación total: **US$926.850,00**.
- Tasación promedio: **US$185.370,00**.
- Propiedad con mayor tasación: **Casa Calle Falsa 742**.
- Valor de la mayor tasación: **US$337.200,00**.

## Conceptos de programación aplicados

- **Herencia:** las clases `Casa`, `Departamento` y `LocalComercial` heredan de `Inmueble`.
- **Encapsulamiento:** utilización de atributos protegidos y privados junto con métodos getters.
- **Polimorfismo:** almacenamiento de diferentes tipos de propiedades en un arreglo de tipo `Inmueble`.
- **Sobrescritura de métodos:** implementación personalizada de `getTipo()`, `calcularTasacion()` y `mostrarFicha()`.
- **Abstracción:** centralización de las características y comportamientos comunes en la clase principal.
- **Estructuras de control:** utilización de ciclos y condicionales para recorrer y comparar propiedades.
- **Operaciones matemáticas:** aplicación de porcentajes, factores de valorización y descuentos.
- **Arreglos de objetos:** almacenamiento y administración de diferentes inmuebles.

## Tecnologías utilizadas

- Lenguaje: Java.
- Entorno de desarrollo: IntelliJ IDEA.
- Programación orientada a objetos.

## Ejecución del proyecto

<img width="557" height="759" alt="image" src="https://github.com/user-attachments/assets/37ea4e78-5e8a-4c80-856c-9c86bbf12faf" />

## Estructura del proyecto

```text
SistemaTasacionInmuebles/
├── src/
│   ├── Inmueble.java
│   ├── Casa.java
│   ├── Departamento.java
│   ├── LocalComercial.java
│   └── Main.java
└── README.md
```

## Objetivo del ejercicio

Aplicar los conceptos fundamentales de programación orientada a objetos mediante un sistema de tasación inmobiliaria, utilizando herencia, polimorfismo, encapsulamiento y sobrescritura de métodos.

Además, practicar la implementación de cálculos específicos para diferentes tipos de propiedades y la comparación de objetos mediante arreglos.

## Autor

Proyecto académico desarrollado como práctica de programación en Java.
