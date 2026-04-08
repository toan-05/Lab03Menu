package com.example.lab03menu;

import android.app.Dialog;
import android.graphics.Color;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;

public class Bai2Activity extends AppCompatActivity {

    private ConstraintLayout mainLayout;
    private Button btnLogin, btnChooseBg;
    private TextView tvShowMenu;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bai2);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        mainLayout = findViewById(R.id.main_layout);
        btnLogin = findViewById(R.id.btn_login);
        btnChooseBg = findViewById(R.id.btn_choose_bg);
        tvShowMenu = findViewById(R.id.tv_show_menu);

        // Logic 1: Custom Dialog
        btnLogin.setOnClickListener(v -> showLoginDialog());

        // Logic 2: Context Menu (đổi màu nền)
        registerForContextMenu(btnChooseBg);
        btnChooseBg.setOnClickListener(v -> openContextMenu(v));

        // Logic 3: Popup Menu
        tvShowMenu.setOnClickListener(this::showPopupMenu);
    }

    // Logic 4: Option Menu (đa cấp)
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_bai2, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        showToast(item.getTitle() + " clicked");
        return super.onOptionsItemSelected(item);
    }

    // Xử lý Context Menu
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        getMenuInflater().inflate(R.menu.context_menu, menu);
        menu.setHeaderTitle("Chọn màu nền");
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.color_red) mainLayout.setBackgroundColor(Color.RED);
        else if (id == R.id.color_green) mainLayout.setBackgroundColor(Color.GREEN);
        else if (id == R.id.color_blue) mainLayout.setBackgroundColor(Color.BLUE);
        else if (id == R.id.color_white) mainLayout.setBackgroundColor(Color.WHITE);
        return super.onContextItemSelected(item);
    }

    // Xử lý Popup Menu
    private void showPopupMenu(View view) {
        PopupMenu popup = new PopupMenu(this, view);
        popup.getMenuInflater().inflate(R.menu.popup_menu, popup.getMenu());
        popup.setOnMenuItemClickListener(item -> {
            showToast(item.getTitle().toString() + " clicked");
            return true;
        });
        popup.show();
    }

    // Xử lý Custom Dialog
    private void showLoginDialog() {
        Dialog dialog = new Dialog(this);
        dialog.setContentView(R.layout.dialog_login_custom);
        dialog.setCancelable(true);

        EditText edtUser = dialog.findViewById(R.id.edt_username_dialog);
        Button btnLoginDialog = dialog.findViewById(R.id.btn_login_dialog);
        Button btnCancelDialog = dialog.findViewById(R.id.btn_cancel_dialog);

        btnLoginDialog.setOnClickListener(v -> {
            showToast("Chào mừng " + edtUser.getText().toString());
            dialog.dismiss();
        });
        btnCancelDialog.setOnClickListener(v -> dialog.dismiss());

        dialog.show();
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}