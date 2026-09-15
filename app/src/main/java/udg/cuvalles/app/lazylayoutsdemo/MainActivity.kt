package udg.cuvalles.app.lazylayoutsdemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun MainScreen(modifier: Modifier = Modifier) {
    // Lista de 20 tareas de prueba
    val taskList = remember {
        listOf(
            TaskModel(1, "Estudiar Jetpack Compose", "Escuela", true),
            TaskModel(2, "Hacer la práctica de LazyLayouts", "Escuela", false),
            TaskModel(3, "Comprar despensa", "Hogar", false),
            TaskModel(4, "Revisar correo universitario", "Escuela", true),
            TaskModel(5, "Hacer ejercicio 30 min", "Salud", true),
            TaskModel(6, "Limpiar el escritorio de trabajo", "Hogar", false),
            TaskModel(7, "Avanzar proyecto de software", "Escuela", false),
            TaskModel(8, "Pagar servicio de internet", "Finanzas", true),
            TaskModel(9, "Tomar 2 litros de agua", "Salud", true),
            TaskModel(10, "Leer 10 páginas de un libro", "Personal", false),
            TaskModel(11, "Repasar estructuras de datos", "Escuela", false),
            TaskModel(12, "Lavar la ropa", "Hogar", true),
            TaskModel(13, "Organizar archivos de la PC", "Trabajo", false),
            TaskModel(14, "Configurar repositorio GitHub", "Escuela", true),
            TaskModel(15, "Planificar la semana", "Personal", false),
            TaskModel(16, "Dormir 8 horas", "Salud", true),
            TaskModel(17, "Preparar la mochila", "Escuela", true),
            TaskModel(18, "Hacer respaldo del teléfono", "Tecnología", false),
            TaskModel(19, "Practicar Kotlin en Android Studio", "Escuela", true),
            TaskModel(20, "Entregar tarea en la plataforma", "Escuela", false)
        )
    }

    val categories = listOf("Todas", "Escuela", "Hogar", "Salud", "Personal", "Finanzas", "Trabajo", "Tecnología")
    var selectedCategory by remember { mutableStateOf("Todas") }

    val filteredTasks = if (selectedCategory == "Todas") {
        taskList
    } else {
        taskList.filter { it.category == selectedCategory }
    }


    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        item {
            FilledCardExample()
        }


        item {
            Text(
                text = "Categorías de Tareas",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }


        item {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(categories) { category ->
                    FilterChip(
                        selected = category == selectedCategory,
                        onClick = { selectedCategory = category },
                        label = { Text(category) }
                    )
                }
            }
        }


        item {
            Text(
                text = "Mis Tareas (${filteredTasks.size})",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }

        
        items(filteredTasks) { task ->
            TaskItemCard(task = task)
        }
    }
}

@Composable
fun FilledCardExample() {
    var contLikes by remember { mutableIntStateOf(0) }
    var title by remember { mutableStateOf("Alondra Lizbeth") }
    var subtext by remember { mutableStateOf("Estudiante de tecnologías de la información") }

    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant,
        ),
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp),
                contentAlignment = Alignment.TopCenter
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(100.dp)
                        .background(Color(0xFFCCCCCC))
                ) {
                    Text(
                        text = "Image",
                        color = Color.White,
                        fontSize = 14.sp,
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(12.dp)
                    )
                }

                Box(
                    modifier = Modifier
                        .size(100.dp)
                        .align(Alignment.BottomCenter)
                        .clip(CircleShape)
                        .background(Color(0xFFE0E0E0)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "👤",
                        fontSize = 40.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                textStyle = LocalTextStyle.current.copy(
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                ),
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = subtext,
                onValueChange = { subtext = it },
                textStyle = LocalTextStyle.current.copy(
                    fontSize = 14.sp,
                    textAlign = TextAlign.Center
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = { },
                    modifier = Modifier
                        .weight(1f)
                        .height(40.dp),
                    border = BorderStroke(1.dp, Color(0xFFA0A0A0))
                ) {
                    Text(text = "Button", color = Color.Blue)
                }

                Button(
                    onClick = { },
                    modifier = Modifier
                        .weight(1f)
                        .height(40.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFCCCCCC))
                ) {
                    Text(text = "Button", color = Color.Blue)
                }
            }

            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = { contLikes++ },
                    modifier = Modifier.height(40.dp)
                ) {
                    Text(text = "Me gusta")
                }

                Text(
                    text = "❤️",
                    fontSize = 20.sp
                )

                Text(
                    text = "$contLikes Me gusta",
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun TaskItemCard(task: TaskModel) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = if (task.isCompleted) Color(0xFFE8F5E9) else Color(0xFFFFF3E0)
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = task.title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
                Text(
                    text = "Categoría: ${task.category}",
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }

            Text(
                text = if (task.isCompleted) "✓ Completada" else "⏳ Pendiente",
                color = if (task.isCompleted) Color(0xFF2E7D32) else Color(0xFFE65100),
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MaterialTheme {
        MainScreen()
    }
}