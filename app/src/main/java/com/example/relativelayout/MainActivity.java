package com.example.relativelayout;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText kodePesantren, nis, password;
    Button btnMasuk;
    TextView lupaPassword, hapusRiwayat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inisialisasi komponen
        kodePesantren = findViewById(R.id.kodePesantren);
        nis = findViewById(R.id.nis);
        password = findViewById(R.id.password);
        btnMasuk = findViewById(R.id.btnMasuk);
        lupaPassword = findViewById(R.id.lupaPassword);
        hapusRiwayat = findViewById(R.id.hapusRiwayat);

        // Event tombol Masuk
        btnMasuk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String kode = kodePesantren.getText().toString().trim();
                String nomor = nis.getText().toString().trim();
                String pass = password.getText().toString().trim();

                if (TextUtils.isEmpty(kode)) {
                    kodePesantren.setError("Kode Pesantren wajib diisi");
                    kodePesantren.requestFocus();
                    return;
                }

                if (TextUtils.isEmpty(nomor)) {
                    nis.setError("Nomor Induk wajib diisi");
                    nis.requestFocus();
                    return;
                }

                if (TextUtils.isEmpty(pass)) {
                    password.setError("Password wajib diisi");
                    password.requestFocus();
                    return;
                }

                // Simulasi login
                Toast.makeText(MainActivity.this, "Login berhasil (dummy)", Toast.LENGTH_SHORT).show();
            }
        });

        // Event lupa password
        lupaPassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(MainActivity.this, "Fitur lupa password", Toast.LENGTH_SHORT).show();
            }
        });

        // Event hapus riwayat
        hapusRiwayat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                kodePesantren.setText("");
                nis.setText("");
                password.setText("");
                Toast.makeText(MainActivity.this, "Data berhasil dihapus", Toast.LENGTH_SHORT).show();
            }
        });
    }
}