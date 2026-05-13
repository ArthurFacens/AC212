package com.app.demo;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import android.app.AlertDialog;



import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.FirebaseFirestore;

public class MainActivity extends AppCompatActivity {

    FirebaseFirestore db = FirebaseFirestore.getInstance();

    EditText edtNome, edtTempo, edtIngredientes;
    Spinner spinnerCategoria, spinnerDificuldade;
    CheckBox checkFavorita;
    Button btnSalvar;

    RecyclerView recyclerReceitas;
    List<Receita> listaReceitas = new ArrayList<>();
    ReceitaAdapter adapter;

    Receita receitaEditando = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);
        edtNome = findViewById(R.id.edtNome);
        edtTempo = findViewById(R.id.edtTempo);
        edtIngredientes = findViewById(R.id.edtIngredientes);

        spinnerCategoria = findViewById(R.id.spinnerCategoria);
        spinnerDificuldade = findViewById(R.id.spinnerDificuldade);

        checkFavorita = findViewById(R.id.checkFavorita);

        btnSalvar = findViewById(R.id.btnSalvar);

        recyclerReceitas = findViewById(R.id.recyclerReceitas);

        recyclerReceitas.setLayoutManager(new LinearLayoutManager(this));

        adapter = new ReceitaAdapter(listaReceitas);

        recyclerReceitas.setAdapter(adapter);

        adapter.setOnItemClickListener(new ReceitaAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(Receita receita) {
                edtNome.setText(receita.getNome());
                edtTempo.setText(String.valueOf(receita.getTempoPreparo()));
                edtIngredientes.setText(receita.getIngredientes());
                checkFavorita.setChecked(receita.isFavorita());

                receitaEditando = receita;
                btnSalvar.setText("Atualizar Receita");
            }

            @Override
            public void onItemLongClick(Receita receita) {
                new AlertDialog.Builder(MainActivity.this)
                        .setTitle("Excluir receita")
                        .setMessage("Deseja excluir " + receita.getNome() + "?")
                        .setPositiveButton("Sim", (dialog, which) -> excluirReceita(receita))
                        .setNegativeButton("Não", null)
                        .show();
            }
        });

        String[] categorias = {"Doce", "Salgada", "Bebida", "Massa", "Sobremesa"};

        ArrayAdapter<String> adapterCategoria =
                new ArrayAdapter<>(this,
                        android.R.layout.simple_spinner_dropdown_item,
                        categorias);

        spinnerCategoria.setAdapter(adapterCategoria);

        String[] dificuldades = {"Fácil", "Médio", "Difícil"};

        ArrayAdapter<String> adapterDificuldade =
                new ArrayAdapter<>(this,
                        android.R.layout.simple_spinner_dropdown_item,
                        dificuldades);

        spinnerDificuldade.setAdapter(adapterDificuldade);

        btnSalvar.setOnClickListener(v -> salvarReceita());

        carregarReceitas();

    }

    private void carregarReceitas() {

        db.collection("receitas")
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {

                    listaReceitas.clear();

                    for (QueryDocumentSnapshot doc : queryDocumentSnapshots) {

                        Receita receita = doc.toObject(Receita.class);
                        receita.setId(doc.getId());

                        listaReceitas.add(receita);
                    }

                    adapter.notifyDataSetChanged();

                });
    }

    private void salvarReceita() {

        String nome = edtNome.getText().toString().trim();
        String categoria = spinnerCategoria.getSelectedItem().toString();
        String tempoTexto = edtTempo.getText().toString().trim();
        String ingredientes = edtIngredientes.getText().toString().trim();
        String dificuldade = spinnerDificuldade.getSelectedItem().toString();
        boolean favorita = checkFavorita.isChecked();

        if (nome.isEmpty()) {
            Toast.makeText(this, "Preencha o nome da receita", Toast.LENGTH_SHORT).show();
            return;
        }

        if (tempoTexto.isEmpty()) {
            Toast.makeText(this, "Preencha o tempo de preparo", Toast.LENGTH_SHORT).show();
            return;
        }

        if (ingredientes.isEmpty()) {
            Toast.makeText(this, "Preencha os ingredientes", Toast.LENGTH_SHORT).show();
            return;
        }

        int tempo = Integer.parseInt(tempoTexto);

        if (receitaEditando == null) {

            Receita receita = new Receita(
                    null,
                    nome,
                    categoria,
                    tempo,
                    ingredientes,
                    dificuldade,
                    favorita
            );

            db.collection("receitas")
                    .add(receita)
                    .addOnSuccessListener(documentReference -> {
                        Toast.makeText(this, "Receita salva com sucesso!", Toast.LENGTH_SHORT).show();
                        limparCampos();
                        carregarReceitas();
                    })
                    .addOnFailureListener(e -> {
                        Toast.makeText(this, "Erro ao salvar", Toast.LENGTH_SHORT).show();
                    });

        } else {

            receitaEditando.setNome(nome);
            receitaEditando.setCategoria(categoria);
            receitaEditando.setTempoPreparo(tempo);
            receitaEditando.setIngredientes(ingredientes);
            receitaEditando.setDificuldade(dificuldade);
            receitaEditando.setFavorita(favorita);

            db.collection("receitas")
                    .document(receitaEditando.getId())
                    .set(receitaEditando)
                    .addOnSuccessListener(aVoid -> {
                        Toast.makeText(this, "Receita atualizada!", Toast.LENGTH_SHORT).show();
                        limparCampos();
                        carregarReceitas();
                    })
                    .addOnFailureListener(e -> {
                        Toast.makeText(this, "Erro ao atualizar", Toast.LENGTH_SHORT).show();
                    });
        }
    }

    private void excluirReceita(Receita receita) {

        db.collection("receitas")
                .document(receita.getId())
                .delete()
                .addOnSuccessListener(aVoid -> {
                    Toast.makeText(this, "Receita excluída!", Toast.LENGTH_SHORT).show();
                    carregarReceitas();
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Erro ao excluir", Toast.LENGTH_SHORT).show();
                });
    }

    private void limparCampos() {
        edtNome.setText("");
        edtTempo.setText("");
        edtIngredientes.setText("");
        checkFavorita.setChecked(false);

        receitaEditando = null;
        btnSalvar.setText("Salvar Receita");
    }
}