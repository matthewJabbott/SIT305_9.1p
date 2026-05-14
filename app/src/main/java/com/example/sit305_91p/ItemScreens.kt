package com.example.sit305_91p


import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun ItemListScreen(
    items: List<Item>,
    categories: List<String>,
    selectedCategory: String,
    onCategorySelected: (String) -> Unit,
    onAddClick: () -> Unit,
    onShowMapClick: () -> Unit,
    onItemClick: (Item) -> Unit
) {
    Scaffold(
        topBar = {
            ScrollableTabRow(selectedTabIndex = categories.indexOf(selectedCategory)) {
                categories.forEach { category ->
                    Tab(
                        selected = selectedCategory == category,
                        onClick = { onCategorySelected(category) },
                        text = { Text(category) }
                    )
                }
            }
        },
        floatingActionButton = {
            Column(horizontalAlignment = androidx.compose.ui.Alignment.End) {
                ExtendedFloatingActionButton(
                    onClick = onShowMapClick,
                    modifier = Modifier.padding(bottom = 8.dp),
                    containerColor = MaterialTheme.colorScheme.secondaryContainer
                ) {
                    Text("SHOW ON MAP")
                }
                FloatingActionButton(onClick = onAddClick) {
                    Text("+", style = MaterialTheme.typography.headlineSmall)
                }
            }
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding)) {
            items(items) { item ->
                Card(
                    modifier = Modifier.fillMaxWidth().padding(8.dp).clickable { onItemClick(item) }
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = "[${item.type}] ${item.name}", style = MaterialTheme.typography.headlineSmall)
                        Text(text = "Location: ${item.location}")
                        val date = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(Date(item.timestamp))
                        Text(text = "Posted: $date", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}