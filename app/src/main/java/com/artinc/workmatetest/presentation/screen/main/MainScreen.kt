package com.artinc.workmatetest.presentation.screen.main

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.artinc.workmatetest.presentation.util.NationalityMapper
import com.artinc.workmatetest.presentation.viewmodel.MainViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    onNavigateToDetail: (String) -> Unit,
    onNavigateToList: () -> Unit,
    viewModel: MainViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    
    var selectedGender by remember { mutableStateOf<String?>(null) }
    var selectedNationality by remember { mutableStateOf<String?>(null) }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Create User") }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Gender Selection
            Text(
                text = "Select Gender",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = selectedGender == "male",
                    onClick = { selectedGender = if (selectedGender == "male") null else "male" },
                    label = { Text("Male") },
                    modifier = Modifier.weight(1f)
                )
                FilterChip(
                    selected = selectedGender == "female",
                    onClick = { selectedGender = if (selectedGender == "female") null else "female" },
                    label = { Text("Female") },
                    modifier = Modifier.weight(1f)
                )
            }
            
            Divider()
            
            // Nationality Selection
            Text(
                text = "Select Nationality",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            
            var expanded by remember { mutableStateOf(false) }
            val nationalities = NationalityMapper.getAllNationalities()
            
            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded },
                modifier = Modifier.fillMaxWidth()
            ) {
                OutlinedTextField(
                    value = NationalityMapper.getNationalityName(selectedNationality),
                    onValueChange = {},
                    readOnly = true,
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
                    },
                    modifier = Modifier
                        .menuAnchor()
                        .fillMaxWidth()
                )
                
                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    nationalities.forEach { (code, name) ->
                        DropdownMenuItem(
                            text = { Text(name) },
                            onClick = {
                                selectedNationality = code
                                expanded = false
                            }
                        )
                    }
                }
            }
            
            Divider()
            
            // Generate Button
            Button(
                onClick = { viewModel.generateUser(selectedGender, selectedNationality) },
                modifier = Modifier.fillMaxWidth(),
                enabled = !uiState.isLoading
            ) {
                Text("Generate User")
            }
            
            // Loading Indicator
            if (uiState.isLoading) {
                CircularProgressIndicator()
            }
            
            // Error Message
            uiState.error?.let { error ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.errorContainer
                    )
                ) {
                    Text(
                        text = error,
                        modifier = Modifier.padding(16.dp),
                        color = MaterialTheme.colorScheme.onErrorContainer
                    )
                }
            }
            
            // Generated User
            uiState.generatedUser?.let { user ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        AsyncImage(
                            model = user.picture,
                            contentDescription = "User photo",
                            modifier = Modifier
                                .size(120.dp)
                                .clip(CircleShape)
                        )
                        
                        Text(
                            text = "${user.title} ${user.firstName} ${user.lastName}",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                        
                        Text(
                            text = user.email,
                            style = MaterialTheme.typography.bodyMedium
                        )
                        
                        Text(
                            text = "${user.city}, ${user.country}",
                            style = MaterialTheme.typography.bodySmall
                        )

                        Button(
                            onClick = {
                                viewModel.saveUser(user)
                                onNavigateToDetail(user.id)
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Save & View")
                        }
                    }
                }
            }
            
            // Navigate to List Button
            OutlinedButton(
                onClick = onNavigateToList,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("View All Users")
            }
        }
    }
}

