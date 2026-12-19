package com.jetpack.compose.twitter_clone.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.MoreHoriz
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
import com.jetpack.compose.twitter_clone.ui.states.TweetUiState

private val TwBlue = Color(0xFF1DA1F2)
private val TwGray = Color(0xFF657786)
private val TwDivider = Color(0xFFE1E8ED)

data class ProfileUiState(
    val nickName: String = "Seu Nome",
    val userName: String = "seuusuario",
    val bio: String = "Meu clone do X feito no Termux",
    val joined: String = "Ingressou em dezembro de 2026",
    val following: String = "384",
    val followers: String = "149,3 mi",
    val tweets: List<TweetUiState> = listOf(TweetUiState(), TweetUiState())
)

@Composable
fun ProfileScreen(
    modifier: Modifier = Modifier,
    state: ProfileUiState = ProfileUiState(),
    onBack: () -> Unit = {}
) {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("Tweets", "Respostas", "Mídia", "Curtidas")

    LazyColumn(modifier = modifier.fillMaxSize()) {
        item {
            // banner + avatar
            Box(modifier = Modifier.fillMaxWidth()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp)
                        .background(Color(0xFF1B2A38))
                )
                Box(
                    modifier = Modifier
                        .padding(10.dp)
                        .size(34.dp)
                        .clip(CircleShape)
                        .background(Color(0x99000000))
                        .clickable { onBack() },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.ArrowBack,
                        contentDescription = "Voltar",
                        tint = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                }
                Image(
                    painter = painterResource(id = R.drawable.blue_white),
                    contentDescription = "foto de perfil",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .offset(x = 16.dp, y = 40.dp)
                        .size(80.dp)
                        .border(
                            BorderStroke(4.dp, MaterialTheme.colorScheme.background),
                            CircleShape
                        )
                        .clip(CircleShape)
                )
            }

            // botões
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp, end = 16.dp),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .border(BorderStroke(1.dp, TwDivider), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Outlined.MoreHoriz,
                        contentDescription = "Mais",
                        modifier = Modifier.size(20.dp)
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                Button(
                    onClick = {},
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF0F1419),
                        contentColor = Color.White
                    )
                ) {
                    Text("Seguir", fontWeight = FontWeight.Bold)
                }
            }

            // nome, @, bio, stats
            Column(modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 4.dp)) {
                Text(state.nickName, fontWeight = FontWeight.ExtraBold, fontSize = 20.sp)
                Text("@${state.userName}", color = TwGray, fontSize = 15.sp)
                Spacer(modifier = Modifier.height(8.dp))
                Text(state.bio, fontSize = 15.sp)
                Spacer(modifier = Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Outlined.CalendarMonth,
                        contentDescription = null,
                        tint = TwGray,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(state.joined, color = TwGray, fontSize = 14.sp)
                }
                Spacer(modifier = Modifier.height(8.dp))
                Row {
                    Text(state.following, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    Text(" Seguindo", color = TwGray, fontSize = 14.sp)
                    Spacer(modifier = Modifier.width(16.dp))
                    Text(state.followers, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    Text(" Seguidores", color = TwGray, fontSize = 14.sp)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // abas
            Row(modifier = Modifier.fillMaxWidth()) {
                tabs.forEachIndexed { i, title ->
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .clickable { selectedTab = i },
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = title,
                            fontSize = 14.sp,
                            fontWeight = if (i == selectedTab) FontWeight.Bold else FontWeight.Normal,
                            color = if (i == selectedTab) MaterialTheme.colorScheme.onBackground else TwGray,
                            modifier = Modifier.padding(vertical = 12.dp)
                        )
                        Box(
                            modifier = Modifier
                                .width(40.dp)
                                .height(3.dp)
                                .background(if (i == selectedTab) TwBlue else Color.Transparent)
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

        items(state.tweets) { t ->
            TweetComponent(state = t)
        }
    }
}

@Preview(showSystemUi = true, showBackground = true)
@Composable
fun ProfileScreenPreview() {
    ProfileScreen()
}
