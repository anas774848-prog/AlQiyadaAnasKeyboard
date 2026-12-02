package com.alqiyadaanas.keyboard

import android.inputmethodservice.InputMethodService
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.InputConnection
import android.widget.Button
import android.widget.LinearLayout

class AnasKeyboardService : InputMethodService() {
    private val purple = Color.rgb(112, 55, 190)
    private val gold = Color.rgb(232, 190, 75)
    private val bgColor = Color.rgb(17, 15, 24) // تم تغيير الاسم هنا
    private var english = false
    private var shifted = false

    override fun onCreateInputView(): View {
        return buildKeyboard()
    }

    private fun buildKeyboard(): View {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(4, 8, 4, 8)
            setBackgroundColor(bgColor) // تم تغيير الاسم هنا أيضاً
        }

        val toolbar = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
        }
        toolbar.addView(keyButton("القيادة أنس", gold, 1f) { })
        toolbar.addView(keyButton(if (english) "EN" else "AR", purple, 0.55f) {
            english = !english
            setInputView(buildKeyboard())
        })
        root.addView(toolbar)

        val rows = if (english) {
            listOf(
                listOf("q","w","e","r","t","y","u","i","o","p"),
                listOf("a","s","d","f","g","h","j","k","l"),
                listOf("⇧","z","x","c","v","b","n","m","⌫"),
                listOf("?123","😊",",","English",".","↵")
            )
        } else {
            listOf(
                listOf("ض","ص","ث","ق","ف","غ","ع","ه","خ","ح","ج"),
                listOf("ش","س","ي","ب","ل","ا","ت","ن","م","ك"),
                listOf("⇧","ئ","ء","ؤ","ر","لا","ى","ة","و","ز","ظ","⌫"),
                listOf("?123","😊","،","العربية",".","↵")
            )
        }

        rows.forEachIndexed { index, row ->
            val line = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER
            }
            row.forEach { label ->
                val weight = if (label == "العربية" || label == "English") 2.2f else 1f
                line.addView(keyButton(label, when {
                    label == "⇧" || label == "⌫" || label == "↵" -> purple
                    label == "العربية" || label == "English" -> gold
                    else -> Color.rgb(43, 39, 53)
                }, weight) {
                    handleKey(label)
                })
            }
            val lp = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 48
            )
            lp.setMargins(0, 2, 0, 2)
            root.addView(line, lp)
        }
        return root
    }

    private fun keyButton(label: String, color: Int, weight: Float, action: () -> Unit): Button {
        return Button(this).apply {
            text = label
            textSize = if (label.length > 3) 12f else 18f
            setTextColor(if (color == gold) Color.BLACK else Color.WHITE)
            typeface = Typeface.DEFAULT_BOLD
            isAllCaps = false
            background = GradientDrawable().apply {
                setColor(color)
                cornerRadius = 12f
                setStroke(1, if (color == gold) gold else Color.rgb(75, 62, 100))
            }
            setPadding(0, 0, 0, 0)
            setOnClickListener { action() }
            val lp = LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT, weight)
            lp.setMargins(2, 2, 2, 2)
            layoutParams = lp
        }
    }

    private fun handleKey(key: String) {
        val ic: InputConnection = currentInputConnection ?: return
        when (key) {
            "⌫" -> ic.deleteSurroundingText(1, 0)
            "↵" -> ic.commitText("\n", 1)
            "⇧" -> {
                shifted = !shifted
                setInputView(buildKeyboard())
            }
            "?123" -> ic.commitText("123 ", 1)
            "😊" -> ic.commitText("😊", 1)
            "العربية", "English" -> ic.commitText(" ", 1)
            else -> {
                val value = if (english && shifted) key.uppercase() else key
                ic.commitText(value, 1)
                if (shifted) {
                    shifted = false
                    setInputView(buildKeyboard())
                }
            }
        }
    }
}