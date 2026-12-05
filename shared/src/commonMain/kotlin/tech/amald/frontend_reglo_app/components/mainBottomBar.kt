package tech.amald.frontend_reglo_app.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import frontend_reglo_app.shared.generated.resources.Res
import frontend_reglo_app.shared.generated.resources.all_transactions
import frontend_reglo_app.shared.generated.resources.debts_done
import frontend_reglo_app.shared.generated.resources.main_button
import frontend_reglo_app.shared.generated.resources.profil
import frontend_reglo_app.shared.generated.resources.wallet
import org.jetbrains.compose.resources.painterResource

@Composable
fun MainBottomBar(
    onBalanceClick: () -> Unit,
    onDebtsClick: () -> Unit,
    onTransactionClick: () -> Unit,
    onProfileClick: () -> Unit,
) {
    Box(
        modifier = Modifier.fillMaxWidth()
            .windowInsetsPadding(WindowInsets.navigationBars)
            .height(70.dp),
        contentAlignment = Alignment.Center,
    ) {
        Row(
            modifier = Modifier.fillMaxSize()
                .padding(horizontal = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.clickable{
                    onBalanceClick()
                }
            ) {
                Image(
                    modifier = Modifier.size(30.dp),
                    painter = painterResource(Res.drawable.wallet),
                    contentDescription = "user balance",
                )
                Text("Balance");
            }
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.clickable{
                    onDebtsClick()
                }
                ) {
                Image(
                    modifier = Modifier.size(30.dp),
                    painter = painterResource(Res.drawable.debts_done),
                    contentDescription = "done payments",
                )
                Text("Debts");
            }
            Spacer(Modifier.width(60.dp).fillMaxSize())
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.clickable{
                    onTransactionClick()
                }
                ) {
                Image(
                    modifier = Modifier.size(30.dp),
                    painter = painterResource(Res.drawable.all_transactions),
                    contentDescription = "all pending or cancelled transactions",
                )
                Text("Transacs");
            }
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.clickable{
                    onProfileClick()
                }
            ) {
                Image(
                    modifier = Modifier.size(30.dp),
                    painter = painterResource(Res.drawable.profil),
                    contentDescription = "user settings",
                )
                Text("Profile");
            }
        }


            Image(
                modifier = Modifier.offset(x = -4.dp).size(70.dp),
                painter = painterResource(Res.drawable.main_button),
                contentDescription = "Main button",
            )

    }
}

