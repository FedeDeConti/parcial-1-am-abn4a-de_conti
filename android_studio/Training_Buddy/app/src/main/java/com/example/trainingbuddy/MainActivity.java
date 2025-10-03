package com.example.trainingbuddy;

import android.os.Bundle;
import android.os.Handler;
import android.text.InputType;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class MainActivity extends AppCompatActivity {

    private ProgressBar progressBar;
    private LinearLayout containerRutina;
    private ScrollView scrollView;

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

        initializeViews();
        setupButtonListeners();
        setupFABListener();
        setupExistingCheckboxes();
        setupEditTextFocusListeners();
        updateProgressBar();
    }

    private void initializeViews() {
        progressBar = findViewById(R.id.progressBar);
        containerRutina = findViewById(R.id.contenedorRutina);
        scrollView = findViewById(R.id.scrollView);
    }

    private void setupEditTextFocusListeners() {
        setupFocusForExistingEditTexts();
    }

    private void setupFocusForExistingEditTexts(){
        int[][] editTextIds = {
                {R.id.fila1Ejercicio, R.id.fila1Series, R.id.fila1Repeticiones, R.id.fila1Peso},
                {R.id.fila2Ejercicio, R.id.fila2Series, R.id.fila2Repeticiones, R.id.fila2Peso},
                {R.id.fila3Ejercicio, R.id.fila3Series, R.id.fila3Repeticiones, R.id.fila3Peso},
                {R.id.fila4Ejercicio, R.id.fila4Series, R.id.fila4Repeticiones, R.id.fila4Peso}
        };

        for (int [] row : editTextIds){
            for (int id : row){
                EditText editText = findViewById(id);
                if (editText != null){
                    setupEditTextFocusListener(editText);
                }
            }
        }
    }

    private void setupEditTextFocusListener(EditText editText){
        editText.setOnFocusChangeListener((v, hasfocus) -> {
            if (hasfocus){
                new Handler().postDelayed(() -> {
                    scrollView.smoothScrollTo(0, v.getBottom());
                }, 200);
            }
        });
    }

    private void setupButtonListeners(){
        Button btnGuardarRutina = findViewById(R.id.guardarRutina);
        btnGuardarRutina.setOnClickListener(v -> {
            guardarRutina();
        });

        Button btnCargarRutina = findViewById(R.id.cargarRutina);
        btnCargarRutina.setOnClickListener(v -> {
            cargarRutina();
        });
    }

    private void setupFABListener() {
        FloatingActionButton fab = findViewById(R.id.fabAgregarFila);
        fab.setOnClickListener(v -> {
            agregarNuevaFilaEjercicio();
        });
    }

    private void setupExistingCheckboxes() {
        int[] checkboxIds = {
                R.id.fila1Completado,
                R.id.fila2Completado,
                R.id.fila3Completado,
                R.id.fila4Completado
        };

        for (int id : checkboxIds) {
            CheckBox checkBox = findViewById(id);
            if (checkBox != null) {
                checkBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
                    updateProgressBar();
                });
            }
        }
        
        setupExistingEditTexts();
    }
    
    private void setupExistingEditTexts() {
        int[][] editTextIds = {
                {R.id.fila1Ejercicio, R.id.fila1Series, R.id.fila1Repeticiones, R.id.fila1Peso},
                {R.id.fila2Ejercicio, R.id.fila2Series, R.id.fila2Repeticiones, R.id.fila2Peso},
                {R.id.fila3Ejercicio, R.id.fila3Series, R.id.fila3Repeticiones, R.id.fila3Peso},
                {R.id.fila4Ejercicio, R.id.fila4Series, R.id.fila4Repeticiones, R.id.fila4Peso}
        };
        
        for (int [] row : editTextIds) {
            EditText ejercicio = findViewById(row[0]);
            EditText series = findViewById(row[1]);
            EditText repeticiones = findViewById(row[2]);
            EditText peso = findViewById(row[3]);
            
            if (ejercicio != null) ejercicio.setAutofillHints("Ejercicio");
            if (series != null) {
                series.setAutofillHints("Series");
                series.setInputType(InputType.TYPE_CLASS_NUMBER);
            }
            if (repeticiones != null) {
                repeticiones.setAutofillHints("Repeticiones");
                repeticiones.setInputType(InputType.TYPE_CLASS_NUMBER);
            }
            if (peso != null) {
                peso.setAutofillHints("Peso");
                peso.setInputType(InputType.TYPE_CLASS_TEXT);
            }
        }
    }

    private void agregarNuevaFilaEjercicio(){
        LinearLayout nuevaFila = new LinearLayout(this);
        nuevaFila.setOrientation(LinearLayout.HORIZONTAL);
        nuevaFila.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        ));
        nuevaFila.setPadding(2, 2, 2, 2);

        LinearLayout.LayoutParams rowParams = (LinearLayout.LayoutParams) nuevaFila.getLayoutParams();
        rowParams.setMargins(2, 2, 2, 2);

        LinearLayout.LayoutParams paramsWeight3 = new LinearLayout.LayoutParams(
                0,
                ViewGroup.LayoutParams.WRAP_CONTENT,
                3.0f
        );

        LinearLayout.LayoutParams paramsWeight2 = new LinearLayout.LayoutParams(
                0,
                ViewGroup.LayoutParams.WRAP_CONTENT,
                2.0f
        );
        
        LinearLayout.LayoutParams paramsWeight1 = new LinearLayout.LayoutParams(
                0,
                ViewGroup.LayoutParams.WRAP_CONTENT,
                1.0f
        );
        
        EditText ejercicio = new EditText(this);
        ejercicio.setLayoutParams(paramsWeight3);
        ejercicio.setInputType(InputType.TYPE_CLASS_TEXT);
        ejercicio.setAutofillHints("Ejercicio");
        setupEditTextFocusListener(ejercicio);
        nuevaFila.addView(ejercicio);

        EditText series = new EditText(this);
        series.setLayoutParams(paramsWeight1);
        ejercicio.setInputType(InputType.TYPE_CLASS_NUMBER);
        ejercicio.setAutofillHints("Series");
        setupEditTextFocusListener(series);
        nuevaFila.addView(series);

        EditText repeticiones = new EditText(this);
        repeticiones.setLayoutParams(paramsWeight1);
        repeticiones.setInputType(InputType.TYPE_CLASS_NUMBER);
        repeticiones.setAutofillHints("Repeticiones");
        setupEditTextFocusListener(repeticiones);
        nuevaFila.addView(repeticiones);

        EditText peso = new EditText(this);
        peso.setLayoutParams(paramsWeight2);
        peso.setInputType(InputType.TYPE_CLASS_TEXT);
        peso.setAutofillHints("Peso");
        setupEditTextFocusListener(peso);
        nuevaFila.addView(peso);

        CheckBox completado = new CheckBox(this);
        completado.setLayoutParams(paramsWeight1);

        completado.setOnCheckedChangeListener((buttonView, isChecked) -> {
            updateProgressBar();
        });

        nuevaFila.addView(completado);

        int insertPosition = containerRutina.getChildCount() - 1;
        containerRutina.addView(nuevaFila, insertPosition);

        updateProgressBar();
        Toast.makeText(this, "@string/nueva_fila_agregada", Toast.LENGTH_SHORT).show();
    }

    private void guardarRutina(){
        //TODO Lógica para guardar la rutina
        Toast.makeText(this, "@string/rutina_guardada", Toast.LENGTH_SHORT).show();
    }

    private void cargarRutina(){
        //TODO Lógica para cargar la rutina
        Toast.makeText(this, "@string/rutina_cargada", Toast.LENGTH_SHORT).show();
    }

    private void updateProgressBar(){
        int totalEjercicios = contarFilasEjercicios();
        int ejerciciosCompletados = contarEjerciciosCompletados();

        progressBar.setMax(totalEjercicios>0?totalEjercicios :1);
        progressBar.setProgress(ejerciciosCompletados);
    }

    private int contarFilasEjercicios(){
        int count = 0;
        for (int i = 0; i < containerRutina.getChildCount(); i++){
            View child = containerRutina.getChildAt(i);
            if (child instanceof LinearLayout){
                LinearLayout fila = (LinearLayout) child;
                if (fila.getChildCount() ==5){
                    count++;
                }
            }
        }
        return count;
    }

    private int contarEjerciciosCompletados(){
        int completados = 0;
        for (int i = 0; i < containerRutina.getChildCount(); i++){
            View child = containerRutina.getChildAt(i);
            if (child instanceof LinearLayout){
                LinearLayout fila = (LinearLayout) child;
                if (fila.getChildCount()> 4 && fila.getChildAt(4) instanceof CheckBox){
                    CheckBox checkBox = (CheckBox) fila.getChildAt(4);
                    if (checkBox.isChecked()){
                        completados++;
                    }
                }
            }
        }
        return completados;
    }
}