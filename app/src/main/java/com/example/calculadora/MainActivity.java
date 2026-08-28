package com.example.calculadora;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.math.BigInteger;

public class MainActivity extends AppCompatActivity {

    private EditText ednumero1;
    private EditText ednumero2;
    private TextView txtResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ednumero1 = findViewById(R.id.ednumero1);
        ednumero2 = findViewById(R.id.ednumero2);

        Button btnSomar = findViewById(R.id.btnSomar);
        Button btnSubtrair = findViewById(R.id.btnSubtrair);
        Button btnMultiplicar = findViewById(R.id.btnMultiplicar);
        Button btnDividir = findViewById(R.id.btnDividir);
        Button btnFatorial = findViewById(R.id.btnFatorial);

        txtResultado = findViewById(R.id.txtResultado);

        btnSomar.setOnClickListener(v -> calcular("somar"));
        btnSubtrair.setOnClickListener(v -> calcular("subtrair"));
        btnMultiplicar.setOnClickListener(v -> calcular("multiplicar"));
        btnDividir.setOnClickListener(v -> calcular("dividir"));
        btnFatorial.setOnClickListener(v -> calcularFatorial());
    }

    private void calcular(String operacao) {

        String textoNumero1 = ednumero1.getText().toString().trim();
        String textoNumero2 = ednumero2.getText().toString().trim();

        if (textoNumero1.isEmpty() || textoNumero2.isEmpty()) {
            Toast.makeText(
                    this,
                    "Digite os dois números",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        double numero1;
        double numero2;

        try {
            numero1 = Double.parseDouble(textoNumero1);
            numero2 = Double.parseDouble(textoNumero2);
        } catch (NumberFormatException e) {
            Toast.makeText(
                    this,
                    "Digite números válidos",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        double resultado;

        switch (operacao) {

            case "somar":
                resultado = numero1 + numero2;
                break;

            case "subtrair":
                resultado = numero1 - numero2;
                break;

            case "multiplicar":
                resultado = numero1 * numero2;
                break;

            case "dividir":

                if (numero2 == 0) {
                    Toast.makeText(
                            this,
                            "Não é possível dividir por zero",
                            Toast.LENGTH_SHORT
                    ).show();
                    return;
                }

                resultado = numero1 / numero2;
                break;

            default:
                return;
        }

        if (resultado == (long) resultado) {
            txtResultado.setText("Resultado: " + (long) resultado);
        } else {
            txtResultado.setText("Resultado: " + resultado);
        }
    }

    private void calcularFatorial() {

        String textoNumero1 = ednumero1.getText().toString().trim();

        if (textoNumero1.isEmpty()) {
            Toast.makeText(
                    this,
                    "Digite o primeiro número",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        int numero;

        try {
            numero = Integer.parseInt(textoNumero1);
        } catch (NumberFormatException e) {
            Toast.makeText(
                    this,
                    "O fatorial aceita apenas números inteiros",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        if (numero < 0) {
            Toast.makeText(
                    this,
                    "O fatorial não aceita números negativos",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        BigInteger resultado = BigInteger.ONE;

        for (int i = 2; i <= numero; i++) {
            resultado = resultado.multiply(BigInteger.valueOf(i));
        }

        txtResultado.setText("Resultado: " + resultado);
    }
}