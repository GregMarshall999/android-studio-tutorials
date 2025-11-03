package com.greglabs.composequadrant

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.greglabs.composequadrant.ui.theme.ComposeQuadrantTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeQuadrantTheme {
                Content()
            }
        }
    }
}

enum class QuadrantType(val colorValue: Int) {
    CLEAR(R.color.clear_purple),
    DEEP(R.color.deep_purple),
    LIGHT(R.color.light_purple),
    PALE(R.color.pale_purple);
}

@Composable
fun Content(modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxSize()) {
        Row(modifier = Modifier.weight(1f)) {
            Quadrant(
                title = stringResource(R.string.q1_title),
                content = stringResource(R.string.q1_content),
                modifier = Modifier.weight(1f).fillMaxSize(),
                quadrantType = QuadrantType.PALE
            )
            Quadrant(
                title = stringResource(R.string.q2_title),
                content = stringResource(R.string.q2_content),
                modifier = Modifier.weight(1f).fillMaxSize(),
                quadrantType = QuadrantType.LIGHT
            )
        }
        Row(modifier = Modifier.weight(1f)) {
            Quadrant(
                title = stringResource(R.string.q3_title),
                content = stringResource(R.string.q3_content),
                modifier = Modifier.weight(1f).fillMaxSize(),
                quadrantType = QuadrantType.DEEP
            )
            Quadrant(
                title = stringResource(R.string.q4_title),
                content = stringResource(R.string.q4_content),
                modifier = Modifier.weight(1f).fillMaxSize()
            )
        }
    }
}

@Composable
fun Quadrant(
    modifier: Modifier = Modifier,
    title: String,
    content: String,
    quadrantType: QuadrantType = QuadrantType.CLEAR
) {
    Column(
        modifier = modifier
            .background(colorResource(quadrantType.colorValue))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = title,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(0.dp, 0.dp, 0.dp, 16.dp)
        )
        Text(
            text = content,
            textAlign = TextAlign.Justify
        )
    }
}

@Composable
@Preview(showBackground = true)
fun QuadrantsPreview() {
    ComposeQuadrantTheme {
        Content()
    }
}