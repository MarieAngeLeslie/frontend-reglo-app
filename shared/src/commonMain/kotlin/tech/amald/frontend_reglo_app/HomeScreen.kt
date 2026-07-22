package tech.amald.frontend_reglo_app

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import frontend_reglo_app.shared.generated.resources.Res
import frontend_reglo_app.shared.generated.resources.bell
import io.kamel.image.KamelImage
import io.kamel.image.asyncPainterResource
import org.jetbrains.compose.resources.painterResource

@Composable
fun HomeScreen() {
    //esquisse Topbar
    Row(
        modifier = Modifier.fillMaxWidth().background(Color.Red),
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Row {
            KamelImage(
                resource = {
                    asyncPainterResource(data = "https://picsum.photos/id/96/500/500")
                },
                contentDescription = null,
                modifier = Modifier.size(90.dp),
                contentScale = ContentScale.Crop,
            )
            Column {
                Text(
                    text = "Welcome back,",
                )
                Text(
                    text = "Nom de la personne connectée",
                )

            }

        }
        Image(
            painter = painterResource(Res.drawable.bell),
            contentDescription = "Mon icône"
        )
    }
}