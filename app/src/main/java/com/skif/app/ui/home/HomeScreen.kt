package com.skif.app.ui.home

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.skif.app.R
import com.skif.app.util.ui.ErrorScreen
import com.skif.app.util.ui.LoadingScreen
import com.skif.app.ui.home.items.HomeUserItem
import com.skif.app.ui.navigation.Details

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: HomeViewModel = hiltViewModel(),
    navController: NavController
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()


    Scaffold(
        topBar = {
            TopAppBar(title = { Text(stringResource(R.string.home)) })
        }
    ) { paddingValues ->
        HomeContent(
            uiState = uiState,
            onRetry = viewModel::loadUserData,
            onUserClick = { user ->
                navController.navigate(Details(id = user.id))

            },
            modifier = Modifier.padding(paddingValues)
        )
    }
}

@Composable
fun HomeContent(
    uiState: HomeUiState,
    onRetry: () -> Unit,
    onUserClick: (com.skif.app.domain.model.HomeUserModel) -> Unit,
    modifier: Modifier = Modifier
) {
    when (uiState) {
        is HomeUiState.Loading -> {
            LoadingScreen(modifier = modifier)
        }

        is HomeUiState.Error -> {
            ErrorScreen(
                error = uiState.error,
                onRetry = onRetry,
                modifier = modifier
            )
        }

        is HomeUiState.Success -> {
            LazyColumn(
                modifier = modifier.fillMaxSize(),
                contentPadding = PaddingValues(vertical = 8.dp)
            ) {
                items(uiState.users, key = { it.id }) { user ->
                HomeUserItem(
                        homeUserModel = user,
                        onClick = { onUserClick(user) }
                    )
                }
            }
        }
    }
}
