package com.example.atividade04

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.atividade04.ui.theme.Atividade04Theme

data class Category(val label: String, val icon: ImageVector, val color: Color)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Atividade04Theme {
                CategoriesScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoriesScreen() {

    val categories = listOf(
        Category("Woman",      Icons.Outlined.Face,        Color(0xFF84A4A1)),
        Category("Man",        Icons.Outlined.Person,      Color(0xFF6D9493)),
        Category("Baby",       Icons.Outlined.ChildCare,   Color(0xFF598085)),
        Category("Travel",     Icons.Outlined.Flight,      Color(0xFF466F75)),
        Category("Tech",       Icons.Outlined.PhoneAndroid,Color(0xFF396169)),
        Category("Food&Drink", Icons.Outlined.LocalCafe,   Color(0xFF2C525D))
    )

    val bottomBarColor = Color(0xFF254A5A)

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Categories",
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Medium
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = bottomBarColor
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(bottomBarColor)
        ) {
            val rows = categories.chunked(2)
            rows.forEachIndexed { _, rowItems ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                ) {
                    rowItems.forEach { category ->
                        CategoryCell(
                            category = category,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun CategoryCell(
    category: Category,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxHeight()
            .background(category.color),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = category.icon,
                contentDescription = category.label,
                tint = Color.White,
                modifier = Modifier.size(52.dp)
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = category.label,
                color = Color.White,
                fontSize = 14.sp,
                fontWeight = FontWeight.Light
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CategoriesPreview() {
    Atividade04Theme {
        CategoriesScreen()
    }
}