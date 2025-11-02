package com.example.mycomposeapplication.practices

import android.R
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mycomposeapplication.common.CreateBackground
import com.example.mycomposeapplication.common.CreateNextButton
import com.example.mycomposeapplication.common.CreatePracticeNameText
import com.example.mycomposeapplication.common.CreateSpace
import com.example.mycomposeapplication.common.CreateTaskWorkspace
import com.example.mycomposeapplication.ui.theme.MyComposeApplicationTheme
import kotlinx.coroutines.delay


@Composable
fun Practice13Content() {
    CreateBackground();

    Column (
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ){
        CreatePracticeNameText("Practice 13");

        CreateSpace();

        AddWithDelayTexts()

        CreateSpace();

        RowWithButtons();

        CreateSpace();

        Questions()

        CreateSpace();

        SwitchesFromGif()

        CreateSpace();
    }

    CreateNextButton({ Practice14Content() }, "Practice 14")
}

@Composable
fun AddWithDelayTexts() {

    CreateTaskWorkspace("Task 1"){
        var textsCount: Int by remember { mutableIntStateOf(0) }

        LaunchedEffect(Unit) {
            repeat(15) {
                delay(250)
                textsCount++
            }
        }

        repeat(textsCount) {
            val localNumber: Int = it;
            Text("Text ${localNumber + 1}")
        }
    }
}
@Composable
fun RowWithButtons() {
    var textState by remember { mutableStateOf("Click button") }

    CreateTaskWorkspace("Task 2"){
        Row(
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxSize()
        ){
            Text(
                text = textState,
                style = TextStyle(shadow = Shadow(
                    color = Color.Black,
                    offset = Offset(0f,0f),
                    blurRadius = 2f
                ))
            )
            Spacer(modifier = Modifier.height(5.dp))
        }

        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxSize()
        ) {
            Button(
                onClick = {
                    textState = "Text changed by simple button"
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF2196F3)
                )
            ) {
                Text(
                    text = "Change text",
                    color = Color.Black
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            IconButton(
                onClick = {
                    textState = "Text changed by icon button"
                },
                modifier = Modifier.background(Color(0xFF2196F3))

            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_menu_edit),
                    contentDescription = "Edit",
                    tint = Color.Black,

                )
            }
        }
    }
}
@Composable
fun Questions() {
    var showResults by remember { mutableStateOf(false) }
    val answersState = remember { mutableStateListOf(false, false, false) }

    CreateTaskWorkspace("Task 3") {
        Text(
            text = "Survey",
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF1976D2)
        )

        val questions = listOf(
            "true",
            "false",
            "true"
        )
        val correctAnswers = listOf(true, false, true)

        questions.forEachIndexed { index, question ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .toggleable(
                        value = answersState[index],
                        onValueChange = { answersState[index] = it }
                    )
                    .padding(start = 8.dp)
            ) {
                Checkbox(
                    checked = answersState[index],
                    onCheckedChange = { answersState[index] = it },
                    colors = CheckboxDefaults.colors(
                        checkedColor = Color(0xFF1976D2)
                    )
                )
                Text(
                    text = question,
                    modifier = Modifier.padding(start = 8.dp),
                    color = Color(0xFF1976D2)
                )
            }
        }

        Row(
            horizontalArrangement = Arrangement.SpaceBetween, // ← центрируем по горизонтали
            verticalAlignment = Alignment.CenterVertically, // ← выравниваем по вертикали
            modifier = Modifier.fillMaxWidth() // ← занимаем всю ширину
        ) {
            Button(
                onClick = { showResults = true },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF1976D2)
                ),
            ) {
                Text(
                    text = "Check",
                    color = Color.Black
                )
            }

            if (showResults) {
                val isCorrect = answersState.mapIndexed { index, answer ->
                    answer == correctAnswers[index]
                }.all { it }

                Text(
                    text = if (isCorrect) "✅ Correct!" else "❌ Incorrect",
                    fontSize = 16.sp,
                    color = if (isCorrect) Color(0xFF388E3C) else Color(0xFFD32F2F),
                    fontWeight = FontWeight.Bold,

                )
            }
        }
    }
}
@Composable
fun SwitchesFromGif() {
    val switchesState = remember { mutableStateListOf(false, false, false) }

    CreateTaskWorkspace("Task 4") {
        switchesState.forEachIndexed { index, isChecked ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .toggleable(
                        value = isChecked,
                        onValueChange = {
                            handleSwitchSelection(index, switchesState)
                        }
                    )
                    .padding(start = 16.dp)
            ) {
                Switch(
                    checked = isChecked,
                    onCheckedChange = {
                        handleSwitchSelection(index, switchesState)
                    },
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = Color(0xFF2196F3),
                        checkedTrackColor = Color(0x1E03A9F4)
                    )
                )
                Text(
                    text = "Switcher ${index + 1}",
                    modifier = Modifier.padding(start = 8.dp),
                    color = Color(0xFF455A64)
                )
            }
        }
    }
}
// Функция для обработки выбора переключателей
private fun handleSwitchSelection(selectedIndex: Int, switchesState: MutableList<Boolean>) {
    val currentState = switchesState.toList()
    val isCurrentlySelected = currentState[selectedIndex]

    if (!isCurrentlySelected) {
        // Если выбираем новый переключатель
        val selectedCount = currentState.count { it }
        if (selectedCount >= 2) {
            // Находим следующий по порядку активный переключатель для выключения
            var indexToDisable = (selectedIndex + 1) % 3
            while (!currentState[indexToDisable]) {
                indexToDisable = (indexToDisable + 1) % 3
            }
            switchesState[indexToDisable] = false
        }
    }

    switchesState[selectedIndex] = !isCurrentlySelected
}

@Preview(showBackground = true)
@Composable
fun Practice13Preview(){
    MyComposeApplicationTheme {
        Practice13Content()
    }
}