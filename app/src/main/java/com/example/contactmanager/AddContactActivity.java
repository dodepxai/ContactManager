package com.example.contactmanager;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class AddContactActivity extends AppCompatActivity {

    private EditText edtName, edtPhone, edtEmail;
    private SharedPrefManager prefManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_contact);

        edtName = findViewById(R.id.edtName);
        edtPhone = findViewById(R.id.edtPhone);
        edtEmail = findViewById(R.id.edtEmail);
        Button btnSave = findViewById(R.id.btnSave);

        prefManager = new SharedPrefManager(this);

        btnSave.setOnClickListener(v -> {
            String name = edtName.getText().toString().trim();
            String phone = edtPhone.getText().toString().trim();
            String email = edtEmail.getText().toString().trim();

            if (!name.isEmpty() && !phone.isEmpty() && !email.isEmpty()) {
                ArrayList<Contact> list = prefManager.getContacts();
                list.add(new Contact(name, phone, email));
                prefManager.saveContacts(list);
                finish();
            }
        });
    }
}
