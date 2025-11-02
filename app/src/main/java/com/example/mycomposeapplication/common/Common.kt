package com.example.mycomposeapplication.common

import android.text.style.UnderlineSpan
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mycomposeapplication.activity.MainActivity
import com.example.mycomposeapplication.R
import org.w3c.dom.Text

@Composable
fun CreateNextButton(function: @Composable () -> Unit, text: String){
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.BottomEnd
    ) {
        Button(
            onClick = {
                MainActivity.Companion.Instance.setNextContent{
                    function()
                }
            },
            Modifier.padding(16.dp)
        ) {
            Text(text)
        }
    }
}

@Composable
fun CreateBackground(){
    Image(
        painter = painterResource(R.drawable.background_img),
        modifier = Modifier.fillMaxSize(),
        contentScale = ContentScale.Crop,
        contentDescription = "Фон"
    )
}

@Composable
fun CreatePracticeNameText(practiceName: String){
    Row(
        horizontalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxWidth()
    ){
        CreateText(practiceName, 24.sp, textAlign = TextAlign.Center)
    }
}
@Composable
fun CreateTaskWorkspace(taskName: String, content: @Composable ColumnScope.() -> Unit = {}){
    Column (
        modifier = Modifier.padding(2.dp),
    ){
        CreateText(taskName, 16.sp, textAlign = TextAlign.Left, textDecoration = TextDecoration.Underline)
        Column(
            horizontalAlignment = Alignment.Start,
            modifier = Modifier.padding(5.dp),
        ){
            content()
        }
    }
}

@Composable
private fun CreateText(text: String,
                       fontSize: TextUnit,
                       fontWeight: FontWeight = FontWeight.Bold,
                       color: Color = Color(0xFF1976D2),
                       textAlign: TextAlign = TextAlign.Center,
                       textDecoration: TextDecoration? = null,
                       modifier: Modifier = Modifier){
    Text(
        text = text,
        fontSize = fontSize,
        fontWeight = fontWeight,
        color = color,
        textAlign = textAlign,
        textDecoration = textDecoration,
        modifier = modifier
    )
}
@Composable
fun CreateSpace(){
    Spacer(modifier = Modifier.height(16.dp))
}

