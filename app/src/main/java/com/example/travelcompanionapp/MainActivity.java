package com.example.travelcompanionapp;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

 // Connect variables and elements in main xml
 private EditText valueInput;
 private Spinner categorySpinner;
 private Spinner fromUnitSpinner;
 private Spinner toUnitSpinner;
 private Button convertButton;
 private TextView resultText;

 @Override
 protected void onCreate(Bundle savedInstanceState) {
  super.onCreate(savedInstanceState);
  setContentView(R.layout.activity_main);

  // Connect Java variables to the actual views on screen
  valueInput = findViewById(R.id.valueInput);
  categorySpinner = findViewById(R.id.categorySpinner);
  fromUnitSpinner = findViewById(R.id.fromUnitSpinner);
  toUnitSpinner = findViewById(R.id.toUnitSpinner);
  convertButton = findViewById(R.id.convertButton);
  resultText = findViewById(R.id.resultText);

  // Set up the dropdowns and button
  setCategorySpinner();
  setConvertButton();
 }

 // Set up the main category dropdowns (Currency etc., should be five total for now)
 private void setCategorySpinner() {
  ArrayAdapter<CharSequence> categoryAdapter = ArrayAdapter.createFromResource(
          this,
          R.array.categories_array,
          android.R.layout.simple_spinner_item
  );

  categoryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
  categorySpinner.setAdapter(categoryAdapter);

  // Load the correct unit options for the default category
  updateUnitSpinners(categorySpinner.getSelectedItem().toString());

  // When the category changes, update the unit dropdowns accordingly
  categorySpinner.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
   @Override
   public void onItemSelected(android.widget.AdapterView<?> parent, android.view.View view, int position, long id) {
    String selectedCategory = parent.getItemAtPosition(position).toString();

    updateUnitSpinners(selectedCategory);

    // Reset result text when user changes category
    resultText.setText(getString(R.string.result_placeholder));
   }

   @Override
   public void onNothingSelected(android.widget.AdapterView<?> parent) {}
  });
 }

 // Update the "From" and "To" spinners based on selected category
 private void updateUnitSpinners(String category) {
  int unitArrayId;

  // Choose which array of units to use
  switch (category) {
   case "Currency":
    unitArrayId = R.array.currency_array;
    break;
   case "Fuel Efficiency":
    unitArrayId = R.array.fuel_efficiency_array;
    break;
   case "Distance":
    unitArrayId = R.array.distance_array;
    break;
   case "Fuel Volume":
    unitArrayId = R.array.volume_array;
    break;
   case "Temperature":
    unitArrayId = R.array.temperature_array;
    break;
   default:
    return;
  }

  // Create adapter using the chosen array
  ArrayAdapter<CharSequence> unitAdapter = ArrayAdapter.createFromResource(
          this,
          unitArrayId,
          android.R.layout.simple_spinner_item
  );

  unitAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

  fromUnitSpinner.setAdapter(unitAdapter);
  toUnitSpinner.setAdapter(unitAdapter);
 }

 // Handles what happens when the convert button is pressed
 private void setConvertButton() {
  convertButton.setOnClickListener(v -> {

   String enteredText = valueInput.getText().toString().trim();

   // Check if input is empty (USE TOAST)
   if (enteredText.isEmpty()) {
    Toast.makeText(this, "Please enter a value", Toast.LENGTH_SHORT).show();
    return;
   }

   double valueToConvert;

   // (try) convert the input to a number
   try {
    valueToConvert = Double.parseDouble(enteredText);
   } catch (NumberFormatException e) {
    Toast.makeText(this, "Invalid number", Toast.LENGTH_SHORT).show();
    return;
   }

   String selectedCategory = categorySpinner.getSelectedItem().toString();
   String fromUnit = fromUnitSpinner.getSelectedItem().toString();
   String toUnit = toUnitSpinner.getSelectedItem().toString();

   // Only temperature allows negative values
   if (!selectedCategory.equals("Temperature") && valueToConvert < 0) {
    Toast.makeText(this, "Negative values are only allowed for temperature", Toast.LENGTH_SHORT).show();
    return;
   }

   // Perform the conversion
   double convertedValue = convertValue(selectedCategory, fromUnit, toUnit, valueToConvert);

   // Display result
   resultText.setText(String.format(
           Locale.getDefault(),
           "Result: %.2f %s",
           convertedValue, toUnit
   ));
  });
 }

 // Choose which conversion to use based on category
 private double convertValue(String category, String fromUnit, String toUnit, double value) {

  // No conversion needed if units are the same
  if (fromUnit.equals(toUnit)) return value;

  switch (category) {
   case "Currency":
    return convertCurrency(fromUnit, toUnit, value);
   case "Fuel Efficiency":
    return convertFuelEfficiency(fromUnit, toUnit, value);
   case "Distance":
    return convertDistance(fromUnit, toUnit, value);
   case "Fuel Volume":
    return convertFuelVolume(fromUnit, toUnit, value);
   case "Temperature":
    return convertTemperature(fromUnit, toUnit, value);
   default:
    return value;
  }
 }

 // Currency conversion using USD as a base. Needs to be two steps for different currency
 private double convertCurrency(String fromUnit, String toUnit, double value) {

  double usd;

  // Convert input into USD first
  switch (fromUnit) {
   case "USD": usd = value; break;
   case "AUD": usd = value / 1.55; break;
   case "EUR": usd = value / 0.92; break;
   case "JPY": usd = value / 148.50; break;
   case "GBP": usd = value / 0.78; break;
   default: return value;
  }

  // Convert from USD to the target currency
  switch (toUnit) {
   case "USD": return usd;
   case "AUD": return usd * 1.55;
   case "EUR": return usd * 0.92;
   case "JPY": return usd * 148.50;
   case "GBP": return usd * 0.78;
   default: return value;
  }
 }

 // Fuel efficiency conversion (use mpg as base)
 private double convertFuelEfficiency(String fromUnit, String toUnit, double value) {
  double mpg = fromUnit.equals("mpg") ? value : value / 0.425;
  return toUnit.equals("mpg") ? mpg : mpg * 0.425;
 }

 // Distance conversion (nautical miles as base)
 private double convertDistance(String fromUnit, String toUnit, double value) {
  double nm = fromUnit.equals("Nautical Mile") ? value : value / 1.852;
  return toUnit.equals("Nautical Mile") ? nm : nm * 1.852;
 }

 // Fuel volume conversion (gallons as base)
 private double convertFuelVolume(String fromUnit, String toUnit, double value) {
  double gallon = fromUnit.equals("Gallon (US)") ? value : value / 3.785;
  return toUnit.equals("Gallon (US)") ? gallon : gallon * 3.785;
 }

 // Temperature conversion (celsius as base)
 private double convertTemperature(String fromUnit, String toUnit, double value) {

  double c;

  // Convert to celsius first
  switch (fromUnit) {
   case "Celsius": c = value; break;
   case "Fahrenheit": c = (value - 32) / 1.8; break;
   case "Kelvin": c = value - 273.15; break;
   default: return value;
  }

  // Convert from celsius to target unit
  switch (toUnit) {
   case "Celsius": return c;
   case "Fahrenheit": return (c * 1.8) + 32;
   case "Kelvin": return c + 273.15;
   default: return value;
  }
 }
}