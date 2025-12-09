package com.example.segsaude;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class TelaCadastroPlanosSaude extends AppCompatActivity {

    EditText administradorEmail;  // 1 - Criando uma variável do tipo EditText para o email que será o admin
    private Button btEntrar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_tela_cadastro_planos_saude);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        IniciarComponentes(); // 3 - chamando a função


    }

    private void IniciarComponentes() {  // 2 - criando uma função para iniciar os componentes!!

        administradorEmail = findViewById(R.id.edit_email);
        btEntrar = findViewById(R.id.bt_entrar);
    }
}