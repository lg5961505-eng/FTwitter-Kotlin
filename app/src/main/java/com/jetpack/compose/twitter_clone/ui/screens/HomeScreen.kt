package com.jetpack.compose.twitter_clone.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jetpack.compose.twitter_clone.R
import com.jetpack.compose.twitter_clone.ui.componenets.TweetComponent
import com.jetpack.compose.twitter_clone.ui.states.HomeScreenUiState

private val TwBlue = Color(0xFF1DA1F2)
private val TwDivider = Color(0xFFE1E8ED)

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    state: HomeScreenUiState
) {
    Column(modifier = modifier.fillMaxSize()) {
        HomeHeader()

        if (state.isLoading) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.fillMaxSize()
            ) {
                Text(text = "Carregando...")
            }
        } else {
            LazyColumn {
                item { FleetsRow() }
                items(state.tweets) {
                    TweetComponent(state = it)
                }
            }
        }
    }
}

// Topo: ☰  Página Inicial  ✨
@Composable
private fun HomeHeader() {
    Column {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
                .padding(horizontal = 16.dp)
        ) {
            Icon(
                imageVector = Icons.Filled.Menu,
                contentDescription = "Menu",
                tint = TwBlue,
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .size(28.dp)
            )
            Text(
                text = "Página Inicial",
                fontWeight = FontWeight.ExtraBold,
                fontSize = 18.sp,
                modifier = Modifier.align(Alignment.Center)
            )
            Icon(
                imageVector = Icons.Outlined.AutoAwesome,
                contentDescription = "Destaques",
                tint = TwBlue,
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .size(24.dp)
            )
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(TwDivider)
        )
    }
}

// Fileira de fleets (stories) com anel azul
@Composable
private fun FleetsRow() {
    Column {
        LazyRow(
            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(6) { i ->
                val ring = if (i < 2) TwBlue else Color(0xFFD6DCE0)
                Image(
                    painter = painterResource(id = R.drawable.blue_white),
                    contentDescription = "fleet",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(58.dp)
                        .border(BorderStroke(2.dp, ring), CircleShape)
                        .padding(5.dp)
                        .clip(CircleShape)
                )
            }
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(0.5.dp)
                .background(TwDivider)
        )
    }
}

@Preview(showSystemUi = true, showBackground = true)
@Composable
fun HomeScreenPreview() {
    HomeScreen(
        state = HomeScreenUiState()
    )
}
