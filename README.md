\# Conversor de Divisas Rápido



\## 1. Descripción del proyecto



Aplicación de escritorio desarrollada en Java Swing que permite convertir cantidades de pesos mexicanos (MXN) a dólares estadounidenses (USD) y euros (EUR).



El programa cuenta con una interfaz gráfica sencilla, validaciones de entrada y manejo de eventos para facilitar su utilización.



\## 2. Datos académicos



\- \*\*Asignatura:\*\* Tópicos Avanzados de Programación

\- \*\*Clave:\*\* SCD-1027

\- \*\*Unidad:\*\* Unidad 1 - GUI (Java Swing)

\- \*\*Actividad:\*\* Caso de Uso de Recuperación - Conversor de Divisas Rápido

\- \*\*Alumno:\*\* Esparza Flores Fernanda Carolina

\- \*\*Docente:\*\* Luis Arturo Barajas Hernández

\- \*\*Periodo:\*\* 4to semestre



\## 3. Tecnologías utilizadas



\- Java.

\- Java Swing.

\- JFrame.

\- JPanel.

\- BorderLayout.

\- GridLayout.

\- JTextField.

\- JComboBox.

\- JLabel.

\- JButton.

\- ActionListener.

\- KeyListener.

\- JOptionPane.

\- NetBeans IDE.



\## 4. Características principales



\- Conversión de pesos mexicanos a dólares estadounidenses.

\- Conversión de pesos mexicanos a euros.

\- Selección de divisa mediante un JComboBox.

\- Conversión mediante el botón Convertir.

\- Conversión automática al presionar Enter.

\- Botón Limpiar para restablecer los campos.

\- Filtro de caracteres en el campo de monto.

\- Validación de campos vacíos.

\- Validación de cantidades negativas.

\- Manejo de excepciones mediante try-catch.

\- Mensajes de advertencia mediante JOptionPane.



\## 5. Tipos de cambio utilizados



Para esta actividad se utilizaron valores fijos de ejemplo:



| Divisa | Tipo de cambio |

|---|---:|

| USD | 18.00 MXN |

| EUR | 20.00 MXN |



\*\*Nota:\*\* Los tipos de cambio son valores didácticos establecidos para la práctica y no representan cotizaciones financieras en tiempo real.



\## 6. Estructura del proyecto



```text

ConversorDivisas/

│

├── src/

│   └── ConversorDivisas.java

│

├── nbproject/

├── build/

├── dist/

├── build.xml

├── README.md

│

└── evidencias/

&#x20;   ├── 01\_ventana\_principal.png

&#x20;   ├── 02\_conversion\_usd.png

&#x20;   ├── 03\_conversion\_eur.png

&#x20;   ├── 04\_validacion\_vacio.png

&#x20;   ├── 05\_validacion\_negativo.png

&#x20;   ├── 06\_validacion\_formato.png

&#x20;   └── 07\_limpiar.png

```



\## 7. Instrucciones de ejecución



1\. Abrir el proyecto en NetBeans IDE.

2\. Localizar el archivo `ConversorDivisas.java`.

3\. Ejecutar el proyecto mediante la opción Run Project o la tecla F6.

4\. Introducir una cantidad en pesos mexicanos.

5\. Seleccionar USD o EUR.

6\. Presionar el botón Convertir o la tecla Enter.

7\. Consultar el resultado mostrado en pantalla.



\## 8. Fórmula de conversión



La conversión se realiza mediante la siguiente fórmula:



\*\*Cantidad convertida = Monto en MXN / Tipo de cambio\*\*



Ejemplos:



\- 1000 MXN / 18.00 = 55.56 USD.

\- 1000 MXN / 20.00 = 50.00 EUR.



\## 9. Validaciones y manejo de errores



La aplicación contempla las siguientes situaciones:



\- Campo de monto vacío.

\- Cantidades negativas.

\- Caracteres no numéricos.

\- Formatos numéricos incorrectos.

\- Captura de excepciones mediante NumberFormatException y Exception.



Los errores se notifican mediante ventanas emergentes de JOptionPane.



\## 10. Evidencias de funcionamiento



Las capturas de pantalla del funcionamiento de la aplicación se encuentran en la carpeta `evidencias/`.



\## 11. Autor



Proyecto académico desarrollado para la asignatura Tópicos Avanzados de Programación (SCD-1027).

