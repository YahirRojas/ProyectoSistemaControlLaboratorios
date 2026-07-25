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

public class MainActivity extends AppCompatActivity {

    private ImageView logo;
    private TextView titulo;
    private TextView registrotext;
    private TextView restablecerContraText;
    private EditText correo;
    private Button acceder;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Vincular vistas del layout
        logo = findViewById(R.id.logoUppue);
        titulo = findViewById(R.id.txtTitulo);
        registrotext = findViewById(R.id.txtRegistro);
        correo = findViewById(R.id.txtCorreo);
        restablecerContraText = findViewById(R.id.txtRestablecer);
        acceder = findViewById(R.id.btnAcceder);

        // Aplicar formato a "Regístrate"
        aplicarFormatoTexto(registrotext, "¿No tienes cuenta? Regístrate", "Regístrate");

        // Aplicar formato a "Restablecer"
        aplicarFormatoTexto(restablecerContraText, "¿Olvidaste tu contraseña? Restablecer", "Restablecer");

        // Configurar eventos de clic
        configurarClickListeners();

        // Ajustar padding para EdgeToEdge
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    /**
     * Aplica color y subrayado a una palabra específica dentro de un texto
     */
    private void aplicarFormatoTexto(TextView textView, String textoCompleto, String palabraClick) {
        SpannableString spannableString = new SpannableString(textoCompleto);
        int start = textoCompleto.indexOf(palabraClick);
        int end = start + palabraClick.length();

        spannableString.setSpan(
                new ForegroundColorSpan(ContextCompat.getColor(this, R.color.titulos)),
                start,
                end,
                Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
        );

        spannableString.setSpan(
                new UnderlineSpan(),
                start,
                end,
                Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
        );

        textView.setText(spannableString);
    }

    /**
     * Configura todos los listeners de clic
     */
    private void configurarClickListeners() {
        // Ir a pantalla de registro
        registrotext.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ActivityRegistro.class);
            startActivity(intent);
        });



        // Validar e iniciar sesión
        acceder.setOnClickListener(v -> {
            String email = correo.getText().toString().trim();
            if (email.isEmpty()) {
                correo.setError("Ingresa tu correo electrónico");
            } else {
                // Aquí va la lógica de inicio de sesión
            }
        });
    }
}