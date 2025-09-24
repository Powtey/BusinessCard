package com.example.businesscard

import android.os.Bundle
//import android.view.Surface
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
//import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.businesscard.ui.theme.BusinessCardTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BusinessCardTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFF073042) // Couleur de fond pour le style
                ) {
                    BusinessCard()
                }
            }
        }
    }
}

@Composable
fun BusinessCard() {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Section du haut : Logo, nom et titre
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = R.drawable.android_logo),
                contentDescription = "Logo Android",
                modifier = Modifier
                    .size(120.dp)
                    .padding(bottom = 8.dp)
            )
            Text(
                text = "PAUL ELIEL GUEI",
                fontSize = 40.sp,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Developpeur",
                fontSize = 20.sp,
                color = Color(0xFF3ddc84)
            )
        }

        Spacer(Modifier.height(160.dp)) // Espace entre les deux sections

        // Section du bas : Informations de contact
        Column(
            horizontalAlignment = Alignment.Start,
            modifier = Modifier.padding(horizontal = 64.dp)
        ) {
            ContactRow(
                icon = Icons.Default.Phone,
                text = "+00 (00) 000 000",
                contentDescription = " +225 07 68 86 26 13"
            )
            ContactRow(
                icon = Icons.Default.Share,
                text = "@eliel_saint",
                contentDescription = "Identifiant de réseau social"
            )
            ContactRow(
                icon = Icons.Default.Email,
                text = "elielguei@gmail.com",
                contentDescription = "Adresse email"
            )
        }
    }
}
@Composable
fun ContactRow(icon: androidx.compose.ui.graphics.vector.ImageVector, text: String, contentDescription: String) {
    Row(
        modifier = Modifier.padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = contentDescription,
            tint = Color(0xFF3ddc84)
        )
        Spacer(Modifier.padding(start = 24.dp))
        Text(
            text = text,
            color = Color.White
        )
    }
}
@Preview(showBackground = true)
@Composable
fun BusinessCardPreview() {
    BusinessCardTheme  {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Color(0xFF073042)
        ) {
            BusinessCard()
        }

    }
}