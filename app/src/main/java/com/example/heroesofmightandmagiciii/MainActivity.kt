package com.example.heroesofmightandmagiciii

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color.Companion.Black
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.heroesofmightandmagiciii.data.DataSourse
import com.example.heroesofmightandmagiciii.model.Topic
import com.example.heroesofmightandmagiciii.ui.theme.HeroesOfMightAndMagicIIITheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Состояние для отслеживания темы (светлая/темная)
            var isDarkTheme by remember { mutableStateOf(false) }

            // Передаем состояние в тему приложения
            HeroesOfMightAndMagicIIITheme(darkTheme = isDarkTheme) {
                Column(modifier = Modifier.fillMaxSize()) {
                    TopHeaderBar(
                        // Передаем функцию для изменения состояния в заголовок
                        onThemeToggle = { isDarkTheme = !isDarkTheme }
                    )
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth(),
                        // Цвет фона основного контента будет меняться в зависимости от темы
                        color = MaterialTheme.colorScheme.background
                    ) {
                        AffirmationsApp()
                    }
                }
            }
        }
    }
}

// Отдельная функция для верхнего блока (всегда темный)
@Composable
fun TopHeaderBar(
    modifier: Modifier = Modifier,
    onThemeToggle: () -> Unit // Функция обратного вызова для переключения
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .statusBarsPadding(),
        // Жестко задаем черный фон (Black)
        color = Black
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = R.drawable.pic),
                contentDescription = stringResource(R.string.app_name),
                modifier = Modifier
                    .width(170.dp)
                    .height(100.dp),
                contentScale = ContentScale.Crop
            )
            Text(
                text = "Кунц-камера",
                // Жестко задаем белый цвет текста (White)
                color = White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .padding(start = 16.dp)
                    .weight(1f)
            )
            // Кнопка переключения темы
            IconButton(onClick = onThemeToggle) {
                Icon(
                    imageVector = Icons.Default.Settings,
                    contentDescription = "Переключить тему",
                    // Жестко задаем белый цвет иконки (White)
                    tint = White
                )
            }
        }
    }
}


@Composable
fun AffirmationsApp() {
    val layoutDirection = LocalLayoutDirection.current

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(
                start = WindowInsets.safeDrawing.asPaddingValues()
                    .calculateStartPadding(layoutDirection),
                end = WindowInsets.safeDrawing.asPaddingValues()
                    .calculateEndPadding(layoutDirection)
            )
    ) {
        AffirmationList(
            affirmationList = DataSourse().loadTopic(),
        )
    }
}

@Composable
fun AffirmationList(affirmationList: List<Topic>, modifier: Modifier = Modifier) {
    LazyColumn(modifier = modifier) {
        items(affirmationList) { affirmation ->
            AffirmationCard(
                affirmation = affirmation,
                modifier = Modifier.padding(8.dp)
            )
        }
    }
}

@Composable
fun AffirmationCard(affirmation: Topic, modifier: Modifier = Modifier) {
    var expanded by remember { mutableStateOf(false) }
    val context = LocalContext.current

    Card(
        modifier = modifier
            .clickable(onClick = { expanded = !expanded })
    ) {
        Column {
            Row(
                modifier = Modifier
                    .height(68.dp)
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(affirmation.imageResourceId),
                    contentDescription = stringResource(affirmation.stringResourceId),
                    modifier = Modifier
                        .width(68.dp)
                        .height(68.dp),
                    contentScale = ContentScale.Crop
                )
                Text(
                    text = context.getString(affirmation.stringResourceId),
                    modifier = Modifier
                        .padding(8.dp)
                        .weight(1f),
                    fontSize = 14.sp,
                    style = MaterialTheme.typography.headlineSmall,
                    // Цвет текста будет меняться с темой
                    color = MaterialTheme.colorScheme.onSurface
                )
                IconButton(onClick = { expanded = !expanded }) {
                    Icon(
                        imageVector = if (expanded) Icons.Filled.KeyboardArrowUp else Icons.Filled.KeyboardArrowDown,
                        contentDescription = if (expanded) stringResource(R.string.collapse_button_content_description) else stringResource(R.string.expand_button_content_description),
                        // Цвет иконки будет меняться с темой
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            AnimatedVisibility(visible = expanded) {
                Text(
                    text = context.getString(affirmation.descriptionResourceId),
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.bodyMedium,
                    // Цвет описания будет меняться с темой
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}


@Composable
@Preview(showBackground = true)
private fun AffirmationCardPreview() {
    HeroesOfMightAndMagicIIITheme {
        AffirmationCard(
            affirmation = Topic(R.string.a1, R.drawable.__2025_11_20__14_54_40)
        )
    }
}

@Composable
@Preview(showBackground = true)
private fun HeaderPreview() {
    HeroesOfMightAndMagicIIITheme {
        TopHeaderBar(onThemeToggle = {})
    }
}
