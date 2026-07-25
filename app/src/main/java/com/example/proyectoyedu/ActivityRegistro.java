package com.example.proyectoyedu;

import android.content.Intent;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.UnderlineSpan;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ActivityRegistro extends AppCompatActivity {

    private EditText txtNombre, txtCorreoRegistro, txtContraRegistro, txtConfirmarContra;
    private Button btnRegistrarse;
    private TextView txtIniciarSesion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_registro);

        // Vincular vistas
        txtNombre = findViewById(R.id.txtNombre);
        txtCorreoRegistro = findViewById(R.id.txtCorreoRegistro);
        txtContraRegistro = findViewById(R.id.txtContraRegistro);
        txtConfirmarContra = findViewById(R.id.txtConfirmarContra);
        btnRegistrarse = findViewById(R.id.btnRegistrarse);
        txtIniciarSesion = findViewById(R.id.txtIniciarSesion);

        // Aplicar formato a "Inicia sesión"
        aplicarFormatoTexto(txtIniciarSesion, "¿Ya tienes cuenta? Inicia sesión", "Inicia sesión");

        // Click listener para "Inicia sesión"
        txtIniciarSesion.setOnClickListener(v -> {
            Intent intent = new Intent(ActivityRegistro.this, MainActivity.class);
            startActivity(intent);
            finish();
        });

        // Click listener para "Registrarse"
        btnRegistrarse.setOnClickListener(v -> {
            if (validarCampos()) {
                // Aquí va la lógica de registro
                // Intent intent = new Intent(ActivityRegistro.this, MainActivity.class);
                // startActivity(intent);
            }
        });

        // Ajustar padding para EdgeToEdge
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    // Aplica color y subrayado a una palabra específica
    private void aplicarFormatoTexto(TextView textView, String textoCompleto, String palabraClick) {
        SpannableString spannableString = new SpannableString(textoCompleto);
        int start = textoCompleto.indexOf(palabraClick);
        int end = start + palabraClick.length();

        spannableString.setSpan(
                new ForegroundColorSpan(ContextCompat.getColor(this, R.color.titulos)),
                start, end, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
        );

        spannableString.setSpan(
                new UnderlineSpan(),
                start, end, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
        );

        textView.setText(spannableString);
    }

    // Valida que todos los campos estén llenos y las contraseñas coincidan
    private boolean validarCampos() {
        String nombre = txtNombre.getText().toString().trim();
        String correo = txtCorreoRegistro.getText().toString().trim();
        String contra = txtContraRegistro.getText().toString().trim();
        String confirmar = txtConfirmarContra.getText().toString().trim();

        if (nombre.isEmpty()) {
            txtNombre.setError("Ingresa tu nombre completo");
            return false;
        }

        if (correo.isEmpty()) {
            txtCorreoRegistro.setError("Ingresa tu correo electrónico");
            return false;
        }

        if (contra.isEmpty()) {
            txtContraRegistro.setError("Ingresa una contraseña");
            return false;
        }

        if (confirmar.isEmpty()) {
            txtConfirmarContra.setError("Confirma tu contraseña");
            return false;
        }

        if (!contra.equals(confirmar)) {
            txtConfirmarContra.setError("Las contraseñas no coinciden");
            return false;
        }

        return true;
    }
}