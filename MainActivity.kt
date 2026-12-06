package com.sipcalling

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF101D35)
private val Blue = Color(0xFF2878E8)
private val Pale = Color(0xFFEAF2FF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { SipCallingApp() }
    }
}

@Composable
fun SipCallingApp() {
    var number by remember { mutableStateOf("") }
    var selected by remember { mutableStateOf("SIM 1") }
    var sip1 by remember { mutableStateOf("SIP 1") }
    var sip2 by remember { mutableStateOf("SIP 2") }
    var showSettings by remember { mutableStateOf(false) }

    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Blue,
            background = Color(0xFFF5F7FB),
            surface = Color.White
        )
    ) {
        Surface(Modifier.fillMaxSize(), color = Color(0xFFF5F7FB)) {
            Column(Modifier.fillMaxSize().padding(20.dp)) {
                Text("SIP Calling", color = Navy, fontSize = 30.sp, fontWeight = FontWeight.Bold)
                Text("SIM ও SIP কলিং অ্যাপ", color = Color.Gray, fontSize = 14.sp)
                Spacer(Modifier.height(22.dp))

                if (showSettings) {
                    Text("SIP Account Settings", fontSize = 21.sp, fontWeight = FontWeight.Bold, color = Navy)
                    Spacer(Modifier.height(12.dp))
                    OutlinedTextField(value = sip1, onValueChange = { sip1 = it }, label = { Text("SIP 1 নাম") }, modifier = Modifier.fillMaxWidth())
                    Spacer(Modifier.height(10.dp))
                    OutlinedTextField(value = sip2, onValueChange = { sip2 = it }, label = { Text("SIP 2 নাম") }, modifier = Modifier.fillMaxWidth())
                    Spacer(Modifier.height(16.dp))
                    Button(onClick = { showSettings = false }, modifier = Modifier.fillMaxWidth()) { Text("Save") }
                } else {
                    Card(shape = RoundedCornerShape(22.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
                        Column(Modifier.padding(16.dp)) {
                            Text("নম্বর লিখুন", color = Color.Gray)
                            OutlinedTextField(
                                value = number,
                                onValueChange = { number = it },
                                placeholder = { Text("01XXXXXXXXX") },
                                modifier = Modifier.fillMaxWidth()
                            )
                            Spacer(Modifier.height(16.dp))
                            Text("কল করার অ্যাকাউন্ট নির্বাচন করুন", color = Navy, fontWeight = FontWeight.SemiBold)
                            Spacer(Modifier.height(8.dp))
                            listOf("SIM 1", "SIM 2", sip1, sip2).forEach { account ->
                                Row(
                                    Modifier.fillMaxWidth().padding(vertical = 5.dp)
                                        .background(if (selected == account) Pale else Color.White, RoundedCornerShape(14.dp))
                                        .clickable { selected = account }.padding(14.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    RadioButton(selected == account, onClick = { selected = account })
                                    Text(account, color = Navy, fontWeight = FontWeight.Medium)
                                }
                            }
                            Spacer(Modifier.height(12.dp))
                            Button(
                                onClick = { },
                                modifier = Modifier.fillMaxWidth(),
                                enabled = number.isNotBlank(),
                                shape = RoundedCornerShape(14.dp)
                            ) { Text("কল করুন  •  $selected") }
                        }
                    }
                    Spacer(Modifier.height(14.dp))
                    OutlinedButton(onClick = { showSettings = true }, modifier = Modifier.fillMaxWidth()) {
                        Text("SIP Account Settings")
                    }
                    Spacer(Modifier.height(12.dp))
                    Text(
                        "এটি প্রাথমিক UI। SIM কল ও SIP নিবন্ধন/কল চালু করতে পরবর্তী ধাপে Android Telecom এবং SIP engine সংযুক্ত করতে হবে।",
                        color = Color.Gray,
                        fontSize = 12.sp
                    )
                }
            }
        }
    }
}
