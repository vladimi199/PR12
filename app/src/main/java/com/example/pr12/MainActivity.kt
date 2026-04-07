package com.example.pr12

import android.annotation.SuppressLint
import android.app.Activity
import android.os.Bundle
import android.text.TextUtils
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast


class MainActivity : Activity(), View.OnClickListener {

    val MENU_RESET_ID: Int = 1
    val MENU_QUIT_ID: Int = 2

    private var etNum1: EditText? = null
    private var etNum2: EditText? = null

    private var btnAdd: Button? = null
    private var btnSub: Button? = null
    private var btnMult: Button? = null
    private var btnDiv: Button? = null

    private var tvResult: TextView? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etNum1 = findViewById(R.id.etNum1)
        etNum2 = findViewById(R.id.etNum2)
        tvResult = findViewById(R.id.tvResult)

        btnAdd = findViewById(R.id.btnAdd)
        btnSub = findViewById(R.id.btnSub)
        btnMult = findViewById(R.id.btnMult)
        btnDiv = findViewById(R.id.btnDiv)

        btnAdd!!.setOnClickListener(this)
        btnSub!!.setOnClickListener(this)
        btnMult!!.setOnClickListener(this)
        btnDiv!!.setOnClickListener(this)
    }

    @SuppressLint("SetTextI18n")
    override fun onClick(v: View) {
        if (TextUtils.isEmpty(etNum1!!.getText()) || TextUtils.isEmpty(etNum2!!.getText())) {
            Toast.makeText(this, "Заполните оба поля!", Toast.LENGTH_SHORT).show()
            return
        }

        val num1 = etNum1!!.getText().toString().toFloat()
        val num2 = etNum2!!.getText().toString().toFloat()
        var result = 0f
        var oper = ""

        when (v.id) {
            R.id.btnAdd -> {
                oper = "+"
                result = num1 + num2
            }

            R.id.btnSub -> {
                oper = "-"
                result = num1 - num2
            }

            R.id.btnMult -> {
                oper = "×"
                result = num1 * num2
            }

            R.id.btnDiv -> {
                oper = "÷"
                if (num2 == 0f) {
                    tvResult!!.text = "Ошибка: деление на ноль!"
                    return
                }
                result = num1 / num2
            }
        }

        tvResult!!.text = "$num1 $oper $num2 = $result"
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menu.add(0, MENU_RESET_ID, 0, "Очистить")
        menu.add(0, MENU_QUIT_ID, 0, "Выход")
        return super.onCreateOptionsMenu(menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            MENU_RESET_ID -> {
                etNum1!!.setText("")
                etNum2!!.setText("")
                tvResult!!.text = ""
            }

            MENU_QUIT_ID -> finish()
        }
        return super.onOptionsItemSelected(item)
    }
}