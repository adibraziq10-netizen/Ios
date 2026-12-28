package com.adib.iosify

import android.inputmethodservice.InputMethodService
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.View
import android.view.Gravity
import android.view.inputmethod.EditorInfo
import android.widget.LinearLayout
import android.widget.TextView

class IOSifyKeyboardService : InputMethodService() {
    private val rows = listOf(
        listOf("Q","W","E","R","T","Y","U","I","O","P"),
        listOf("A","S","D","F","G","H","J","K","L"),
        listOf("⇧","Z","X","C","V","B","N","M","⌫"),
        listOf("🌐","😊","123",",","space",".","↵")
    )

    override fun onCreateInputView(): View {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(5, 10, 5, 10)
            setBackgroundColor(Color.rgb(22, 25, 33))
        }
        rows.forEachIndexed { index, row ->
            val line = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER
            }
            row.forEach { label ->
                val key = TextView(this).apply {
                    text = when(label) { "space" -> " " else -> label }
                    textSize = if (label == "space") 14f else 18f
                    setTextColor(Color.WHITE)
                    gravity = Gravity.CENTER
                    typeface = Typeface.create("sans-serif-medium", Typeface.NORMAL)
                    background = GradientDrawable().apply {
                        setColor(if (label in listOf("⇧","⌫","123","↵")) Color.rgb(65,72,87) else Color.rgb(48,54,66))
                        cornerRadius = 13f
                    }
                    val lp = LinearLayout.LayoutParams(0, if(index == 3) 49 else 47, if(label == "space") 4f else 1f)
                    lp.setMargins(3, 4, 3, 4)
                    layoutParams = lp
                    setOnClickListener { handleKey(label) }
                }
                line.addView(key)
            }
            root.addView(line)
        }
        return root
    }

    private fun handleKey(key: String) {
        val ic = currentInputConnection ?: return
        when(key) {
            "⌫" -> ic.deleteSurroundingText(1, 0)
            "↵" -> {
                val action = currentInputEditorInfo?.imeOptions?.and(EditorInfo.IME_MASK_ACTION)
                if (action != null && action != EditorInfo.IME_ACTION_NONE && action != EditorInfo.IME_ACTION_UNSPECIFIED) {
                    ic.performEditorAction(action)
                } else ic.commitText("\\n", 1)
            }
            "space" -> ic.commitText(" ", 1)
            "🌐" -> switchToNextInputMethod(false)
            "😊" -> ic.commitText("😀", 1)
            "⇧","123" -> { /* Layout switching planned for next iteration. */ }
            else -> ic.commitText(key.lowercase(), 1)
        }
    }
}
