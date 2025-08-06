package com.example.learntogether

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.learntogether.ui.theme.LearnTogetherTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LearnTogetherTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    BodyContent(
                        heading = stringResource(R.string.heading),
                        para1 = stringResource(R.string.para1),
                        para2 = stringResource(R.string.para2)
                    )
                }
            }
        }
    }
}

@Composable
fun BodyContent(heading: String,
                para1: String,
                para2: String,
                modifier: Modifier = Modifier) {
    val image = painterResource(R.drawable.bg_compose_background)

    Box(){
        Column (verticalArrangement = Arrangement.Top,
                modifier = modifier)
        {
            Image(
                painter = image,
                contentDescription = null,
                contentScale = ContentScale.FillWidth
            )

            Text(
            text = heading,
            fontSize = 24.sp,
            modifier = Modifier.padding(16.dp),
            )

            Text(
            text = para1,
            fontSize = 16.sp,
            modifier = Modifier.padding(start = 16.dp, end = 16.dp),
            textAlign = TextAlign.Justify
            )

            Text(
            text = para2,
            fontSize = 16.sp,
            modifier = Modifier.padding(16.dp),
            textAlign = TextAlign.Justify

        )
    }
    }
}


@Preview(showBackground = true)
@Composable
fun LearningTogetherPreview() {
    LearnTogetherTheme {

        BodyContent(
            heading = stringResource(R.string.heading),
            para1 = stringResource(R.string.para1),
            para2 = stringResource(R.string.para2)
        )
    }
}