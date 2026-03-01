package com.ankur.mylatestproject.components.nav3

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.ankur.mylatestproject.components.MyViewModel

@Composable
fun RootNavigation(modifier: Modifier = Modifier) {

    val backStack: SnapshotStateList<@JvmWildcard NavKey> =
        remember { mutableStateListOf(Screen.ListScreen) }

    NavDisplay(
        backStack = backStack,
        modifier = modifier,
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator { false }
        ),
        entryProvider = entryProvider {
            entry<Screen.ListScreen> {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(50){
                        Text("Item $it", style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier.clickable{
                                backStack.add(Screen.DetailScreen(it))
                            })
                    }
                }
            }
            entry<Screen.DetailScreen> {
                val viewModel: MyViewModel = viewModel()
                Box(modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center){
                    Text("Selected Item ${it.id}", style = MaterialTheme.typography.bodyLarge)
                }
            }
        }
    )
}
