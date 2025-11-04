package com.example.mycomposeapplication.practices

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mycomposeapplication.Practice16Content
import com.example.mycomposeapplication.common.CreateBackground
import com.example.mycomposeapplication.common.CreateNextButton
import com.example.mycomposeapplication.common.CreatePracticeNameText
import com.example.mycomposeapplication.ui.theme.MyComposeApplicationTheme


@Composable
fun Practice15Content() {
    CreateBackground();

    CreatePracticeNameText("Practice 15")

    CreateNextButton({ Practice16Content() }, "Practice 16")
}

@Preview(showBackground = true)
@Composable
fun Practice15Preview(){
    MyComposeApplicationTheme {
        Practice15Content()
    }
}