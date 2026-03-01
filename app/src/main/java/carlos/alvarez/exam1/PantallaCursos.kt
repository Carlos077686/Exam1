package carlos.alvarez.exam1

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun PantallaCursos() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Onion Math",
            fontSize = 20.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(text = "Start")

        Spacer(modifier = Modifier.height(8.dp))

        TarjetaCursoGrande()

        Spacer(modifier = Modifier.height(24.dp))

        Text(text = "Courses")

        Spacer(modifier = Modifier.height(8.dp))

        ItemCursoPequeno("Try for 7 Days", "¥9.9")
        Spacer(modifier = Modifier.height(8.dp))
        ItemCursoPequeno("Autumn Term", "¥398")
    }
}