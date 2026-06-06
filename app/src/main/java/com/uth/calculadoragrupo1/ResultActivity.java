package com.uth.calculadoragrupo1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Locale;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        TextView tvOperationDetail = findViewById(R.id.tvOperationDetail);
        TextView tvResultValue = findViewById(R.id.tvResultValue);
        Button btnBack = findViewById(R.id.btnBack);

        if (getIntent() != null && getIntent().hasExtra("operaciones")) {
            try {
                OperacionesMatematicas operaciones = (OperacionesMatematicas) getIntent().getSerializableExtra("operaciones");

                if (operaciones != null) {
                    String detalle = String.format(Locale.getDefault(), "Operación: %s entre %.2f y %.2f", 
                        operaciones.getOperacion(), operaciones.getNumero1(), operaciones.getNumero2());
                    tvOperationDetail.setText(detalle);
                    
                    if (Double.isNaN(operaciones.getResultado())) {
                        tvResultValue.setText("Error: Div/0");
                    } else {
                        tvResultValue.setText(String.format(Locale.getDefault(), "%.2f", operaciones.getResultado()));
                    }
                }
            } catch (Exception e) {
                tvOperationDetail.setText("Error al procesar datos");
            }
        }

        btnBack.setOnClickListener(v -> {
            // Enviamos un resultado OK a la actividad anterior para que sepa que debe limpiar
            setResult(RESULT_OK);
            finish();
        });
    }
}
