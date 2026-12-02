package com.alqiyadaanas.keyboard

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.provider.Settings
import android.view.inputmethod.InputMethodManager
import android.content.Context
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.graphics.Color
import android.view.Gravity

class MainActivity : Activity() {
    private val purple = Color.rgb(112, 55, 190)
    private val gold = Color.rgb(232, 190, 75)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 36, 28, 36)
            setBackgroundColor(Color.rgb(15, 13, 22))
        }
        val title = TextView(this).apply {
            text = "القيادة أنس"
            textSize = 30f
            setTextColor(gold)
            gravity = Gravity.CENTER
        }
        val subtitle = TextView(this).apply {
            text = "كيبورد عربي وإنجليزي"
            textSize = 17f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(0, 12, 0, 32)
        }
        root.addView(title)
        root.addView(subtitle)
        root.addView(makeButton("1. تفعيل الكيبورد", purple) {
            startActivity(Intent(Settings.ACTION_INPUT_METHOD_SETTINGS))
        })
        root.addView(makeButton("2. اختيار القيادة أنس", gold) {
            val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
            imm.showInputMethodPicker()
        })
        val note = TextView(this).apply {
            text = "النسخة التجريبية الأولى\nلا تجمع التطبيق نصوص الكتابة ولا يرسلها إلى الإنترنت."
            setTextColor(Color.LTGRAY)
            textSize = 14f
            gravity = Gravity.CENTER
            setPadding(0, 28, 0, 0)
        }
        root.addView(note)
        setContentView(root)
    }

    private fun makeButton(label: String, color: Int, action: () -> Unit): Button {
        return Button(this).apply {
            text = label
            setTextColor(Color.WHITE)
            setBackgroundColor(color)
            textSize = 16f
            isAllCaps = false
            setOnClickListener { action() }
            val p = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            p.setMargins(0, 10, 0, 10)
            layoutParams = p
        }
    }
}
