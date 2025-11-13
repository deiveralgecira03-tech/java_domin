# Semana 01 - Introducción al Paradigma Orientado a Objetos

**Estudiante:** Deiver Stip Algecira Valero  
**Ficha:** 3228973A  
**Dominio Asignado:** Empresa de Domicilios **"Entregas Express"**

---

## 📚 Tabla de Contenidos
1. [Contexto del Dominio](#contexto-del-dominio)
2. [Descripción del Proyecto](#descripción-del-proyecto)
3. [Clases del Proyecto](#clases-del-proyecto)
    - [Clase `Main`](#clase-main)
    - [Clase `Principal`](#clase-principal)
    - [Clase `Secundaria`](#clase-secundaria)
4. [Conceptos Aplicados](#conceptos-aplicados)
5. [Conclusión](#conclusión)
6. [Sugerencias de Mejora](#sugerencias-de-mejora)

---

## Contexto del Dominio

**Tipo de Negocio:** Empresa de Domicilios  
**Nombre Comercial:** Entregas Express  
**Ubicación:** Bogotá, Kennedy  
**Especialidad:** Servicio de mensajería, domicilios de restaurantes y paquetería urbana

###  Descripción Breve
Entregas Express es una empresa de logística que ofrece servicios de domicilios y mensajería urbana.  
Trabaja con alianzas de restaurantes, tiendas y clientes corporativos.  
Cuenta con **50 domiciliarios en moto**, una aplicación móvil para seguimiento en tiempo real y una central de despacho.  
Realiza aproximadamente **800 entregas diarias**.

---

##  Descripción del Proyecto

El proyecto tiene como propósito aplicar los **principios básicos de la Programación Orientada a Objetos (POO)** en Java,  
simulando la operación de una empresa de domicilios real.

Se desarrollaron **tres clases principales** que representan diferentes aspectos del sistema:

- **`Main`** → Modela al domiciliario o repartidor.
- **`Principal`** → Modela el servicio o entrega que realiza la empresa.
- **`Secundaria`** → Representa una versión alternativa del domiciliario, enfocada en las entregas diarias.

---

## Clases del Proyecto

### Clase `Main`

Esta clase representa al **empleado domiciliario**.  
Permite registrar entregas, consultar su rendimiento y mostrar la información personal.

**Atributos principales**
- `id` → Identificador único del empleado.
- `nombre` → Nombre del domiciliario.
- `placaMoto` → Placa del vehículo asignado.
- `telefono` → Número de contacto.
- `entregasRealizadas` → Contador de entregas completadas.

**Métodos destacados**
- `registrarEntrega()` → Incrementa el número de entregas y muestra un mensaje en consola.
- `esEficiente()` → Retorna `true` si el domiciliario ha realizado **15 o más entregas**.
- `mostrarInformacion()` → Muestra todos los datos del empleado.

---

###  Clase 
`Principal`
Esta clase modela un **servicio de domicilio específico**, incluyendo los datos del pedido, la distancia y el cálculo del costo total.

**Atributos principales**
- `codigoServicio` → Código único del servicio.
- `direccionEntrega` → Dirección de destino.
- `nombreCliente` → Cliente o negocio solicitante.
- `distanciaKm` → Distancia estimada del recorrido.
- `tarifaBase` → Valor inicial del servicio.
- `completado` → Estado del pedido (pendiente o finalizado).

**Constante**
- `COSTO_POR_KM = 1500.0` → Valor adicional por cada kilómetro recorrido.

**Métodos destacados**
- `mostrarDetalles()` → Imprime toda la información del pedido.
- `calcularCostoTotal()` → Retorna el valor total sumando la tarifa base más el costo por distancia.
- `setCompletado(boolean estado)` → Cambia el estado del servicio.

**Flujo en `main()`**
1. Crear un objeto `Principal entrega1`.
2. Mostrar detalles del servicio.
3. Calcular e imprimir el costo total.
4. Cambiar estado a "COMPLETADO" y volver a mostrar los datos actualizados.

---

###  Clase `Secundaria`

Es una versión alternativa del modelo de **domiciliario**, enfocada en el **registro de entregas diarias**.

**Atributos principales**
- `idEmpleado`, `nombre`, `placaMoto`, `telefono` → Datos personales y del vehículo.
- `entregasDia` → Contador de entregas realizadas durante la jornada.

**Métodos destacados**
- `mostrarInformacion()` → Muestra los datos del domiciliario.
- `registrarEntrega()` → Incrementa el contador de entregas diarias.
- `esEficiente()` → Retorna `true` si el empleado cumple o supera 15 entregas diarias.

---

## ⚙ Conceptos Aplicados

| Concepto | Descripción |
|-----------|--------------|
| **Encapsulamiento** | Los atributos se mantienen privados y se acceden mediante métodos. |
| **Constructores** | Se usan para inicializar objetos con valores predefinidos. |
| **Métodos** | Cada clase contiene métodos específicos que reflejan sus responsabilidades. |
| **Constantes** | Valores fijos como `COSTO_POR_KM` evitan errores en cálculos repetitivos. |
| **Responsabilidad única (SRP)** | Cada clase tiene una tarea concreta (empleado, servicio, control de entregas). |
| **Pruebas por consola** | El método `main()` permite comprobar el funcionamiento del sistema. |

---

##  Conclusión

Este proyecto demuestra cómo la **Programación Orientada a Objetos** mejora la **organización, reutilización y mantenimiento** del código.  
Cada clase representa una parte esencial del flujo de trabajo de la empresa **Entregas Express**,  
desde la gestión de empleados hasta el cálculo de tarifas por entrega.

De esta forma, se construye una simulación funcional de una empresa real,  
aplicando principios clave del paradigma como **encapsulamiento, modularidad y abstracción**.

---

##  Sugerencias de Mejora

- Implementar **interfaces** (por ejemplo, `IDomiciliario`) para unificar comportamientos entre clases.
- Agregar **validaciones** (como distancias negativas o valores de tarifa incorrectos).
- Crear una clase `Despachador` para gestionar la asignación de pedidos.
- Incorporar **persistencia de datos** (archivos o base de datos) para registrar entregas.
- Añadir **pruebas unitarias** con JUnit para validar métodos clave (`esEficiente()`, `calcularCostoTotal()`).

---

 **Autor:** Deiver Stip Algecira Valero  
 **Versión:** Semana 01 – SENA, 2025  
 **Programa de Formación:** Análisis y Desarrollo de Software
