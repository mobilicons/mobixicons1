package com.mobixicons.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MobixiconsApp()
        }
    }
}

@Composable
fun MobixiconsApp() {
    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF5F8FF))
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(40.dp))

            Text(
                "Mobixicons",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF2878F0)
            )

            Text("میانبرهای خودت رو بساز!")

            Spacer(Modifier.height(35.dp))

            HomeButton("✨ ساخت آیکون جدید")
            HomeButton("🎨 آیکون‌های من")
            HomeButton("⚙️ تنظیمات")
        }
    }
}

@Composable
fun HomeButton(title: String) {
    Button(
        onClick = {},
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 7.dp)
            .height(60.dp),
        shape = RoundedCornerShape(18.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xFF2878F0)
        )
    ) {
        Text(title, fontSize = 17.sp)
    }
}
