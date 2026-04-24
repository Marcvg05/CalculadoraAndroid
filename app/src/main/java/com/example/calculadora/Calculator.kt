package com.example.calculadora

import android.widget.Button
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


val buttonList= listOf(
    "C","(",")","/",
    "7","8","9","*",
    "4","5","6","-",
    "1","2","3","+",
    "AC","0",".","="
)
@Composable

fun Calculator( modifier: Modifier = Modifier, viewModel: CalculatorViewModel){
    val equationText = viewModel.equationText.observeAsState()
    val resultText = viewModel.resultText.observeAsState()
    val historyList = viewModel.historyList.observeAsState(emptyList())

    Box(modifier = modifier){
        Column(
            modifier= Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.End)
        {
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxSize(),
                reverseLayout = true
            ) {
                items(historyList.value.reversed()) { historyItem ->
                    Text(
                        text = historyItem,
                        style = TextStyle(
                            fontSize = 20.sp,
                            color = Color.Gray,
                            textAlign = TextAlign.End
                        ),
                        modifier = Modifier.padding(vertical = 4.dp, horizontal = 16.dp)
                    )
                }
            }

            Text(
                text = equationText.value?:"",
                style = TextStyle(
                    fontSize = 30.sp,
                    textAlign = TextAlign.End),
                maxLines = 5,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = resultText.value?:"",
                style = TextStyle(
                    fontSize = 60.sp,
                    textAlign = TextAlign.End),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(10.dp))

            val configuration = LocalConfiguration.current
            val screenWidth = configuration.screenWidthDp.dp
            val buttonSpacing = 4.dp
            val buttonSize = (screenWidth - (buttonSpacing * 10)) / 4

            LazyVerticalGrid(
                columns = GridCells.Fixed(4),
                modifier = Modifier.fillMaxWidth(),
                userScrollEnabled = false
            ) {
                items(buttonList) { buttonText ->
                    CalculatorButton(buttonText, buttonSize) {
                        viewModel.onButtonClick(buttonText)
                    }
                }
            }
        }
    }
}

@Composable
fun CalculatorButton(btn: String, size: Dp, onClick: () -> Unit) {
    Box(modifier = Modifier.padding(4.dp)) {
        FloatingActionButton(
            onClick = onClick,
            modifier = Modifier.size(size),
            shape = CircleShape,
            contentColor = Color.White,
            containerColor = getColor(btn)
        )
        {
            Text(text = btn, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }
    }
}

fun getColor(btn: String): Color {
    if (btn == "C" || btn == "AC") {
        return Color(0xFFFF0000) // RED
    }
    if (btn == "(" || btn == ")") {
        return Color(0xFF309800) // Green
    }
    if (btn == "+" || btn == "-" || btn == "*" || btn == "/" || btn == "=") {
        return Color(0xFFFF9800) // ORANGE
    }
    return Color(0xFF777B7E) // Grey

}