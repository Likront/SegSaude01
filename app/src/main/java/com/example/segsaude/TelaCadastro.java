package com.example.segsaude;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.snackbar.Snackbar;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException;
import com.google.firebase.auth.FirebaseAuthUserCollisionException;
import com.google.firebase.auth.FirebaseAuthWeakPasswordException;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class TelaCadastro extends AppCompatActivity {

    private EditText editNome, editEmail, editSenha;
    private Button btCadastar;
    String[] mensagem = {"Preencha todos os campos", "Cadastro realizado com sucesso"};
    String consultorID;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_tela_cadastro);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        IniciarComponentes();

        btCadastar.setOnClickListener(new View.OnClickListener() {  // colocando evento de clique!!!
            @Override
            public void onClick(View v) {

                String nome = editNome.getText().toString();  // getTexT() -> método que serve para pegar o texto dentro daquele componente. Depois é convertido para toString()
                String email = editEmail.getText().toString();
                String senha = editSenha.getText().toString();

                if (nome.isEmpty() || email.isEmpty() || senha.isEmpty()) {

                    // Snackbar usado para mostrar mensagens rápidas na parte inferior da tela, normalmente para avisos, confirmações ou pequenas ações (fonte: copilot)
                    Snackbar mensagemErro = Snackbar.make(v, mensagem[0], Snackbar.LENGTH_SHORT);

                    // Centralizar Texto
                    CentralizarTextoErro(mensagemErro);

                } else {

                    CadastrarUsuario(v);
                }
            }

        });
    }

    private void CentralizarTextoErro(Snackbar mensagemErro) {

        mensagemErro.setBackgroundTint(Color.WHITE);
        mensagemErro.setTextColor(ColorStateList.valueOf(getColor(R.color.verde)));
        TextView textoSnackbar = mensagemErro.getView().findViewById(com.google.android.material.R.id.snackbar_text);
        textoSnackbar.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
        textoSnackbar.setGravity(Gravity.CENTER_HORIZONTAL);
        mensagemErro.show();
    }

    private void CadastrarUsuario(View v) {

        String email = editEmail.getText().toString();
        String senha = editSenha.getText().toString();

        FirebaseAuth.getInstance().createUserWithEmailAndPassword(email, senha).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
            @Override
            public void onComplete(@NonNull Task<AuthResult> task) {

                if (task.isSuccessful()) {

                    SalvarDadosConsultor();
                    Snackbar mensagemErro = Snackbar.make(v, mensagem[1], Snackbar.LENGTH_SHORT);

                    CentralizarTextoErro(mensagemErro);

                } else {

                    String erro;
                    try {

                        throw task.getException();
                    } catch (FirebaseAuthWeakPasswordException e) {

                        erro = "Digite uma senha com no mínimo 6 caracteres";
                    } catch (FirebaseAuthUserCollisionException e) {

                        erro = "Esta conta já foi cadastrada";
                    } catch (FirebaseAuthInvalidCredentialsException e) {

                        erro = "E-mail inválido";
                    } catch (Exception e) {

                        erro = "Erro ao cadastrar usuário";
                    }

                    CentralizarTextoErro(Snackbar.make(v, erro, Snackbar.LENGTH_SHORT));
                }

            }
        });
    }
    // Salvar os nomes em um banco de dados
    private void SalvarDadosConsultor() {

        String consultor = editNome.getText().toString();

        FirebaseFirestore db = FirebaseFirestore.getInstance();

        Map<String, Object> consultores = new HashMap<>();
        consultores.put("consultor", consultor);

        consultorID = FirebaseAuth.getInstance().getCurrentUser().getUid();

        DocumentReference documentReference = db.collection("Consultores").document(consultorID);
        documentReference.set(consultores).addOnSuccessListener(new OnSuccessListener<Void>() {
            @Override
            public void onSuccess(Void unused) {
                Log.d("db", "Sucesso ao salvar os dados");
            }
        }).addOnFailureListener(new OnFailureListener() {
            @Override
            public void onFailure(@NonNull Exception e) {
                Log.d("db_erro", "Erro ao salvar os dados" + e.toString());
            }
        });

    }
    private void IniciarComponentes() {

        editNome = findViewById(R.id.edit_nome);
        editEmail = findViewById(R.id.edit_email);
        editSenha = findViewById(R.id.edit_senha);
        btCadastar = findViewById(R.id.bt_cadastrar);
    }
}