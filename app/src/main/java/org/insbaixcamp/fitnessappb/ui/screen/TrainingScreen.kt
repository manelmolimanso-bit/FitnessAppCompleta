package org.insbaixcamp.fitnessappb.ui.screen

import android.annotation.SuppressLint
import android.content.pm.ApplicationInfo
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.flow.first
import org.insbaixcamp.fitnessappb.ui.component.ExerciseItem
import org.insbaixcamp.fitnessappb.ui.theme.FitnessAppBTheme
import org.insbaixcamp.fitnessappb.ui.vm.TrainingViewModel

@Composable
fun TrainingScreen(viewModel: TrainingViewModel = viewModel()) {
    val exercises = viewModel.exercises
    val isLoading = viewModel.isLoading
    val error = viewModel.error
    val hasNextPage = viewModel.hasNextPage
    val listState = rememberLazyListState()
    val cercar = viewModel.queryActual

    // La demostració només apareix a les compilacions de depuració.
    val context = LocalContext.current
    val esDebug = (context.applicationInfo.flags and ApplicationInfo.FLAG_DEBUGGABLE) != 0
    var idProva by remember { mutableStateOf<String?>(null) }

    // Quan arribem als últims tres elements, demanem la pàgina següent.
    // Esperem que acabi la petició anterior i no repetim peticions si hi ha un error.
    // La cerca original filtra localment els exercicis que ja s'han carregat.
    LaunchedEffect(listState, exercises.size, isLoading, hasNextPage, error, cercar) {
        if (cercar.isBlank() && exercises.isNotEmpty() && hasNextPage && !isLoading && error == null) {
            snapshotFlow { listState.layoutInfo.visibleItemsInfo.lastOrNull()?.index ?: -1 }
                .first { index -> index >= maxOf(0, exercises.lastIndex - 2) }
            viewModel.loadMore()
        }
    }

    Column(Modifier.fillMaxSize()) {
        OutlinedTextField(
            value = cercar,
            onValueChange = {
                idProva = null
                viewModel.findExercises(it)
            },
            label = { Text("Cercar") },
            modifier = Modifier.fillMaxWidth()
                .padding(top = 16.dp, bottom = 8.dp, start = 16.dp, end = 16.dp)
        )

        Text(
            text = "Exercicis carregats: ${viewModel.exercisesTmp.size}",
            style = MaterialTheme.typography.bodySmall,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        // Simulem una URL absent en un exercici visible, sense modificar les dades de l'API.
        if (esDebug && exercises.isNotEmpty()) {
            TextButton(
                onClick = {
                    idProva = if (idProva != null) null else {
                        exercises.getOrNull(listState.firstVisibleItemIndex)?.exerciseId
                    }
                },
                modifier = Modifier.padding(horizontal = 8.dp)
            ) {
                Text(if (idProva == null) "Prova: imatge no disponible" else "Restaurar imatge (prova)")
            }
        }

        LazyColumn(
            state = listState,
            modifier = Modifier.weight(1f).fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            items(
                items = exercises,
                key = { it.exerciseId }
            ) { exercise ->
                ExerciseItem(exercise, simularImatgeAbsent = exercise.exerciseId == idProva)
            }

            if (isLoading) {
                item {
                    Box(
                        modifier = Modifier.fillMaxWidth().padding(16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }
            } else if (error != null) {
                item {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(error, color = MaterialTheme.colorScheme.error)
                        TextButton(onClick = {
                            if (viewModel.exercisesTmp.isEmpty()) viewModel.loadExercises()
                            else viewModel.loadMore()
                        }) { Text("Tornar a intentar") }
                    }
                }
            } else if (exercises.isEmpty()) {
                item {
                    Text("No s'han trobat exercicis", modifier = Modifier.padding(16.dp))
                }
            }
        }
    }
}

@SuppressLint("ViewModelConstructorInComposable")
@Preview(showBackground = true)
@Composable
fun TrainingScreenPreview() {
    FitnessAppBTheme {
        TrainingScreen(TrainingViewModel())
    }
}
