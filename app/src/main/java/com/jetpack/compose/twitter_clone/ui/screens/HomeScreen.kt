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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jetpack.compose.twitter_clone.R
import com.jetpack.compose.twitter_clone.ui.componenets.TweetComponent
import com.jetpack.compose.twitter_clone.ui.states.HomeScreenUiState

private val TwBlue = Color(0xFF1DA1F2)
private val TwGray = Color(0xFF657786)
private val TwDivider = Color(0xFFE1E8ED)

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    state: HomeScreenUiState
) {
    if (state.isLoading) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = modifier.fillMaxSize()
        ) {
            Text(text = "Carregando...")
        }
    } else {
        LazyColumn(modifier = modifier) {
            item { FleetsRow() }
            items(state.tweets) {
                TweetComponent(state = it)
            }
        }
    }
}

private val fleetNames = listOf("Add", "Krishnan", "Vera", "Becca", "Katie O.")

// Fleets (stories): foto com anel azul e nome embaixo
@Composable
private fun FleetsRow() {
    Column {
        LazyRow(
            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            items(fleetNames.size) { i ->
                val ring = if (i < 2) TwBlue else Color(0xFFD6DCE0)
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Box {
                        Image(
                            painter = painterResource(id = R.drawable.blue_white),
                            contentDescription = fleetNames[i],
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(58.dp)
                                .border(BorderStroke(2.dp, ring), CircleShape)
                                .padding(5.dp)
                                .clip(CircleShape)
                        )
                        if (i == 0) {
                            Box(
                                modifier = Modifier
                                    .align(Alignment.BottomEnd)
                                    .size(20.dp)
                                    .clip(CircleShape)
                                    .background(TwBlue),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Add,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(14.dp)
                                )
                            }
                        }
                    }
                    Text(
                        text = fleetNames[i],
                        fontSize = 12.sp,
                        color = if (i < 2) Color.Unspecified else TwGray,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier
                            .width(62.dp)
                            .padding(top = 4.dp),
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center
                    )
                }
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
