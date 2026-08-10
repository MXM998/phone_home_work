package com.example.phone_home_work;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class EditDeleteActivity extends AppCompatActivity {

    private EditText etName, etPhone;
    private DatabaseHelper dbHelper;
    private int contactId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_delete);

        dbHelper = new DatabaseHelper(this);
        etName = findViewById(R.id.etEditName);
        etPhone = findViewById(R.id.etEditPhone);
        Button btnUpdate = findViewById(R.id.btnUpdate);
        Button btnDelete = findViewById(R.id.btnDelete);

        contactId = getIntent().getIntExtra("ID", -1);
        etName.setText(getIntent().getStringExtra("NAME"));
        etPhone.setText(getIntent().getStringExtra("PHONE"));

        btnUpdate.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();

            if (!name.isEmpty() && !phone.isEmpty()) {
                dbHelper.updateContact(new Contact(contactId, name, phone));
                Toast.makeText(this, "تم التعديل بنجاح", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "يرجى ملء جميع الحقول", Toast.LENGTH_SHORT).show();
            }
        });

        btnDelete.setOnClickListener(v -> {
            Toast.makeText(this, "تم الحذف بنجاح", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}