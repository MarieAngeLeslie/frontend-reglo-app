package tech.amald.frontend_reglo_app
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.FabPosition
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavEntry
import frontend_reglo_app.shared.generated.resources.Res
import frontend_reglo_app.shared.generated.resources.main_button
import org.jetbrains.compose.resources.painterResource
import tech.amald.frontend_reglo_app.components.MainBottomBar
import tech.amald.frontend_reglo_app.navigation.Balance
import tech.amald.frontend_reglo_app.navigation.Debts
import tech.amald.frontend_reglo_app.navigation.Profile
import tech.amald.frontend_reglo_app.navigation.Transactions
import androidx.navigation3.ui.NavDisplay
import tech.amald.frontend_reglo_app.screens.BalanceScreen
import tech.amald.frontend_reglo_app.screens.DebtsScreen
import tech.amald.frontend_reglo_app.screens.ProfileScreen
import tech.amald.frontend_reglo_app.screens.TransactionsScreen

@Composable
@Preview
fun App() {

        val backStack = remember {
            mutableStateListOf<Any>(Balance)
        }

        fun navigateToTab(destination: Any) {
            backStack.clear()
            backStack.add(Balance)
            if (destination != Balance) {
                backStack.add(destination)
            }
        }

        Scaffold(
            topBar = {
            },
            bottomBar = {
                MainBottomBar(
                    onBalanceClick = { navigateToTab(Balance) },
                    onDebtsClick = { navigateToTab(Debts) },
                    onTransactionClick = { navigateToTab(Transactions) },
                    onProfileClick = { navigateToTab(Profile) },
                )
            },
        ) { innerPadding ->
            NavDisplay(
                modifier = Modifier.padding(innerPadding),
                backStack = backStack,
                onBack = {
                    if (backStack.size > 1) {
                        backStack.removeAt(backStack.lastIndex)
                    }
                },
                entryProvider = { key ->
                    when (key) {
                        is Balance -> NavEntry(key) {
                            BalanceScreen()
                        }

                        is Debts -> NavEntry(key) {
                            DebtsScreen()
                        }

                        is Transactions -> NavEntry(key) {
                            TransactionsScreen()
                        }

                        is Profile -> NavEntry(key) {
                            ProfileScreen()
                        }

                        else -> NavEntry(Unit) { Text("Unknown route") }
                    }
                }
            )
        }
}
