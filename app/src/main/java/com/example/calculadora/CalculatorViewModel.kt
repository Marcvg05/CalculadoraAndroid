package com.example.calculadora

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import org.mozilla.javascript.Context
import org.mozilla.javascript.Scriptable
import java.math.BigDecimal
import java.math.RoundingMode

class CalculatorViewModel : ViewModel(){
    private val _equationText = MutableLiveData("")
    val equationText : LiveData<String> = _equationText
    private val _resultText = MutableLiveData("")
    val resultText : LiveData<String> = _resultText

    private val _historyList = MutableLiveData<List<String>>(emptyList())
    val historyList: LiveData<List<String>> = _historyList

    fun onButtonClick(btn: String){
        Log.i("Clicked Button", btn)

        _equationText.value?.let {
            if(btn == "AC") {
                _equationText.value = ""
                _resultText.value = "0"
                return
            }

            if(btn == "C"){
                if(it.isNotEmpty()){
                    _equationText.value = it.substring(0, it.length - 1)
                }
                return
            }
            if(btn == "=") {
                val result = _resultText.value ?: ""
                if (it.isNotEmpty() && result.isNotEmpty() && it != result) {
                    val historyEntry = "$it = $result"
                    _historyList.value = _historyList.value?.plus(historyEntry)
                }
                _equationText.value = result
                return
            }

            _equationText.value = it + btn

            try {
                _resultText.value = calculateResult(_equationText.value!!)
            }catch (_ : Exception){}
        }
    }
}

fun calculateResult(equation: String): String {
    val context: Context = Context.enter()
    context.optimizationLevel = -1
    val scriptable: Scriptable = context.initStandardObjects()
    return try {
        val result = context.evaluateString(scriptable, equation, "Javascript", 1, null)
        var finalResult = result.toString()

        if (finalResult != "null" && finalResult != "undefined") {
            try {
                val doubleValue = finalResult.toDouble()
                finalResult = BigDecimal.valueOf(doubleValue)
                    .setScale(10, RoundingMode.HALF_UP)
                    .stripTrailingZeros()
                    .toPlainString()
            } catch (e: Exception) {
                // Si no es un número válido, lo dejamos como está
            }
        }
        finalResult
    } catch (e: Exception) {
        "Error"
    } finally {
        Context.exit()
    }
}
