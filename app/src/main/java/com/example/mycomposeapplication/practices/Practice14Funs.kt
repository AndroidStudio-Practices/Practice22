package com.example.mycomposeapplication.practices

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mycomposeapplication.common.CreateBackground
import com.example.mycomposeapplication.common.CreateNextButton
import com.example.mycomposeapplication.common.CreatePracticeNameText
import com.example.mycomposeapplication.common.CreateSpace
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

                ArrangeTexts()
        }

        CreateSpace()
        CreateSpace()
        CreateSpace()
        CreateSpace()
        CreateSpace()
        CreateSpace()

    }

    CreateNextButton({ Practice15Content() }, "Practice 15")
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
    CreateButton("Top Center", Alignment.TopCenter)
    CreateButton("Center End", Alignment.CenterEnd)
    CreateButton("Bottom Center", Alignment.BottomCenter)
    CreateButton("Center Start", Alignment.CenterStart)
}

@Composable
fun BoxScope.ArrangeTexts(){
    Box(modifier = Modifier
        .padding(125.dp)
        .fillMaxSize()){
            Text(
                text = "First text",
                textAlign = TextAlign.Left
            )
    }


}


@Composable
private fun BoxScope.CreateButton(text: String, alignment: Alignment) {
    Button(
        onClick = { /* action */ },
        modifier = Modifier
            .align(alignment)
            .padding(16.dp)
    ) {
        Text(
            text = text,
            fontSize = 10.sp
        )
    }
}

@Preview(showBackground = true)
@Composable
fun Practice14Preview(){
    MyComposeApplicationTheme {
        Practice14Content()
    }
}
