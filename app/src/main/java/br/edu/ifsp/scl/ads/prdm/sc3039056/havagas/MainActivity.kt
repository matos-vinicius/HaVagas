package br.edu.ifsp.scl.ads.prdm.sc3039056.havagas

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {

    private lateinit var inputNome: TextInputEditText
    private lateinit var inputEmail: TextInputEditText
    private lateinit var checkAtualizacoes: CheckBox
    private lateinit var inputTelefone: TextInputEditText
    private lateinit var radioTipoTelefone: RadioGroup
    private lateinit var checkCelular: CheckBox
    private lateinit var inputCelular: TextInputEditText
    private lateinit var radioSexo: RadioGroup
    private lateinit var inputDataNascimento: TextInputEditText
    private lateinit var spinnerFormacao: Spinner
    private lateinit var layoutExtra: LinearLayout
    private lateinit var inputVagas: TextInputEditText
    private lateinit var btnSalvar: Button
    private lateinit var btnLimpar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        inputNome = findViewById(R.id.inputNome)
        inputEmail = findViewById(R.id.inputEmail)
        checkAtualizacoes = findViewById(R.id.checkAtualizacoes)
        inputTelefone = findViewById(R.id.inputTelefone)
        radioTipoTelefone = findViewById(R.id.radioTipoTelefone)
        checkCelular = findViewById(R.id.checkCelular)
        inputCelular = findViewById(R.id.inputCelular)
        radioSexo = findViewById(R.id.radioSexo)
        inputDataNascimento = findViewById(R.id.inputDataNascimento)
        spinnerFormacao = findViewById(R.id.spinnerFormacao)
        layoutExtra = findViewById(R.id.layoutExtra)
        inputVagas = findViewById(R.id.inputVagas)
        btnSalvar = findViewById(R.id.btnSalvar)
        btnLimpar = findViewById(R.id.btnLimpar)

        val opcoesFormacao = arrayOf(
            "Selecione",
            "Fundamental",
            "Médio",
            "Graduação",
            "Especialização",
            "Mestrado",
            "Doutorado"
        )
        spinnerFormacao.adapter =
            ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, opcoesFormacao)

        checkCelular.setOnCheckedChangeListener { _, isChecked ->
            inputCelular.visibility = if (isChecked) View.VISIBLE else View.GONE
        }

        spinnerFormacao.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>?, view: View?, position: Int, id: Long
            ) {
                layoutExtra.removeAllViews()
                when (opcoesFormacao[position]) {
                    "Fundamental", "Médio" -> {
                        val ano = TextInputEditText(this@MainActivity)
                        ano.hint = "Ano de formatura"
                        ano.inputType = android.text.InputType.TYPE_CLASS_NUMBER
                        layoutExtra.addView(ano)
                    }
                    "Graduação", "Especialização" -> {
                        val ano = TextInputEditText(this@MainActivity)
                        ano.hint = "Ano de conclusão"
                        ano.inputType = android.text.InputType.TYPE_CLASS_NUMBER
                        layoutExtra.addView(ano)

                        val inst = TextInputEditText(this@MainActivity)
                        inst.hint = "Instituição"
                        layoutExtra.addView(inst)
                    }
                    "Mestrado", "Doutorado" -> {
                        val ano = TextInputEditText(this@MainActivity)
                        ano.hint = "Ano de conclusão"
                        ano.inputType = android.text.InputType.TYPE_CLASS_NUMBER
                        layoutExtra.addView(ano)

                        val inst = TextInputEditText(this@MainActivity)
                        inst.hint = "Instituição"
                        layoutExtra.addView(inst)

                        val titulo = TextInputEditText(this@MainActivity)
                        titulo.hint = "Título da monografia"
                        layoutExtra.addView(titulo)

                        val orientador = TextInputEditText(this@MainActivity)
                        orientador.hint = "Orientador"
                        layoutExtra.addView(orientador)
                    }
                }
                layoutExtra.visibility =
                    if (layoutExtra.childCount > 0) View.VISIBLE else View.GONE
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        aplicarMascara(inputTelefone, "(##) ####-####")
        aplicarMascara(inputCelular, "(##) #####-####")
        aplicarMascara(inputDataNascimento, "##/##/####")

        btnSalvar.setOnClickListener {
            val sb = StringBuilder()
            sb.append("Nome: ${inputNome.text}\n")
            sb.append("E-mail: ${inputEmail.text}\n")
            sb.append("Deseja receber novidades: ${if (checkAtualizacoes.isChecked) "Sim" else "Não"}\n")
            sb.append("Telefone: ${inputTelefone.text}\n")

            val tipoTelefone = findViewById<RadioButton>(
                radioTipoTelefone.checkedRadioButtonId
            )?.text ?: "Não informado"
            sb.append("Tipo telefone: $tipoTelefone\n")

            if (checkCelular.isChecked) {
                sb.append("Celular: ${inputCelular.text}\n")
            }

            val sexo = findViewById<RadioButton>(
                radioSexo.checkedRadioButtonId
            )?.text ?: "Não informado"
            sb.append("Sexo: $sexo\n")

            sb.append("Data nascimento: ${inputDataNascimento.text}\n")
            sb.append("Formação: ${spinnerFormacao.selectedItem}\n")

            for (i in 0 until layoutExtra.childCount) {
                val child = layoutExtra.getChildAt(i)
                if (child is TextInputEditText) {
                    sb.append("${child.hint}: ${child.text}\n")
                }
            }

            sb.append("Vagas de interesse: ${inputVagas.text}\n")

            AlertDialog.Builder(this)
                .setTitle("Dados cadastrados")
                .setMessage(sb.toString())
                .setPositiveButton("OK", null)
                .show()
        }

        btnLimpar.setOnClickListener {
            inputNome.text?.clear()
            inputEmail.text?.clear()
            checkAtualizacoes.isChecked = false
            inputTelefone.text?.clear()
            radioTipoTelefone.clearCheck()
            checkCelular.isChecked = false
            inputCelular.text?.clear()
            inputCelular.visibility = View.GONE
            radioSexo.clearCheck()
            inputDataNascimento.text?.clear()
            spinnerFormacao.setSelection(0)
            layoutExtra.removeAllViews()
            layoutExtra.visibility = View.GONE
            inputVagas.text?.clear()
        }
    }

    private fun aplicarMascara(editText: TextInputEditText, mascara: String) {
        editText.addTextChangedListener(object : android.text.TextWatcher {
            var isUpdating = false
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: android.text.Editable?) {
                if (isUpdating) {
                    isUpdating = false
                    return
                }
                val str = s.toString().filter { it.isDigit() }
                var masked = ""
                var i = 0
                for (m in mascara.toCharArray()) {
                    if (m != '#') {
                        masked += m
                        continue
                    }
                    if (i >= str.length) break
                    masked += str[i]
                    i++
                }
                isUpdating = true
                editText.setText(masked)
                editText.setSelection(masked.length)
            }
        })
    }
}
