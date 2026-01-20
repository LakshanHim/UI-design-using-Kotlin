package com.example.projectone

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.projectone.ui.theme.ProjectOneTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProjectOneTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        GreetingImage()
                        Spacer(modifier = Modifier.height(100.dp))
                        Greeting()
                        Spacer(modifier = Modifier.height(25.dp))
                        RoundedButton()
                    }
                }
            }
        }
    }
}


@Composable
fun RoundedButton() {
    Button(
        onClick = {},
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.size(width = 200.dp, height = 60.dp)
    ) {
        Text(text = "Click")
    }
}

@Composable
fun Greeting(modifier: Modifier = Modifier) {
    Text(
        text = "The parrot is one of nature’s most vibrant and charismatic creatures, instantly " +
                "recognizable by its brilliant, multi-colored plumage and curved, powerful beak. " +
                "Found primarily in tropical and subtropical regions, these birds are renowned " +
                "for their exceptional intelligence and social complexity. ",
        textAlign = TextAlign.Center,
        modifier = modifier.padding(horizontal = 16.dp)
    )
}

@Composable
fun GreetingImage(modifier: Modifier = Modifier) {
    Image(
        painter = painterResource(id = R.drawable.ani1),
        contentDescription = "Profile Image",
        contentScale = ContentScale.Crop,
        modifier = modifier
            .size(200.dp)
            .clip(CircleShape)
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ProjectOneTheme {
        Column {
            GreetingImage()
            Greeting()

        }
    }
}
