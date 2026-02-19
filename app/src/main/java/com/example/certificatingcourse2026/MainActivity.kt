package com.example.certificatingcourse2026

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.contentValuesOf
import com.example.certificatingcourse2026.ui.theme.CertificatingCourse2026Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CertificatingCourse2026Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CertificatingCourse(
                        name = "Fonseca González Francisco",
                        course = "Curso",
                        number = 10,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun CertificatingCourse(name: String, course: String, number: Number, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(all=30.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Box(modifier = modifier.fillMaxWidth()){ //Escudos
            Image(
                painter = painterResource(
                    id = R.drawable.monsteruniversity
                ),
                contentDescription = null,
                modifier = modifier
                    .size(50.dp,50.dp),

            )
            Image(
                painter = painterResource(
                    id = R.drawable.hogwarts
                ),
                contentDescription = null,
                modifier = modifier
                    .size(50.dp,50.dp)
                    .align(Alignment.CenterEnd)

            )
        }
        Text(       //renglon 1
            text = "Monsters University",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = modifier
                .fillMaxWidth(),
            textAlign = TextAlign.Center
        )
        Text(       //renglon 2
            text = "This certificate is presented to:",
            fontSize = 13.sp,
            modifier = modifier
                .fillMaxWidth(),
            textAlign = TextAlign.Center
        )
        Box() {     //renglon 3
            Image(
                painter = painterResource(
                    id = R.drawable.medalla
                ),
                contentDescription = null,
                modifier = modifier
                    .fillMaxWidth()
                    .height(90.dp),
                alpha = 0.4F,
            )
            Text(
                text = name,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                textAlign = TextAlign.Center,
                modifier = modifier.fillMaxWidth()
            )
        }
        Text(       //renglon 4
            text = "has completed a $number hours course on",
            fontSize = 13.sp,
            modifier = modifier
                .fillMaxWidth(),
            textAlign = TextAlign.Center

        )
        Text(       //renglon 5
            text = course,
            fontSize = 15.sp,
            modifier = modifier
                .fillMaxWidth(),
            textAlign = TextAlign.Center
        )
        Box(modifier = modifier //renglon 6
            .fillMaxWidth()
            .height(80.dp)
            .padding(vertical = 10.dp)
        ){
            Box(modifier = modifier
                .fillMaxWidth()
                .height(40.dp)
            ) {
                Image(
                    painter = painterResource(
                        id = R.drawable.firma1
                    ),
                    contentDescription = null,
                    modifier = modifier
                        .align(Alignment.Center)
                        .padding(start = 160.dp)
                )
                Image(
                    painter = painterResource(
                        id = R.drawable.firma2
                    ),
                    contentDescription = null,
                    modifier = modifier
                        .align(Alignment.Center)
                        .padding(end = 160.dp)
                )
            }
            Text(
                text = "Nelly Delgadillo",
                modifier = modifier
                    .align(Alignment.BottomCenter)
                    .padding(start = 160.dp),
                fontSize = 10.sp
            )
            Text(
                text = "Juan Espinosa",
                modifier = modifier
                    .align(Alignment.BottomCenter)
                    .padding(end = 160.dp),
                fontSize = 10.sp
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CertificatingCourse() {
    CertificatingCourse2026Theme {
        CertificatingCourse("Fonseca González Francisco","Innovation",10)
    }
}