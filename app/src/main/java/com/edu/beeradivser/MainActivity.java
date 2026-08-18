package com.edu.beeradivser;

import android.os.Bundle;
import android.view.View;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void onClickFindService(View view) {

        TextView services = (TextView) findViewById(R.id.services);

        Spinner category = (Spinner) findViewById(R.id.category);

        String selectedCategory = String.valueOf(category.getSelectedItem());

        EducationExpert educationExpert = new EducationExpert();

        List<String> servicesList = educationExpert.getServices(selectedCategory);

        StringBuilder servicesRecommended = new StringBuilder();

        for (String service : servicesList) {
            servicesRecommended.append(service).append("\n");
        }

        services.setText(servicesRecommended.toString());
    }
}