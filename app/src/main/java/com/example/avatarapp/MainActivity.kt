package com.example.avatarapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                AvatarScreen()
            }
        }
    }
}

@Composable
fun AvatarScreen() {
    // state untuk setiap komponen wajah
    var showBrow by remember { mutableStateOf(true) }
    var showEye by remember { mutableStateOf(true) }
    var showNose by remember { mutableStateOf(true) }
    var showMouth by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {

            Image(
                painter = painterResource(id = R.drawable.face_base),
                contentDescription = "Base Face",
                contentScale = ContentScale.Fit
            )
            if (showBrow) {
                Image(
                    painter = painterResource(id = R.drawable.brow),
                    contentDescription = "Brow",
                    modifier = Modifier
                        .offset(y = (-43).dp),
                    contentScale = ContentScale.Fit
                )
            }
            if (showEye) {
                Image(
                    painter = painterResource(id = R.drawable.eyes),
                    contentDescription = "Eyes",
                    modifier = Modifier
                        .offset(y = (5).dp),
                    contentScale = ContentScale.Fit
                )
            }
            if (showNose) {
                Image(
                    painter = painterResource(id = R.drawable.nose),
                    contentDescription = "Nose",
                    modifier = Modifier
                        .offset(y = 45.dp),
                    contentScale = ContentScale.Fit
                )
            }
            if (showMouth) {
                Image(
                    painter = painterResource(id = R.drawable.mount),
                    contentDescription = "Mouth",
                    modifier = Modifier
                        .offset(y = 100.dp),
                    contentScale = ContentScale.Fit
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Checkbox baris
        Row(
            horizontalArrangement = Arrangement.SpaceEvenly,
            modifier = Modifier.fillMaxWidth()
        ) {
            FaceCheckbox("Brow", showBrow) { showBrow = it }
            FaceCheckbox("Eye", showEye) { showEye = it }
            FaceCheckbox("Nose", showNose) { showNose = it }
            FaceCheckbox("Mouth", showMouth) { showMouth = it }
        }
    }
}

@Composable
fun FaceCheckbox(label: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Checkbox(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = CheckboxDefaults.colors()
        )
        Text(text = label, style = MaterialTheme.typography.bodyMedium)
    }
}

@Preview(showBackground = true)
@Composable
fun AvatarScreenPreview() {
    MaterialTheme {
        AvatarScreen()
    }
}