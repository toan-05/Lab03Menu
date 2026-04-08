package com.example.lab03menu;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class Bai1Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bai1);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_bai1, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        
        if (id == R.id.menu_add) {
            showToast("Add clicked");
            return true;
        } else if (id == R.id.menu_settings) {
            showToast("Settings clicked");
            return true;
        } else if (id == R.id.menu_refresh) {
            showToast("Refresh clicked");
            return true;
        } else if (id == R.id.menu_select_album) {
            showToast("Select album clicked");
            return true;
        } else if (id == R.id.menu_phone) {
            showToast("Contact -> Phone clicked");
            return true;
        } else if (id == R.id.menu_email) {
            showToast("Contact -> Email clicked");
            return true;
        }
        
        return super.onOptionsItemSelected(item);
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}