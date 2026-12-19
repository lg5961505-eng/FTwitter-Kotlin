package com.jetpack.compose.twitter_clone.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val TwBlue = Color(0xFF1DA1F2)
val TwGray = Color(0xFF657786)
val TwRed = Color(0xFFE0245E)

// Texto com hashtags azuis
@Composable
fun RichText(text: String) {
    val annotated = buildAnnotatedString {
        text.split(" ").forEachIndexed { i, word ->
            if (i > 0) append(" ")
            if (word.startsWith("#"))
                withStyle(SpanStyle(color = TwBlue)) { append(word) }
            else append(word)
        }
    }
    Text(annotated, fontSize = 15.sp, lineHeight = 21.sp)
}

@Composable
fun ActionItem(icon: @Composable () -> Unit, count: Int? = null, color: Color = TwGray) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        icon()
        if (count != null) {
            Spacer(Modifier.width(4.dp))
            Text(count.toString(), color = color, fontSize = 13.sp)
        }
    }
}

@Composable
fun TweetItem(
    name: String,
    user: String,
    time: String,
    text: String,
    likes: Int,
    liked: Boolean,
) {
    Row(Modifier.fillMaxWidth().padding(12.dp)) {
        // Troque este Box pelo seu avatar (Image/AsyncImage)
        Box(
            Modifier.size(48.dp).clip(CircleShape).background(Color(0xFFCCD6DD))
        )
        Spacer(Modifier.width(10.dp))

        Column(Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(name, fontWeight = FontWeight.ExtraBold, fontSize = 15.sp)
                Spacer(Modifier.width(4.dp))
                Text(
                    "@$user · $time", color = TwGray, fontSize = 15.sp,
                    maxLines = 1, modifier = Modifier.weight(1f)
                )
                Icon(
                    Icons.Filled.KeyboardArrowDown, null, tint = TwGray,
                    modifier = Modifier.size(18.dp)
                )
            }

            RichText(text)
            Spacer(Modifier.height(10.dp))

            Row(
                Modifier.fillMaxWidth().padding(end = 30.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                ActionItem({
                    Icon(Icons.Outlined.ChatBubbleOutline, null, tint = TwGray, modifier = Modifier.size(18.dp))
                })
                ActionItem({
                    Icon(Icons.Outlined.Repeat, null, tint = TwGray, modifier = Modifier.size(18.dp))
                })
                ActionItem(
                    icon = {
                        Icon(
                            if (liked) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                            null,
                            tint = if (liked) TwRed else TwGray,
                            modifier = Modifier.size(18.dp)
                        )
                    },
                    count = likes,
                    color = if (liked) TwRed else TwGray
                )
                ActionItem({
                    Icon(Icons.Outlined.IosShare, null, tint = TwGray, modifier = Modifier.size(18.dp))
                })
            }
        }
    }
    HorizontalDivider(thickness = 0.5.dp, color = Color(0xFFE1E8ED))
}

@Composable
fun FleetsRow() {
    LazyRow(
        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(6) { i ->
            Box(
                Modifier
                    .size(58.dp)
                    .border(
                        BorderStroke(2.dp, if (i < 2) TwBlue else Color(0xFFD6DCE0)),
                        CircleShape
                    )
                    .padding(5.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFCCD6DD))
            )
        }
    }
    HorizontalDivider(thickness = 0.5.dp, color = Color(0xFFE1E8ED))
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeTopBar() {
    CenterAlignedTopAppBar(
        title = {
            Text("Página Inicial", fontWeight = FontWeight.ExtraBold, fontSize = 18.sp)
        },
        navigationIcon = {
            IconButton(onClick = {}) { Icon(Icons.Filled.Menu, null, tint = TwBlue) }
        },
        actions = {
            IconButton(onClick = {}) { Icon(Icons.Outlined.AutoAwesome, null, tint = TwBlue) }
        }
    )
}
