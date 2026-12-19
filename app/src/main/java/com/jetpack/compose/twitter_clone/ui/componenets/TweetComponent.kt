package com.jetpack.compose.twitter_clone.ui.componenets

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.IosShare
import androidx.compose.material.icons.outlined.Repeat
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jetpack.compose.twitter_clone.ui.states.TweetUiState

private val TwBlue = Color(0xFF1DA1F2)
private val TwGray = Color(0xFF657786)
private val TwRed = Color(0xFFE0245E)
private val TwDivider = Color(0xFFE1E8ED)

// Deixa as #hashtags em azul
private fun hashtagText(text: String): AnnotatedString = buildAnnotatedString {
    var last = 0
    Regex("#\\S+").findAll(text).forEach { m ->
        append(text.substring(last, m.range.first))
        withStyle(SpanStyle(color = TwBlue)) { append(m.value) }
        last = m.range.last + 1
    }
    append(text.substring(last))
}

@Composable
fun TweetComponent(
    modifier: Modifier = Modifier,
    state: TweetUiState = TweetUiState()
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
        ) {
            Image(
                painter = painterResource(id = state.writerImageId),
                contentDescription = "${state.writerNickName} image",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
            )
            Spacer(modifier = Modifier.width(10.dp))

            Column(modifier = Modifier.weight(1f)) {
                // Nome  @usuario · data  ...
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = state.writerNickName,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 15.sp,
                        maxLines = 1
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "@${state.writerUserName} · ${state.tweetPublishingDate}",
                        color = TwGray,
                        fontSize = 15.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )
                    Icon(
                        imageVector = Icons.Filled.KeyboardArrowDown,
                        contentDescription = null,
                        tint = TwGray,
                        modifier = Modifier.size(18.dp)
                    )
                }

                // texto do tweet
                Text(
                    text = hashtagText(state.tweetContent),
                    fontSize = 15.sp,
                    lineHeight = 21.sp,
                    modifier = Modifier.padding(top = 2.dp)
                )

                // foto do tweet
                state.tweetImageId?.let { imageId ->
                    Image(
                        painter = painterResource(id = imageId),
                        contentDescription = "foto do tweet",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .padding(top = 10.dp)
                            .fillMaxWidth()
                            .height(190.dp)
                            .clip(RoundedCornerShape(14.dp))
                    )
                }

                // ações
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 10.dp, end = 24.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Stat(Icons.Outlined.ChatBubbleOutline, state.comments, TwGray)
                    Stat(Icons.Outlined.Repeat, state.retweets, TwGray)
                    if (state.loves > 0) {
                        Stat(Icons.Filled.Favorite, state.loves, TwRed)
                    } else {
                        Stat(Icons.Outlined.FavoriteBorder, state.loves, TwGray)
                    }
                    Stat(Icons.Outlined.IosShare, state.shares, TwGray)
                }
            }
        }

        // linha separadora entre tweets
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(0.5.dp)
                .background(TwDivider)
        )
    }
}

@Composable
private fun Stat(icon: ImageVector, count: Int, tint: Color) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = tint,
            modifier = Modifier.size(18.dp)
        )
        if (count > 0) {
            Spacer(modifier = Modifier.width(4.dp))
            Text(text = count.toString(), color = tint, fontSize = 13.sp)
        }
    }
}

@Preview(showSystemUi = true, showBackground = true, device = "spec:parent=pixel_5")
@Composable
fun TweetComponentPreview() {
    TweetComponent()
}
