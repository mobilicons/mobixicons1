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
    val blue = Color(0xFF2878F0)

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF5F8FF))
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(35.dp))

            Text(
                text = "Mobixicons",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = blue
            )

            Text(
                text = "میانبرهای خودت رو بساز!",
                fontSize = 15.sp,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(35.dp))

            HomeButton("✨ ساخت آیکون جدید", blue)

            HomeButton("🎨 آیکون‌های من", Color(0xFF438DEB))

            HomeButton("⚙️ تنظیمات", Color(0xFF6B9DEB))

            Spacer(modifier = Modifier.weight(1f))

            Text(
                text = "ساخته شده با Mobixicons",
                color = Color.Gray,
                fontSize = 12.sp
            )
        }
    }
}

@Composable
fun HomeButton(title: String, color: Color) {
    Button(
        onClick = { },
        modifier = Modifier
            .fillMaxWidth()
            .height(65.dp)
            .padding(vertical = 5.dp),
        shape = RoundedCornerShape(18.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = color
        )
    ) {
        Text(
            text = title,
            fontSize = 17.sp,
            fontWeight = FontWeight.Bold
        )
    }
}
