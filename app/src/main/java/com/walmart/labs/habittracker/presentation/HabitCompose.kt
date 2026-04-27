package com.walmart.labs.habittracker.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.walmart.labs.habittracker.commons.HabitUiState
import com.walmart.labs.habittracker.domain.model.HabitModel
import com.walmart.labs.habittracker.presentation.viewmodel.HabitViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HabitCompose(viewModel: HabitViewModel = hiltViewModel()) {

    val uiState = viewModel.uiState.collectAsState()
    val showAddDialog = remember { mutableStateOf(false) }
    val showEditDialog = remember { mutableStateOf(false) }
    val showDeleteDialog = remember { mutableStateOf(false) }

    val title = remember { mutableStateOf("") }
    val description = remember { mutableStateOf("") }

    val selectedHabit = remember { mutableStateOf<HabitModel?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Weekly Habit Tracker",
                        color = Color.White
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF00897B)
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                containerColor = Color(0xFF00897B),
                onClick = {
                    title.value = ""
                    description.value = ""
                    selectedHabit.value = null
                    showAddDialog.value = true
                }
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add Habit",
                    tint = Color.White
                )
            }
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFE0F2F1))
                .padding(paddingValues)
                .padding(12.dp)
        ) {
            when (val state = uiState.value) {

                is HabitUiState.Idle -> {
                    Text(
                        text = "No habits yet",
                        color = Color(0xFF004D40)
                    )
                }

                is HabitUiState.Success -> {
                        LazyColumn {
                            items(state.habits) { habit ->

                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(bottom = 12.dp),
                                    colors = CardDefaults.cardColors(
                                        containerColor = Color.White
                                    ),
                                    elevation = CardDefaults.cardElevation(4.dp)
                                ) {
                                    Column(
                                        modifier = Modifier.padding(12.dp)
                                    ) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Column(
                                                modifier = Modifier.weight(1f)
                                            ) {
                                                Text(
                                                    text = habit.title,
                                                    color = Color(0xFF004D40),
                                                    style = MaterialTheme.typography.titleMedium
                                                )

                                                Text(
                                                    text = habit.description,
                                                    color = Color.DarkGray,
                                                    style = MaterialTheme.typography.bodyMedium
                                                )
                                            }

                                            Row {
                                                IconButton(
                                                    onClick = {
                                                        selectedHabit.value = habit
                                                        title.value = habit.title
                                                        description.value = habit.description
                                                        showEditDialog.value = true
                                                    }
                                                ) {
                                                    Icon(
                                                        imageVector = Icons.Default.Edit,
                                                        contentDescription = "Edit Habit",
                                                        tint = Color(0xFF00897B)
                                                    )
                                                }

                                                IconButton(
                                                    onClick = {
                                                        selectedHabit.value = habit
                                                        showDeleteDialog.value = true
                                                    }
                                                ) {
                                                    Icon(
                                                        imageVector = Icons.Default.Delete,
                                                        contentDescription = "Delete Habit",
                                                        tint = Color(0xFF00897B)
                                                    )
                                                }
                                            }
                                        }

                                        Spacer(modifier = Modifier.height(12.dp))

                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceAround
                                        ) {
                                            DayCheckBox("Mon", habit.monday) {
                                                viewModel.updateHabit(habit.copy(monday = it))
                                            }

                                            DayCheckBox("Tue", habit.tuesday) {
                                                viewModel.updateHabit(habit.copy(tuesday = it))
                                            }

                                            DayCheckBox("Wed", habit.wednesday) {
                                                viewModel.updateHabit(habit.copy(wednesday = it))
                                            }

                                            DayCheckBox("Thu", habit.thursday) {
                                                viewModel.updateHabit(habit.copy(thursday = it))
                                            }

                                            DayCheckBox("Fri", habit.friday) {
                                                viewModel.updateHabit(habit.copy(friday = it))
                                            }

                                            DayCheckBox("Sat", habit.saturday) {
                                                viewModel.updateHabit(habit.copy(saturday = it))
                                            }

                                            DayCheckBox("Sun", habit.sunday) {
                                                viewModel.updateHabit(habit.copy(sunday = it))
                                            }
                                        }
                                    }
                                }
                        }
                    }
                }

                is HabitUiState.Error -> {
                    Text(
                        text = state.message,
                        color = Color.Red
                    )
                }
            }
        }

        if (showAddDialog.value) {
            AlertDialog(
                onDismissRequest = {
                    showAddDialog.value = false
                },
                title = {
                    Text(
                        text = "Add Habit",
                        color = Color(0xFF004D40)
                    )
                },
                text = {
                    Column {
                        OutlinedTextField(
                            value = title.value,
                            onValueChange = {
                                title.value = it
                            },
                            label = {
                                Text("Title")
                            },
                            modifier = Modifier.fillMaxWidth()
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        OutlinedTextField(
                            value = description.value,
                            onValueChange = {
                                description.value = it
                            },
                            label = {
                                Text("Description")
                            },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                },
                confirmButton = {
                    Button(
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF00897B),
                            contentColor = Color.White
                        ),
                        onClick = {
                            viewModel.insertHabit(
                                HabitModel(
                                    title = title.value,
                                    description = description.value
                                )
                            )
                            title.value = ""
                            description.value = ""
                            showAddDialog.value = false
                        }
                    ) {
                        Text("Add")
                    }
                },
                dismissButton = {
                    TextButton(
                        onClick = {
                            title.value = ""
                            description.value = ""
                            showAddDialog.value = false
                        }
                    ) {
                        Text(
                            text = "Cancel",
                            color = Color(0xFF00897B)
                        )
                    }
                }
            )
        }

        if (showEditDialog.value) {
            AlertDialog(
                onDismissRequest = {
                    showEditDialog.value = false
                },
                title = {
                    Text(
                        text = "Edit Habit",
                        color = Color(0xFF004D40)
                    )
                },
                text = {
                    Column {
                        OutlinedTextField(
                            value = title.value,
                            onValueChange = {
                                title.value = it
                            },
                            label = {
                                Text("Title")
                            },
                            modifier = Modifier.fillMaxWidth()
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        OutlinedTextField(
                            value = description.value,
                            onValueChange = {
                                description.value = it
                            },
                            label = {
                                Text("Description")
                            },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                },
                confirmButton = {
                    Button(
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF00897B),
                            contentColor = Color.White
                        ),
                        onClick = {
                            selectedHabit.value?.let { habit ->
                                viewModel.updateHabit(
                                    habit.copy(
                                        title = title.value,
                                        description = description.value
                                    )
                                )
                            }
                            title.value = ""
                            description.value = ""
                            showEditDialog.value = false
                        }
                    ) {
                        Text("Update")
                    }
                },
                dismissButton = {
                    TextButton(
                        onClick = {
                            title.value = ""
                            description.value = ""
                            showEditDialog.value = false
                        }
                    ) {
                        Text(
                            text = "Cancel",
                            color = Color(0xFF00897B)
                        )
                    }
                }
            )
        }

        if (showDeleteDialog.value) {
            AlertDialog(
                onDismissRequest = {
                    showDeleteDialog.value = false
                },
                title = {
                    Text(
                        text = "Delete Habit",
                        color = Color(0xFF004D40)
                    )
                },
                text = {
                    Text(
                        text = "Are you sure you want to delete ${selectedHabit.value?.title ?: "this habit"}?",
                        color = Color.DarkGray
                    )
                },
                confirmButton = {
                    Button(
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF00897B),
                            contentColor = Color.White
                        ),
                        onClick = {
                            selectedHabit.value?.let {
                                viewModel.deleteHabit(it)
                            }
                            selectedHabit.value = null
                            showDeleteDialog.value = false
                        }
                    ) {
                        Text("Delete")
                    }
                },
                dismissButton = {
                    TextButton(
                        onClick = {
                            selectedHabit.value = null
                            showDeleteDialog.value = false
                        }
                    ) {
                        Text(
                            text = "Cancel",
                            color = Color(0xFF00897B)
                        )
                    }
                }
            )
        }
    }
}

@Composable
fun DayCheckBox(
    day: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = day,
            color = Color(0xFF004D40)
        )

        Checkbox(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = CheckboxDefaults.colors(
                checkedColor = Color(0xFF00897B),
                uncheckedColor = Color.Gray
            )
        )
    }
}