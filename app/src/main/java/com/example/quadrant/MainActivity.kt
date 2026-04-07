package com.example.quadrant

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.quadrant.ui.theme.QuadrantTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            QuadrantTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ComposeQuadrantApp(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun ComposeQuadrantApp(modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxWidth()) {
        Row(modifier = Modifier.weight(1f)) {
            QuadrantText(
                title = stringResource(R.string.title_quadrant_text_composable),
                description = stringResource(R.string.description_quadrant_text_composable),
                backgroundColor = Color(0xFFEADDFF),
                modifier = Modifier.weight(1f).fillMaxSize()
            )
            QuadrantText(
                title = stringResource(R.string.title_quadrant_image_composable),
                description = stringResource(R.string.description_quadrant_image_composable),
                backgroundColor = Color(0xFFD0BCFF),
                modifier = Modifier.weight(1f).fillMaxSize()
            )
        }
        Row(modifier = Modifier.weight(1f)) {
            QuadrantText(
                title = stringResource(R.string.title_quadrant_row_composable),
                description = stringResource(R.string.description_quadrant_row_composable),
                backgroundColor = Color(0xFFB69DF8),
                modifier = Modifier.weight(1f).fillMaxSize()
            )
            QuadrantText(
                title = stringResource(R.string.title_quadrant_column_composable),
                description = stringResource(R.string.description_quadrant_column_composable),
                backgroundColor = Color(0xFFF6EDFF),
                modifier = Modifier.weight(1f).fillMaxSize()
            )
        }
    }
}

@Composable
fun QuadrantText(
    title: String,
    description: String,
    backgroundColor: Color,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .background(backgroundColor)
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = title,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        Text(
            text = description,
            textAlign = TextAlign.Justify
        )
    }
}

@Preview(showBackground = true)
@Composable
fun QuadrantTextPreview() {
    QuadrantTheme {
        QuadrantText(
            title = stringResource(R.string.title_quadrant_text_composable),
            description = stringResource(R.string.description_quadrant_text_composable),
            backgroundColor = Color(0xFFEADDFF)
        )
    }
}