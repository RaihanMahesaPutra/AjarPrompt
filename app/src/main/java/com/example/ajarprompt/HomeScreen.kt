package com.example.ajarprompt

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PieChart
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.firebase.firestore.FirebaseFirestore

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen() {
    // Variable untuk menyimpan data statistik dari Firebase
    var stats by remember { mutableStateOf(AppStats()) }

    // Fungsi untuk mengambil data saat aplikasi dibuka
    LaunchedEffect(Unit) {
        val db = FirebaseFirestore.getInstance()
        db.collection("statistics").document("dashboard_stats")
            .addSnapshotListener { snapshot, e ->
                if (e != null) {
                    Log.w("Home", "Listen failed.", e)
                    return@addSnapshotListener
                }

                if (snapshot != null && snapshot.exists()) {
                    // Mengubah data JSON Firebase menjadi objek Kotlin
                    stats = snapshot.toObject(AppStats::class.java) ?: AppStats()
                }
            }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("AjarPrompt", fontWeight = FontWeight.Bold) }
            )
        }
    ) { paddingValues ->
        // LazyColumn agar bisa discroll
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            // 1. Bagian Header Sambutan
            item {
                Text(
                    text = "Selamat datang di pusat inovasi pembelajaran berbasis AI.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.Gray
                )
            }

            // 2. Kartu Statistik (Notion Style)
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5)), // Warna abu muda ala Notion
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(imageVector = Icons.Default.PieChart, contentDescription = null, tint = Color.DarkGray)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(text = "Statistik", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        }

                        HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))

                        Text("Data saat ini:", fontWeight = FontWeight.Medium)
                        Spacer(modifier = Modifier.height(4.dp))

                        // Menampilkan Data Asli dari Firebase
                        StatRow("Prompt AI", "${stats.total_prompt} jenis prompt")
                        StatRow("Web AI", "${stats.total_web} website")

                        Spacer(modifier = Modifier.height(16.dp))
                        Text("Terakhir ditambahkan:", fontWeight = FontWeight.Medium)
                        Text(stats.last_updated, color = MaterialTheme.colorScheme.primary)
                    }
                }
            }

            // 3. Placeholder untuk Kategori (Akan kita isi nanti)
            item {
                Text("Kategori Prompt", fontWeight = FontWeight.Bold, fontSize = 20.sp, modifier = Modifier.padding(top = 8.dp))
            }
            // Disini nanti kita taruh Grid Kategori
        }
    }
}

// Komponen kecil untuk baris text statistik
@Composable
fun StatRow(label: String, value: String) {
    Row(modifier = Modifier.padding(vertical = 2.dp)) {
        Text(text = "$label : ", fontWeight = FontWeight.SemiBold)
        Text(text = value)
    }
}