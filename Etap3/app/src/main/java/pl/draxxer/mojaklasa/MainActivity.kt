package pl.draxxer.mojaklasa

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF182A55)
private val Blue = Color(0xFF3859C7)
private val Muted = Color(0xFF64708A)
private val Page = Color(0xFFF5F7FC)
private val Lavender = Color(0xFFE8EDFF)
private val Mint = Color(0xFFE6F6F1)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MojeZainteresowaniaTheme {
                InterestsScreen()
            }
        }
    }
}

@Composable
private fun InterestsScreen() {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Page
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .padding(horizontal = 24.dp, vertical = 28.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Text(
                text = "Moje zainteresowania",
                color = Navy,
                fontSize = 36.sp,
                lineHeight = 42.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Interesuję się nowymi technologiami i lubię poznawać, jak działają aplikacje oraz gry komputerowe.",
                color = Muted,
                style = MaterialTheme.typography.bodyLarge,
                lineHeight = 24.sp
            )

            Image(
                painter = painterResource(id = R.drawable.interests_illustration),
                contentDescription = "Ilustracja przedstawiająca laptop i kolorowe kształty",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp),
                contentScale = ContentScale.Crop
            )

            Text(
                text = "Wybrane umiejętności",
                color = Navy,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                SkillCard(
                    title = "Programowanie",
                    background = Lavender,
                    modifier = Modifier.weight(1f)
                )
                SkillCard(
                    title = "Projektowanie",
                    background = Mint,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun SkillCard(title: String, background: Color, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = background)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = title,
                color = Navy,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
private fun MojeZainteresowaniaTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Blue,
            onPrimary = Color.White,
            background = Page,
            surface = Color.White,
            onSurface = Navy
        ),
        content = content
    )
}

@Preview(showBackground = true, name = "Moje zainteresowania")
@Composable
private fun InterestsPreview() {
    MojeZainteresowaniaTheme {
        InterestsScreen()
    }
}
