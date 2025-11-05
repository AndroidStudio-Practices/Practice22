package com.example.mycomposeapplication.practices

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mycomposeapplication.Practice16Content
import com.example.mycomposeapplication.common.CreateBackground
import com.example.mycomposeapplication.common.CreateNextButton
import com.example.mycomposeapplication.common.CreatePracticeNameText
import com.example.mycomposeapplication.common.CreateSpace
import com.example.mycomposeapplication.common.CreateTaskWorkspace
import com.example.mycomposeapplication.ui.theme.MyComposeApplicationTheme


@Composable
fun Practice14Content() {
    CreateBackground();

    CreatePracticeNameText("Practice 14")

    Column (
        modifier = Modifier.fillMaxSize()
    ){
        CreateSpace()

        Box(modifier = Modifier
            .padding(vertical = 50.dp)
            .fillMaxSize()){
                ArrangeButtons1()
                ArrangeButtons2()

                ArrangeTexts1()
        }


    }

    CreateNextButton({ Practice16Content() }, "Practice 16")
}

@Composable
fun BoxScope.ArrangeButtons1(){
    CreateButton("Top Start", Alignment.TopStart)
    CreateButton("Top End", Alignment.TopEnd)
    CreateButton("Bottom End", Alignment.BottomEnd)
    CreateButton("Bottom Start", Alignment.BottomStart)
}
@Composable
fun BoxScope.ArrangeButtons2(){
    CreateButton("Top Center", Alignment.TopCenter, 10.dp)
    CreateButton("Center End", Alignment.CenterEnd, 5.dp)
    CreateButton("Bottom Center", Alignment.BottomCenter, 15.dp)
    CreateButton("Center Start", Alignment.CenterStart, 0.dp)
}

@Composable
fun BoxScope.ArrangeTexts1(){
    Box(modifier = Modifier
        .padding(125.dp)
        .fillMaxSize()){
        Column() {
            CreateTaskWorkspace("Task3"){
                Text(
                    text = "First text",
                    fontSize = 20.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .width(80.dp)
                        .border(2.dp, color = Color.Red, shape = androidx.compose.foundation.shape.RoundedCornerShape(5.dp))
                )
                CreateSpace()
                Text(
                    text = "Second text",
                    fontFamily = FontFamily.Serif,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .width(80.dp)
                        .border(2.dp, color = Color.Green, shape = androidx.compose.foundation.shape.CutCornerShape(10.dp))
                )
            }
            CreateTaskWorkspace("Task4") {
                Text(
                    text = "Inner Padding",
                    textAlign = TextAlign.Center,
                    fontStyle = FontStyle.Italic,
                    modifier = Modifier
                        .border(2.dp, Color.White)
                        .padding(
                            start = 24.dp,
                            top = 16.dp,
                            end = 24.dp,
                            bottom = 16.dp
                        )
                )

                Text(
                    text = "External Padding",
                    textAlign = TextAlign.Center,
                    textDecoration = TextDecoration.Underline,
                    modifier = Modifier
                        .padding(
                            start = 24.dp,
                            top = 16.dp,
                            end = 24.dp,
                            bottom = 16.dp
                        )
                        .border(2.dp, Color.Gray),
                )
            }

            CreateTaskWorkspace("Task 5"){
                Text(
                    text = "الطقس اليوم", // Арабский текст
                    textAlign = TextAlign.Start,
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(color = Color.DarkGray)
                        .border(width = 2.dp, color = Color.White)
                        .padding(5.dp)
                )
                Text(
                    text = "الطقس اليوم", // Арабский текст
                    textAlign = TextAlign.Right,
                    color = Color.Gray,
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(width = 2.dp, color = Color.White)
                        .padding(5.dp),
                )
            }
        }
    }
}

@Composable
fun BoxScope.ArrangeTexts2(){
    Column (
        Modifier.padding(vertical = 60.dp)
    ){
        Text(
            text = "LeftPadding",
            modifier = Modifier.padding(start = 10.dp)
        )
    }

}

@Composable
private fun BoxScope.CreateButton(text: String, alignment: Alignment, paddingValue: Dp = 0.dp) {
    val button =
    Button(
        onClick = { /* action */ },
        modifier = Modifier
            .align(alignment)
            .padding(16.dp)
    ) {
        Text(
            text = text,
            fontSize = 10.sp,
            modifier = Modifier.padding( horizontal = paddingValue)
        )
    }
}

@Preview(showBackground = false)
@Composable
fun Practice14Preview(){
    MyComposeApplicationTheme {
        text
    }
}
