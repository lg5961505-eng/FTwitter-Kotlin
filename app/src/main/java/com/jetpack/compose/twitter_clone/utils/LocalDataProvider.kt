package com.jetpack.compose.twitter_clone.utils

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.ElectricBolt
import androidx.compose.material.icons.filled.HelpCenter
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.RocketLaunch
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Topic
import com.jetpack.compose.twitter_clone.R
import com.jetpack.compose.twitter_clone.ui.componenets.NavigationDrawerBodyItem
import com.jetpack.compose.twitter_clone.ui.states.ChatUiState
import com.jetpack.compose.twitter_clone.ui.states.SpaceCardUiState
import com.jetpack.compose.twitter_clone.ui.states.TrendingListItemUiState
import com.jetpack.compose.twitter_clone.ui.states.TweetUiState
import java.util.Random

object LocalDataProvider {

    fun getNavigationDrawerBodyItems(): List<NavigationDrawerBodyItem> {
        return listOf(
            NavigationDrawerBodyItem("Profile", Icons.Filled.Person),
            NavigationDrawerBodyItem("Spaces", Icons.Filled.RocketLaunch),
            NavigationDrawerBodyItem("Monetization", Icons.Filled.MonetizationOn),
            NavigationDrawerBodyItem("Bookmarks", Icons.Filled.Bookmark),
            NavigationDrawerBodyItem("Topics", Icons.Filled.Topic),
            NavigationDrawerBodyItem("Settings", Icons.Filled.Settings),
            NavigationDrawerBodyItem("Help Center", Icons.Filled.HelpCenter)
        )
    }

    fun getHomeScreenTweets(): List<TweetUiState> {
        return listOf(
            TweetUiState(
                writerImageId = R.drawable.blue_white,
                writerNickName = "machadocomida",
                writerUserName = "Silvia",
                tweetPublishingDate = "1h",
                tweetContent = "Quando chega o verão, nada melhor que um bowl de pitaya geladinho. Refrescante e nutritivo! #verão2020 #frutadoVerão #pitaiabowl",
                comments = 12,
                retweets = 4,
                loves = 5,
                shares = 3
            ),
            TweetUiState(
                writerImageId = R.drawable.blue_white,
                writerNickName = "blococoperere2",
                writerUserName = "Bert",
                tweetPublishingDate = "1h",
                tweetContent = "Oi, verão! ☀️ #Rio40graus #verao2020 #cidadamaravilhosa",
                comments = 8,
                retweets = 2,
                loves = 5,
                shares = 1
            ),
            TweetUiState(
                writerImageId = R.drawable.blue_white,
                writerNickName = "naturelvr49",
                writerUserName = "Kian",
                tweetPublishingDate = "15h",
                tweetContent = "😍😍😍",
                comments = 45,
                retweets = 21,
                loves = 342,
                shares = 10
            ),
            TweetUiState(
                writerImageId = R.drawable.blue_white,
                writerNickName = "anaclara",
                writerUserName = "Ana",
                tweetPublishingDate = "2h",
                tweetContent = "Dia incrível com a galera! #verao2020 #tbt",
                comments = 5,
                retweets = 1,
                loves = 18,
                shares = 0
            ),
            TweetUiState(
                writerImageId = R.drawable.blue_white,
                writerNickName = "lucaspixalerta",
                writerUserName = "Lucas",
                tweetPublishingDate = "3h",
                tweetContent = "Alguém mais viciado nesse jogo novo? 🎮",
                comments = 10,
                retweets = 3,
                loves = 25,
                shares = 2
            )
        )
    }

    fun generateRandomTweets(count: Int): List<TweetUiState> {
        return getHomeScreenTweets()
    }

    fun getSpaces(): List<SpaceCardUiState> {
        return generateRandomSpaceCards(10)
    }

    fun generateTrendingListItems(count: Int = 10): List<TrendingListItemUiState> {
        val labels = listOf("Tendência no Brasil", "Esportes", "Política", "Entretenimento", "Tecnologia")
        val titles = listOf("Verão 2026", "Copa do Mundo", "Nova atualização", "Assunto do momento", "Notícia urgente")
        return List(count) { i ->
            TrendingListItemUiState(
                label = labels[i % labels.size],
                title = titles[i % titles.size],
                tweetCount = "${(i + 1) * 1000} posts"
            )
        }
    }

    fun generateRandomChats(count: Int): List<ChatUiState> {
        return List(count) { i ->
            ChatUiState(
                userName = "Usuário $i",
                nickName = "user_$i",
                lastMessageText = "Oi! Tudo bem?",
                lastMessageDate = "1h"
            )
        }
    }

    fun generateRandomSpaceCards(numSpaces: Int): List<SpaceCardUiState> {
        return List(numSpaces) { i ->
            SpaceCardUiState(
                status = "Ao vivo",
                title = "Espaço $i",
                hostName = "Host $i",
                listenersCount = (i + 1) * 10
            )
        }
    }
}
