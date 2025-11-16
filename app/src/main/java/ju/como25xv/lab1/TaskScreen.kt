package ju.como25xv.lab1

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun TaskScreen(
    modifier: Modifier = Modifier,
    task: String) {
    Column() {
        Row() {
            Text(
                text = task,
                fontSize = 36.sp,
                style = TextStyle(
                    lineHeight = 50.sp // controls vertical spacing between lines
                ),
                modifier = Modifier
                    .weight(1f)
                    .padding(20.dp)

            )
            IconButton(
                modifier = Modifier
                    .padding(8.dp),
                onClick = {}
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.baseline_delete_24),
                    contentDescription = "Delete task"
                )
            }
        }
        Text(text = "Description")
    }
}