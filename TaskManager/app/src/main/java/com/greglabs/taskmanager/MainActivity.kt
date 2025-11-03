package com.greglabs.taskmanager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.layout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.greglabs.taskmanager.ui.theme.TaskManagerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TaskManagerTheme {
                Surface {
                    TasksComplete(
                        message = stringResource(R.string.completed_message),
                        subMessage = stringResource(R.string.congratulation_message)
                    )
                }
            }
        }
    }
}

@Composable
fun TasksComplete(message: String, subMessage: String, modifier: Modifier = Modifier) {
    val ticked = painterResource(R.drawable.ic_task_completed)

    Column(
        modifier = modifier.fillMaxSize().background(Color.White),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = ticked,
            contentDescription = "Completed tasks marker"
        )

        Text(
            text = message,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(0.dp, 25.dp, 0.dp, 8.dp),
            color = Color.Black
        )

        Text(
            text = subMessage,
            fontSize = 16.sp,
            color = Color.Black
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    TasksComplete(
        message = stringResource(R.string.completed_message),
        subMessage = stringResource(R.string.congratulation_message)
    )
}