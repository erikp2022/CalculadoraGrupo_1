package com.uth.calculadoragrupo1;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText etNumero1, etNumero2;

    // Launcher para recibir el resultado de que se desea limpiar los campos
    private final ActivityResultLauncher<Intent> resultLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK) {
                    limpiarCampos();
                }
            }
    );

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

        etNumero1 = findViewById(R.id.etNumero1);
        etNumero2 = findViewById(R.id.etNumero2);

        findViewById(R.id.btnSumar).setOnClickListener(v -> realizarOperacion("Suma"));
        findViewById(R.id.btnRestar).setOnClickListener(v -> realizarOperacion("Resta"));
        findViewById(R.id.btnMultiplicar).setOnClickListener(v -> realizarOperacion("Multiplicación"));
        findViewById(R.id.btnDividir).setOnClickListener(v -> realizarOperacion("División"));
    }

    private void realizarOperacion(String operacion) {
        String s1 = etNumero1.getText().toString().trim();
        String s2 = etNumero2.getText().toString().trim();

        if (s1.isEmpty() || s2.isEmpty()) {
            Toast.makeText(this, "Por favor, ingrese ambos números", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double n1 = Double.parseDouble(s1);
            double n2 = Double.parseDouble(s2);

            if (operacion.equals("División") && n2 == 0) {
                Toast.makeText(this, "No se puede dividir por cero", Toast.LENGTH_SHORT).show();
                return;
            }

            OperacionesMatematicas op = new OperacionesMatematicas(n1, n2, operacion);

            Intent intent = new Intent(this, ResultActivity.class);
            intent.putExtra("operaciones", op);
            // Usamos el launcher en lugar de startActivity simple para esperar el retorno
            resultLauncher.launch(intent);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Ingrese valores numéricos válidos", Toast.LENGTH_SHORT).show();
        }
    }

    private void limpiarCampos() {
        etNumero1.setText("");
        etNumero2.setText("");
        etNumero1.requestFocus(); // Pone el foco en el primer campo para comodidad
    }
}
