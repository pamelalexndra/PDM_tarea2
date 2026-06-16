package com.pdmcourse2026.basictemplate.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.pdmcourse2026.basictemplate.ui.components.ItemOption
import com.pdmcourse2026.basictemplate.ui.components.OptionBottom

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
  questionId: Int,
  navigateToResultado: () -> Unit,
  viewModel: HomeViewModel = viewModel(factory = HomeViewModel.provideFactory(questionId))
) {
  val opciones by viewModel.opciones.collectAsStateWithLifecycle()
  val votedOptionId by viewModel.votedOptionId.collectAsStateWithLifecycle()

  var showSheet by rememberSaveable { mutableStateOf(false) }

  val darkBlue = Color(0xFF3B3285)
  val bgColor = Color(0xFFF5F5F5)

  Scaffold(
    topBar = {
      TopAppBar(
        title = { Text("RankeUCA · Votá", fontWeight = FontWeight.Bold, fontSize = 20.sp) },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = darkBlue, titleContentColor = Color.White),
        actions = {
          IconButton(onClick = { showSheet = true }) {
            Icon(Icons.Default.Add, contentDescription = "Nueva Opción", tint = Color.White)
          }
        }
      )
    },
    bottomBar = {
      Box(modifier = Modifier.fillMaxWidth().background(bgColor).padding(16.dp)) {
        Button(
          onClick = navigateToResultado,
          enabled = votedOptionId != null,
          modifier = Modifier.fillMaxWidth(),
          shape = RoundedCornerShape(12.dp),
          colors = ButtonDefaults.buttonColors(containerColor = darkBlue)
        ) {
          Text("Ir a resultados →", fontSize = 16.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(vertical = 4.dp))
        }
      }
    },
    containerColor = bgColor
  ) { innerPadding ->
    LazyColumn(
      modifier = Modifier.fillMaxSize().padding(innerPadding).padding(horizontal = 16.dp, vertical = 8.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
      items(opciones) { opcion ->
        ItemOption(
          opcion = opcion,
          isSelected = votedOptionId == opcion.id,
          onClick = { viewModel.votar(opcion) }
        )
      }
    }
  }

  if (showSheet) {
    OptionBottom(
      onSave = { name, imageUrl ->
        viewModel.addOption(name, imageUrl)
      },
      onDismiss = { showSheet = false }
    )
  }
}