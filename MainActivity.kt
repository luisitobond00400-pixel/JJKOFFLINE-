package com.example.jjkaisenoffline

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF101014)
private val Panel = Color(0xFF1B1B22)
private val Accent = Color(0xFFB51F32)
private val TextMain = Color(0xFFF4F1F1)
private val TextMuted = Color(0xFFAAA6AE)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { JJKApp() }
    }
}

@Composable
fun JJKApp() {
    var selectedChapter by remember { mutableStateOf<String?>(null) }
    var importedUris by remember { mutableStateOf(listOf<Uri>()) }
    var status by remember { mutableStateOf("Todavía no hay capítulos importados.") }

    val picker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenMultipleDocuments()
    ) { uris ->
        if (uris.isNotEmpty()) {
            importedUris = importedUris + uris
            status = "${importedUris.size} imagen(es) añadida(s) a la biblioteca."
        }
    }

    MaterialTheme(colorScheme = darkColorScheme(
        background = Background,
        surface = Panel,
        primary = Accent,
        onBackground = TextMain,
        onSurface = TextMain
    )) {
        Surface(Modifier.fillMaxSize(), color = Background) {
            Column(Modifier.fillMaxSize().padding(18.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("JJK", color = Accent, fontSize = 30.sp, fontWeight = FontWeight.Black)
                    Spacer(Modifier.width(10.dp))
                    Column {
                        Text("KAISEN", color = TextMain, fontSize = 19.sp, fontWeight = FontWeight.Bold)
                        Text("OFFLINE READER", color = TextMuted, fontSize = 10.sp, letterSpacing = 2.sp)
                    }
                }
                Spacer(Modifier.height(22.dp))

                if (selectedChapter == null) {
                    Text("Biblioteca", color = TextMain, fontSize = 25.sp, fontWeight = FontWeight.Bold)
                    Text("Tu manga, disponible sin conexión.", color = TextMuted, fontSize = 13.sp)
                    Spacer(Modifier.height(18.dp))
                    Card(colors = CardDefaults.cardColors(containerColor = Panel)) {
                        Column(Modifier.fillMaxWidth().padding(16.dp)) {
                            Text("JUJUTSU KAISEN", color = TextMain, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                            Spacer(Modifier.height(6.dp))
                            Text("Lector local • Android", color = TextMuted, fontSize = 12.sp)
                            Spacer(Modifier.height(14.dp))
                            Button(
                                onClick = { picker.launch(arrayOf("image/*", "application/pdf")) },
                                modifier = Modifier.fillMaxWidth()
                            ) { Text("Importar páginas o archivos") }
                            Text(status, color = TextMuted, fontSize = 11.sp)
                        }
                    }
                    Spacer(Modifier.height(18.dp))
                    Text("Capítulos", color = TextMain, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(8.dp))
                    val chapters = listOf("Capítulo 1", "Capítulo 2", "Capítulo 3")
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(chapters) { chapter ->
                            Card(
                                modifier = Modifier.fillMaxWidth().clickable { selectedChapter = chapter },
                                colors = CardDefaults.cardColors(containerColor = Panel)
                            ) {
                                Row(
                                    Modifier.fillMaxWidth().padding(15.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(chapter, color = TextMain)
                                    Text("Abrir", color = Accent, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                    Spacer(Modifier.weight(1f))
                    Text("Aviso: el catálogo es una plantilla. Importa contenido que tengas derecho a usar.",
                        color = TextMuted, fontSize = 10.sp)
                } else {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("‹  Biblioteca", color = Accent, modifier = Modifier.clickable { selectedChapter = null })
                    }
                    Spacer(Modifier.height(18.dp))
                    Text(selectedChapter!!, color = TextMain, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(10.dp))
                    Text(
                        "Este es el espacio del lector. Importa imágenes o documentos desde la biblioteca para leerlos sin Internet.",
                        color = TextMuted
                    )
                    Spacer(Modifier.height(18.dp))
                    Text("Archivos importados: ${importedUris.size}", color = TextMain)
                    importedUris.forEachIndexed { index, _ ->
                        Text("Página/archivo ${index + 1}", color = TextMuted, modifier = Modifier.padding(top = 6.dp))
                    }
                    Spacer(Modifier.weight(1f))
                    Button(onClick = { picker.launch(arrayOf("image/*", "application/pdf")) },
                        modifier = Modifier.fillMaxWidth()) { Text("Añadir páginas") }
                }
            }
        }
    }
}
