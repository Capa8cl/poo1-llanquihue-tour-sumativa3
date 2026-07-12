![Duoc UC](https://www.duoc.cl/wp-content/uploads/2022/09/logo-0.png)

# 🧠 Semana 8 | Actividad Sumativa 3: Interfaces e integración con colecciones genéricas

# 🌲 Sistema de Gestión - Llanquihue Tour

## 👤 Autor del proyecto

- **Nombre completo:** Fabrizio Fernandini
- **Ramo:** Desarrollo Orientado a Objetos I
- **Sección:** 005A
- **Carrera:** Analista Programador Computacional
- **Sede:** Campus Virtual

---

## 📝 Descripción del Sistema

Llanquihue Tour es una aplicación desarrollada en Java diseñada para resolver las dificultades
administrativas de una agencia de turismo en la Región de Los Lagos.

Esta versión del sistema integra una arquitectura basada en interfaces y polimorfismo,
utilizando el contrato Registrable para unificar el comportamiento de diversas entidades bajo
una misma colección dinámica (ArrayList<Registrable>). Asimismo, incorpora una interfaz gráfica
(GUI) funcional que permite al personal administrativo realizar ingresos de datos y consultas de
manera intuitiva, diferenciando la lógica de negocio mediante la validación de tipos con el operador
instanceof para garantizar una gestión flexible y mantenible.

---

## 🧱 Estructura que usa actualmente la entrega de esta semana.

```plaintext
src/main/java/cl/llanquihuetour/
└── 📁 src/
    └── 📁 main/
        └── 📁 java/
            └── 📁 cl/
                └── 📁 llanquihuetour/
                    ├── 📁 data/
                    │   └── 📄 GestorEntidades.java
                    ├── 📁 model/
                    │   ├── 📄 ColaboradorExterno.java
                    │   ├── 📄 GuiaTuristico.java
                    │   ├── 📄 Persona.java
                    │   ├── 📄 Registrable.java
                    │   └── 📄 Vehiculo.java
                    ├── 📁 ui/
                    │   ├── 📄 Main.java
                    │   └── 📁 VentanaRegistros/
                    │       ├── 📄 VentanaRegistros.java
                    │       └── 📄 VentanaRegistros.form
                    └── 📁 util/
                        ├── 📄 RutInvalidoException.java
                        └── 📄 ValidadorRut.java
```

## 🧱 Estructura general del proyecto

```plaintext
src/main/java/cl/llanquihuetour/
├── 📁 src/main/java/cl/llanquihuetour/
│   ├── 📁 ui/         # Main: Punto de entrada para ejecutar las pruebas.
│   ├── 📁 model/      # Entidades de dominio, clases base y relaciones de composición.
│   ├── 📁 service/    # Lógica de negocio, procesamiento y persistencia del archivo CSV.
│   ├── 📁 data/       # Este paquete actúa como la capa de gestión de datos del sistema.
│   └── 📁 util/       # Librería personalizada de validaciones y excepciones propias.
├── 📄 pom.xml         # Archivo de configuración de dependencias de Maven.
└── 📄 tours.csv       # Archivo plano con los registros de los tours.
```

## 🧱 Estructura detallada de paquetes y clases

```plaintext
src/main/java/cl/llanquihuetour/
└── 📁 src/
    └── 📁 main/
        └── 📁 java/
            └── 📁 cl/
                └── 📁 llanquihuetour/
                    ├── 📁 data/
                    │   ├── 📄 GestorEntidades.java
                    │   └── 📄 GestorServicios.java
                    ├── 📁 model/
                    │   ├── 📄 Cliente.java
                    │   ├── 📄 ColaboradorExterno.java
                    │   ├── 📄 Direccion.java
                    │   ├── 📄 Empleado.java
                    │   ├── 📄 ExcursionCultural.java
                    │   ├── 📄 GuiaTuristico.java
                    │   ├── 📄 Operador.java
                    │   ├── 📄 PaseoLacustre.java
                    │   ├── 📄 Persona.java
                    │   ├── 📄 Proveedor.java
                    │   ├── 📄 Registrable.java
                    │   ├── 📄 Rut.java
                    │   ├── 📄 RutaGastronomica.java
                    │   ├── 📄 ServicioTuristico.java
                    │   ├── 📄 Tour.java
                    │   └── 📄 Vehiculo.java
                    ├── 📁 service/
                    │   └── 📄 GestorDatos.java
                    ├── 📁 ui/
                    │   ├── 📄 Main.java
                    │   └── 📁 VentanaRegistros/
                    │       ├── 📄 VentanaRegistros.java
                    │       └── 📄 VentanaRegistros.form
                    └── 📁 util/
                        ├── 📄 NumeroInvalidoException.java
                        ├── 📄 RutInvalidoException.java
                        ├── 📄 TextoVacioException.java
                        ├── 📄 ValidadorNumeros.java
                        ├── 📄 ValidadorRut.java
                        └── 📄 ValidadorTextos.java
```

---

## 🚀 Instrucciones de Ejecución

### 🛠️ Prerrequisitos

* Tener instalado **Java JDK 17, 21 o superior (Desarrollado y testeado en JDK 26)**.
* Un IDE compatible (se recomienda IntelliJ IDEA).

## 🚀 Instrucciones para ejecutar Main

1. Asegúrese de estar en la rama correspondiente a la Semana actual.
2. Abra el proyecto en su IDE (IntelliJ IDEA recomendado).
3. Navegue hasta la clase cl.llanquihuetour.ui.Main.
4. Haga clic derecho sobre la clase Main.java y seleccione Run 'Main.main()'.

Ejecute el método main.

## Repositorio

```bash
https://github.com/Capa8cl/poo1-llanquihue-tour-sumativa3.git
```

---
© Duoc UC | Escuela de Informática y Telecomunicaciones | Semana 8