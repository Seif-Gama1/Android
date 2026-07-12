package com.example.salaryestimator;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.util.HashMap;

public class MainActivity extends AppCompatActivity {
    private EditText yearsEdit;
    private Spinner jobSpinner;
    private Spinner countrySpinner;
    private Button estimateBtn;
    private TextView salaryText;

    private final HashMap<String, Double> baseSalaries = new HashMap<>();
    private final HashMap<String, Double> countryFactors = new HashMap<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        yearsEdit = findViewById(R.id.etExperience);
        jobSpinner = findViewById(R.id.spinnerJob);
        countrySpinner = findViewById(R.id.spinnerCountry);
        estimateBtn = findViewById(R.id.btnCalculate);
        salaryText = findViewById(R.id.tvResult);

        initializeSpinners();
        initializeSalaryData();
        estimateBtn.setOnClickListener(v -> estimateSalary());
    }

    private void initializeSpinners() {
        ArrayAdapter<CharSequence> jobs =
                ArrayAdapter.createFromResource(this,
                        R.array.jobs_array,  android.R.layout.simple_spinner_item);

        jobs.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        jobSpinner.setAdapter(jobs);

        ArrayAdapter<CharSequence> countries = ArrayAdapter.createFromResource(
                        this, R.array.countries_array,
                        android.R.layout.simple_spinner_item);

        countries.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        countrySpinner.setAdapter(countries);
    }

    private void initializeSalaryData() {
        baseSalaries.put("Software Engineer", 70000.0);
        baseSalaries.put("Teacher", 40000.0);
        baseSalaries.put("Doctor", 120000.0);
        baseSalaries.put("Sales Representative", 50000.0);
        baseSalaries.put("Graphic Designer", 45000.0);

        countryFactors.put("United States", 1.00);
        countryFactors.put("United Kingdom", 0.85);
        countryFactors.put("Germany", 0.90);
        countryFactors.put("India", 0.30);
        countryFactors.put("Nigeria", 0.25);
    }

    private void estimateSalary() {
        String input = yearsEdit.getText().toString().trim();
        if (input.isEmpty()) {
            salaryText.setText("Please enter your years of experience.");
            return;
        }

        int years = Integer.parseInt(input);
        String job = jobSpinner.getSelectedItem().toString();
        String country = countrySpinner.getSelectedItem().toString();

        double salary = baseSalaries.getOrDefault(job, 30000.0)
                        * countryFactors.getOrDefault(country, 0.5)
                        + years * 1000;

        salaryText.setText(String.format("Estimated Annual Salary\n$%,.0f", salary));
    }
}