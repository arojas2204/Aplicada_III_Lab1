package pe.unc.paiii.example.appareas;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import model.FiguraGeometrica;
import model.Triangulo;
import model.Cuadrado;
import model.Rectangulo;
import model.Circulo;

import java.util.Locale;

import androidx.appcompat.app.AppCompatActivity;

public class CalculoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calculo);

        TextView txtFigura = findViewById(R.id.txtFigura);
        TextView txtSimbolo = findViewById(R.id.txtSimbolo);
        TextView txtFormula = findViewById(R.id.txtFormula);
        TextView txtResultado = findViewById(R.id.txtResultado);

        EditText etValor1 = findViewById(R.id.etValor1);
        EditText etValor2 = findViewById(R.id.etValor2);

        Button btnCalcular = findViewById(R.id.btnCalcular);
        Button btnLimpiar = findViewById(R.id.btnLimpiar);
        Button btnVolver = findViewById(R.id.btnVolver);

        String figura = getIntent().getStringExtra("figura");

        if (figura == null) {
            finish();
            return;
        }

        switch (figura) {

            case "Triangulo":

                txtFigura.setText("Triángulo");
                txtSimbolo.setText("△");
                txtFormula.setText("Área = (base × altura) / 2");

                etValor1.setHint("Ingrese la base");
                etValor2.setHint("Ingrese la altura");

                txtSimbolo.setTextColor(Color.parseColor("#7878FF"));

                btnCalcular.setBackgroundTintList(
                        ColorStateList.valueOf(Color.parseColor("#7878FF"))
                );

                break;

            case "Cuadrado":

                txtFigura.setText("Cuadrado");
                txtSimbolo.setText("□");
                txtFormula.setText("Área = lado²");

                etValor1.setHint("Ingrese el lado");
                etValor2.setVisibility(View.GONE);

                txtSimbolo.setTextColor(Color.parseColor("#EB60E8"));

                btnCalcular.setBackgroundTintList(
                        ColorStateList.valueOf(Color.parseColor("#EB60E8"))
                );

                break;

            case "Rectangulo":

                txtFigura.setText("Rectángulo");
                txtSimbolo.setText("▭");
                txtFormula.setText("Área = base × altura");

                etValor1.setHint("Ingrese la base");
                etValor2.setHint("Ingrese la altura");

                txtSimbolo.setTextColor(Color.parseColor("#73D9B4"));

                btnCalcular.setBackgroundTintList(
                        ColorStateList.valueOf(Color.parseColor("#73D9B4"))
                );

                break;

            case "Circulo":

                txtFigura.setText("Círculo");
                txtSimbolo.setText("○");
                txtFormula.setText("Área = π × radio²");

                etValor1.setHint("Ingrese el radio");
                etValor2.setVisibility(View.GONE);

                txtSimbolo.setTextColor(Color.parseColor("#D97378"));

                btnCalcular.setBackgroundTintList(
                        ColorStateList.valueOf(Color.parseColor("#D97378"))
                );

                break;
        }


        btnCalcular.setOnClickListener(v -> {

            try {

                double valor1 = Double.parseDouble(
                        etValor1.getText().toString().replace(",", "."));

                double valor2 = valor1;

                if (etValor2.getVisibility() == View.VISIBLE) {

                    valor2 = Double.parseDouble(
                            etValor2.getText().toString().replace(",", "."));
                }

                if (!Double.isFinite(valor1) || !Double.isFinite(valor2)
                        || valor1 <= 0 || valor2 <= 0) {

                    txtResultado.setText("Ingrese valores positivos");
                    return;
                }

                FiguraGeometrica objeto;

                switch (figura) {

                    case "Triangulo":
                        objeto = new Triangulo(valor1, valor2);
                        break;

                    case "Cuadrado":
                        objeto = new Cuadrado(valor1, valor1);
                        break;

                    case "Rectangulo":
                        objeto = new Rectangulo(valor1, valor2);
                        break;

                    case "Circulo":
                        objeto = new Circulo(valor1, valor1);
                        break;

                    default:
                        return;
                }

                double area = objeto.calcularArea();

                if (!Double.isFinite(area) || area <= 0) {
                    txtResultado.setText("Resultado fuera de rango");
                    return;
                }

                txtResultado.setText(
                        String.format(Locale.US, "Área: %.2f u²", area)
                );

            } catch (NumberFormatException e) {

                txtResultado.setText("Ingrese todos los datos correctamente");

            } catch (IllegalArgumentException e) {

                txtResultado.setText(e.getMessage());
            }
        });

        btnLimpiar.setOnClickListener(v -> {
            etValor1.setText("");
            etValor2.setText("");
            txtResultado.setText("Resultado: --");
        });

        btnVolver.setOnClickListener(v -> finish());
    }
}
