# Currency or Unit Converter (Java Swing)

A practical desktop tool focused on **data transformation**.

## Features
- Conversion type selector (`JComboBox`): `Currency` or `Temperature`
- Unit selectors (`JComboBox`) for source and target units
- `Quick Calculate` button for instant conversion
- Input validation and error dialog for non-numeric values
- Clean, user-friendly layout with clear result output

## Concepts Used
- Java Swing UI
- `JComboBox` for dynamic unit selection
- Conditional logic for multiple conversion flows
- Error handling (`NumberFormatException`) for invalid user input

## Supported Conversions
- Currency: `USD`, `INR`, `EUR`, `GBP`, `JPY`
- Temperature: `Celsius`, `Fahrenheit`, `Kelvin`

## Run
1. Compile:
   ```bash
   javac ConverterApp.java
   ```
2. Execute:
   ```bash
   java ConverterApp
   ```

## CV Impact
Demonstrates practical UX design, data validation, and transformation logic in a real-world utility application.
