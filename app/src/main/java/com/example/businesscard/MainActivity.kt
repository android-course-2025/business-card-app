package com.example.businesscard

import android.graphics.drawable.Icon
import android.icu.text.CaseMap
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Email
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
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
                Surface(modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background) {
                    BusinessCard()
                }
            }
        }
    }
}



@Composable
fun NameTitle(name: String, title: String, modifier: Modifier = Modifier) {
    val image = painterResource(R.drawable.ic_computer)
    Column (
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.padding(10.dp)
    ){
        Image(
            painter = image,
            contentDescription = null,
            modifier = Modifier.size(200.dp)
        )
        Text(
            text = name,
            fontSize = 50.sp,
            lineHeight = 60.sp,
            fontWeight = FontWeight.W500,
            textAlign = TextAlign.Center,
        )
        Text(
            text = title,
            fontSize = 22.sp,
            fontWeight = FontWeight.W600,
            textAlign = TextAlign.Center,
            modifier = Modifier.align(Alignment.CenterHorizontally),
            color = Color(0xFF194D80)
        )

    }
}

@Composable
fun ContactInfoContainer(phoneNumber: String, linkIn: String, email: String, modifier: Modifier = Modifier){
    Column (
        verticalArrangement = Arrangement.Center,
//        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.padding(10.dp)
    ){
        ContactInfo(
            text = phoneNumber,
//            icon = painterResource(R.drawable.ic_phone_call)
            icon = Icons.Filled.Call
        )
        ContactInfo(
            text = linkIn,
            icon = Icons.Filled.AccountBox
        )
        ContactInfo(
            text = email,
            icon = Icons.Filled.Email
        )

    }
}

@Composable
fun ContactInfo(text: String, icon: ImageVector, modifier: Modifier = Modifier) {
    Row (
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.padding(5.dp)
    ){
//        Image(
//            painter = icon,
//            contentDescription = null,
//            modifier = Modifier.size(18.dp)
//        )
        Icon(
            imageVector = icon,
            contentDescription = text,
//            tint = iconTint,
            tint = Color(0xFF194D80),
            modifier = Modifier.size(24.dp)
        )
        Text(
            text = text,
            fontSize = 18.sp,
            fontWeight = FontWeight.W500,
            textAlign = TextAlign.Center,
            modifier= Modifier
        )
    }
}


@Composable
fun BusinessCard() {
    Column(
        modifier = Modifier
            .fillMaxSize()  // Fills the entire screen
            .padding(16.dp),
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally,
    ){
        Row {  }
        NameTitle(stringResource(R.string.name), stringResource(R.string.title))
        ContactInfoContainer(
            stringResource(R.string.phone_number),
            stringResource(R.string.linkedin_account),
            stringResource(R.string.mail_address)
        )
    }
}
@Preview(
    showBackground = true,
    showSystemUi = true
    )
@Composable
fun GreetingPreview() {
    BusinessCardTheme {
        BusinessCard()
    }
}