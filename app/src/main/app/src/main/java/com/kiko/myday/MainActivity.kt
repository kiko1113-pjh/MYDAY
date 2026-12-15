package com.kiko.myday

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF142C55)
private val Blue = Color(0xFF3478D4)
private val Background = Color(0xFFF4F7FC)

data class Task(
    val title: String,
    var done: Boolean = false
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MyDayApp()
        }
    }
}

@Composable
fun MyDayApp() {
    val tasks = remember {
        mutableStateListOf(
            Task("Merapikan tempat tidur"),
            Task("Membaca buku 20 menit"),
            Task("Menyelesaikan pekerjaan"),
            Task("Olahraga ringan")
        )
    }

    var newTask by remember { mutableStateOf("") }

    val completed = tasks.count { it.done }
    val progress = if (tasks.isEmpty()) 0f
        else completed.toFloat() / tasks.size

    MaterialTheme {
        Scaffold(
            containerColor = Background,
            bottomBar = {
                NavigationBar(
                    containerColor = Color.White
                ) {
                    NavigationBarItem(
                        selected = true,
                        onClick = {},
                        icon = { Text("⌂", fontSize = 22.sp) },
                        label = { Text("Beranda") }
                    )
                    NavigationBarItem(
                        selected = false,
                        onClick = {},
                        icon = { Text("✓", fontSize = 22.sp) },
                        label = { Text("Tugas") }
                    )
                    NavigationBarItem(
                        selected = false,
                        onClick = {},
                        icon = { Text("▦", fontSize = 22.sp) },
                        label = { Text("Jadwal") }
                    )
                    NavigationBarItem(
                        selected = false,
                        onClick = {},
                        icon = { Text("◉", fontSize = 22.sp) },
                        label = { Text("Profil") }
                    )
                }
            }
        ) { padding ->

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                item {
                    Spacer(Modifier.height(18.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                "MYDAY",
                                color = Navy,
                                fontSize = 27.sp,
                                fontWeight = FontWeight.ExtraBold
                            )
                            Text(
                                "Organize Your Everyday",
                                color = Color.Gray,
                                fontSize = 12.sp
                            )
                        }

                        Box(
                            modifier = Modifier
                                .size(46.dp)
                                .background(Navy, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                "K",
                                color = Color.White,
                                fontSize = 22.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                item {
                    Column {
                        Text(
                            "Halo, Selamat Datang! 👋",
                            fontSize = 23.sp,
                            color = Navy,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "Mari buat hari ini lebih produktif.",
                            color = Color.Gray,
                            fontSize = 14.sp
                        )
                    }
                }

                item {
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = Navy
                        ),
                        shape = RoundedCornerShape(22.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp)
                        ) {
                            Text(
                                "PRODUKTIVITAS HARI INI",
                                color = Color.LightGray,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(Modifier.height(12.dp))

                            Text(
                                "$completed dari ${tasks.size} tugas selesai",
                                color = Color.White,
                                fontSize = 23.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(Modifier.height(14.dp))

                            LinearProgressIndicator(
                                progress = { progress },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(9.dp),
                                color = Color(0xFF69B5FF),
                                trackColor = Color(0xFF395477)
                            )

                            Spacer(Modifier.height(8.dp))

                            Text(
                                "${(progress * 100).toInt()}% tercapai",
                                color = Color.White,
                                fontSize = 12.sp
                            )
                        }
                    }
                }

                item {
                    Text(
                        "Aktivitas Saya",
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Bold,
                        color = Navy
                    )
                }

                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        StatCard(
                            title = "Total Tugas",
                            value = tasks.size.toString(),
                            modifier = Modifier.weight(1f)
                        )
                        StatCard(
                            title = "Selesai",
                            value = completed.toString(),
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                item {
                    Text(
                        "Daftar Tugas",
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Bold,
                        color = Navy
                    )
                }

                item {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedTextField(
                            value = newTask,
                            onValueChange = { newTask = it },
                            modifier = Modifier.weight(1f),
                            placeholder = {
                                Text("Tambah tugas baru...")
                            },
                            singleLine = true,
                            shape = RoundedCornerShape(14.dp)
                        )

                        Spacer(Modifier.width(8.dp))

                        Button(
                            onClick = {
                                if (newTask.isNotBlank()) {
                                    tasks.add(Task(newTask.trim()))
                                    newTask = ""
                                }
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Navy
                            ),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Text("+")
                        }
                    }
                }

                items(tasks.size) { index ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        ),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Checkbox(
                                checked = tasks[index].done,
                                onCheckedChange = {
                                    tasks[index] = tasks[index].copy(
                                        done = it
                                    )
                                },
                                colors = CheckboxDefaults.colors(
                                    checkedColor = Blue
                                )
                            )

                            Text(
                                tasks[index].title,
                                modifier = Modifier.weight(1f),
                                color = if (tasks[index].done)
                                    Color.Gray else Navy,
                                fontSize = 14.sp
                            )
                        }
                    }
                }

                item {
                    Spacer(Modifier.height(10.dp))
                    Text(
                        "MYDAY • Pengembang Kiko",
                        modifier = Modifier.fillMaxWidth(),
                        color = Color.Gray,
                        fontSize = 11.sp
                    )
                    Spacer(Modifier.height(15.dp))
                }
            }
        }
    }
}

@Composable
fun StatCard(
    title: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        shape = RoundedCornerShape(18.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                title,
                color = Color.Gray,
                fontSize = 12.sp
            )
            Spacer(Modifier.height(5.dp))
            Text(
                value,
                color = Navy,
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
