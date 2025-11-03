package com.greglabs.businesscard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Spacer
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Email
import androidx.compose.material3.Icon
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.greglabs.businesscard.ui.theme.BusinessCardTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BusinessCardTheme {
                Surface {
                    Card()
                }
            }
        }
    }
}

@Composable
fun Card(modifier: Modifier = Modifier) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(R.color.android_green)),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Spacer(modifier = Modifier)
        Me(modifier = modifier)
        Contact(modifier = modifier.padding(0.dp, 0.dp, 0.dp, 50.dp))
    }
}

@Composable
fun Me(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            modifier = Modifier
                .fillMaxWidth(0.25f)
                .aspectRatio(1f)
                .background(colorResource(R.color.android_background)),
            painter = painterResource(R.drawable.android_logo),
            contentDescription = "Android Logo"
        )
        Text(
            modifier = Modifier.padding(0.dp, 10.dp),
            text = "Gregory Marshall",
            fontSize = 30.sp,
            color = Color.Black
        )
        Text(
            text = "Software Engineer",
            color = colorResource(R.color.text_green),
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun Contact(modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        Row(modifier = Modifier.padding(bottom = 12.dp)) {
            Icon(
                modifier = Modifier.padding(end = 16.dp),
                imageVector = Icons.Default.Phone,
                contentDescription = "Phone icon",
                tint = colorResource(R.color.text_green)
            )
            Text(
                text = "06.51.14.72.19",
                color = Color.Black
            )
        }
        Row(modifier = Modifier.padding(bottom = 12.dp)) {
            Icon(
                modifier = Modifier.padding(end = 16.dp),
                imageVector = Icons.Default.Share,
                contentDescription = "Share icon",
                tint = colorResource(R.color.text_green)
            )
            Text(
                text = "www.greg-labs.com",
                color = Color.Black
            )
        }
        Row {
            Icon(
                modifier = Modifier.padding(end = 16.dp),
                imageVector = Icons.Default.Email,
                contentDescription = "Email icon",
                tint = colorResource(R.color.text_green)
            )
            Text(
                text = "gregory.marshall999@gmail.com",
                color = Color.Black
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    BusinessCardTheme {
        Card()
    }
}