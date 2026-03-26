SIT305 – Task 2.1P – Travel Companion App

The travel company app is an Android application created to perform travel related conversions. Users can convert between some different types of currency, fuel efficiency, distance, volume and temperature.

This application was developed using Android studio and Java as the primary language.

Features:

- Currency conversion – USD, GBP, AUD, JPY and EUR
- Fuel efficiency conversion – Miles per Gallon to Kilometres per Litre and vice versa
- Distance Conversion (Nautical Miles to Kilometres)
- Fuel Volume – Gallons to Litres
- Temperature conversion – Celsius, Fahrenheit, Kelvin
 
How it works:

1. User selects the category to convert
2. Available units are populated automatically, which the user selects which units to convert from and to.
3. User presses convert button
4. Result is displayed on the screen below

How to Run:

Clone or download project and open in Android studio. Build the project and run on selected emulator.

Additional notes:

- Fuel efficiency, distance and fuel conversions were broken down into three separate categories in addition to temperature and currency conversions for transparency and ease of understanding for the average user.

- Additional improvements were made to the conversion functionality, as rather than allow one way conversions the app will convert all of it’s given categories within each other e.g. all listed currencies can be converted to one another not just USD to the listed currencies.

This project utilises XML user interface - (LinearLayout, ScrollView, Spinner, EditText, Button, TextView).
Java is used for project, conversion logic is in separate functions for each category found in MainActivity.Java

