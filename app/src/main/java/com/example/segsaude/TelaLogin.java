package com.example.segsaude;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.snackbar.Snackbar;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class TelaLogin extends AppCompatActivity {

    private TextView textoTelaCadastro;
    private EditText editEmail, editSenha;
    private Button btEntrar;
    private ProgressBar barraDeProgresso;
    String[] mensagem = {"Preencha todos os campos"};


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_tela_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;


        });

        IniciarComponentes(); // chamando a função
        // abaixo é um evento de clique
        textoTelaCadastro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intencao = new Intent(TelaLogin.this, TelaCadastro.class);  // faz o clique da tela de login para a tela de cadastro
                startActivity(intencao); // está iniciando
            }
        });

        btEntrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String email = editEmail.getText().toString();
                String senha = editSenha.getText().toString();

                if (email.isEmpty() || senha.isEmpty()) {

                    Snackbar mensagemErro = Snackbar.make(v, mensagem[0], Snackbar.LENGTH_SHORT);
                    CentralizarTextoErro(mensagemErro);
                } else {

                    AutenticarUsuario(v);
                }

            }
        });
    }

    private void AutenticarUsuario(View v) {

        String email = editEmail.getText().toString();
        String senha = editSenha.getText().toString();

        FirebaseAuth.getInstance().signInWithEmailAndPassword(email, senha).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
            @Override
            public void onComplete(@NonNull Task<AuthResult> task) {

                if (task.isSuccessful()) {

                    barraDeProgresso.setVisibility(View.VISIBLE);

                    new Handler().postDelayed(new Runnable() {
                        @Override
                        public void run() {

                            TelaPrincipal();
                        }
                    }, 3000);
                } else {

                    try {

                        throw task.getException();
                    } catch (Exception e) {

                        CentralizarTextoErro(Snackbar.make(v, "Erro ao logar o usuário", Snackbar.LENGTH_SHORT));
                    }


                }
            }
        });
    }

    protected void onStart() {

        super.onStart();

        FirebaseUser usuarioAtual = FirebaseAuth.getInstance().getCurrentUser();

        if (usuarioAtual != null) {

            TelaPrincipal();
        }
    }
    private void TelaPrincipal() {

        Intent intent = new Intent(TelaLogin.this, TelaPrincipal.class);
        startActivity((intent));
        finish();
    }
    private void CentralizarTextoErro(Snackbar mensagemErro) {

        mensagemErro.setBackgroundTint(Color.WHITE);
        mensagemErro.setTextColor(ColorStateList.valueOf(getColor(R.color.verde)));
        TextView textoSnackbar = mensagemErro.getView().findViewById(com.google.android.material.R.id.snackbar_text);
        textoSnackbar.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
        textoSnackbar.setGravity(Gravity.CENTER_HORIZONTAL);
        mensagemErro.show();
    }

    private void IniciarComponentes() {

        /*
        findViewById busca um componente na tela pelo o id, mas no caso do vídeo não está fazendo isso.
         */
        textoTelaCadastro = findViewById(R.id.texto_tela_de_cadastro);
        editEmail = findViewById(R.id.edit_email);
        editSenha = findViewById(R.id.edit_senha);
        btEntrar = findViewById(R.id.bt_entrar);
        barraDeProgresso = findViewById(R.id.barra_progresso);
    }
}