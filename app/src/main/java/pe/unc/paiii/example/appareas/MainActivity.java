package pe.unc.paiii.example.appareas;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnTriangulo = findViewById(R.id.btnTriangulo);
        Button btnCuadrado = findViewById(R.id.btnCuadrado);
        Button btnRectangulo = findViewById(R.id.btnRectangulo);
        Button btnCirculo = findViewById(R.id.btnCirculo);

        btnTriangulo.setOnClickListener(v -> abrirFigura("Triangulo"));

        btnCuadrado.setOnClickListener(v -> abrirFigura("Cuadrado"));

        btnRectangulo.setOnClickListener(v -> abrirFigura("Rectangulo"));

        btnCirculo.setOnClickListener(v -> abrirFigura("Circulo"));
    }

    private void abrirFigura(String figura) {
        Intent intent = new Intent(this, CalculoActivity.class);
        intent.putExtra("figura", figura);
        startActivity(intent);
    }
}

