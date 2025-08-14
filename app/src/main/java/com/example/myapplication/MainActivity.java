package com.example.myapplication;

import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText editNumero;
    private Button botonCalcular;
    private TextView textResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Crear EditText dinámicamente y agregarlo al layout
        ConstraintLayout layout = findViewById(R.id.main);
        editNumero = new EditText(this);
        editNumero.setHint("Ingrese número");
        editNumero.setInputType(android.text.InputType.TYPE_CLASS_NUMBER | android.text.InputType.TYPE_NUMBER_FLAG_SIGNED);

        ConstraintLayout.LayoutParams params = new ConstraintLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
        params.topToTop = layout.getId();
        params.startToStart = layout.getId();
        params.endToEnd = layout.getId();
        params.topMargin = 100;
        editNumero.setLayoutParams(params);

        layout.addView(editNumero);

        // Referencias a lo que ya existe en tu XML
        botonCalcular = findViewById(R.id.button);
        textResultado = findViewById(R.id.textView);

        // Acción del botón
        botonCalcular.setOnClickListener(v -> {
            String textoNumero = editNumero.getText().toString().trim();

            if (textoNumero.isEmpty()) {
                Toast.makeText(this, "Ingrese un número", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                double numero = Double.parseDouble(textoNumero);

                if (numero < 0) {
                    Toast.makeText(this, "No se puede calcular la raíz de un número negativo", Toast.LENGTH_LONG).show();
                } else {
                    double raiz = Math.sqrt(numero);
                    textResultado.setText("Raíz: " + raiz);
                }
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Ingrese un valor numérico válido", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
