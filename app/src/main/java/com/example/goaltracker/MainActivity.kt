package com.example.goaltracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.goaltracker.ui.theme.GoalTrackerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme() {
                GoalApp()
            }
        }
    }
}

@Composable
fun GoalApp() {

    //célok listája
    val goals = remember { mutableStateListOf<Goal>() }

    //dialógus nyitva van-e
    var showDialog by remember { mutableStateOf(false) }

    //új cél szövege
    var newGoalText by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            "Célkitűző",
            modifier = Modifier.fillMaxWidth(),
            style = MaterialTheme.typography.headlineMedium.copy(
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            ),
        )

        // Ha üres a lista
        if (goals.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center,
            ) { Text("Még nincs célkitűzés") }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxWidth()
            ) {
                items(goals) { goal ->
                    GoalItem(
                        goal = goal,
                        onDelete = { goals.remove(goal) })
                }
            }
        }

        Button(
            onClick = { showDialog = true },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp)
        ) {
            Text("Új cél hozzáadása")
        }

        if (showDialog) {
            AlertDialog(
                onDismissRequest = { showDialog = false },
                confirmButton = {
                    TextButton(
                        onClick = {
                            if (newGoalText.isNotBlank()) {
                                goals.add(Goal(newGoalText))
                                newGoalText = ""
                                showDialog = false
                            }
                        }
                    ) { Text("Hozzáadás") }
                },
                dismissButton = {
                    TextButton(onClick = {
                        showDialog = false
                    }) { Text("Mégse") }
                },
                title = { Text("Új célkitűzés") },
                text = {
                    TextField(
                        value = newGoalText,
                        onValueChange = { newGoalText = it },
                        label = { Text("Cél leírása") }
                    )
                }
            )
        }
    }
}

@Composable
fun GoalItem(goal: Goal, onDelete: () -> Unit) {

    var checked by remember { mutableStateOf(goal.done) }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = checked,
            onCheckedChange = {
                checked = it
                goal.done = it
            }
        )
        Text(
            text = goal.name,
            modifier = Modifier
                .weight(1f)
                .padding(start = 8.dp),
            fontWeight = if (goal.done) FontWeight.Light else FontWeight.Normal,
            color = if (goal.done) MaterialTheme.colorScheme.primary.copy(alpha = 0.6f) else MaterialTheme.colorScheme.onBackground
        )
        IconButton(onClick = { onDelete() }) {
            Icon(Icons.Default.Delete, contentDescription = "")
        }
    }
}