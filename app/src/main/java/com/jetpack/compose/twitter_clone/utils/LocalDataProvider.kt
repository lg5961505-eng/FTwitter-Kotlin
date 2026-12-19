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
                userName = "Silvia",
                nickName = "machadocomida",
                date = "1h",
                tweetText = "Quando chega o verão, nada melhor que um bowl de pitaya geladinho. Refrescante e nutritivo! #verão2020 #frutadoVerão #pitaiabowl",
                commentsCount = 12,
                retweetCount = 4,
                likesCount = 5,
                viewsCount = 320,
                tweetImageId = null
            ),
            TweetUiState(
                userName = "Bert",
                nickName = "blococoperere2",
                date = "1h",
                tweetText = "Oi, verão! ☀️ #Rio40graus #verao2020 #cidadamaravilhosa",
                commentsCount = 8,
                retweetCount = 2,
                likesCount = 5,
                viewsCount = 210,
                tweetImageId = null
            ),
            TweetUiState(
                userName = "Kian",
                nickName = "naturelvr49",
                date = "15h",
                tweetText = "😍😍😍",
                commentsCount = 45,
                retweetCount = 21,
                likesCount = 342,
                viewsCount = 1200,
                tweetImageId = R.drawable.post_image_1
            ),
            TweetUiState(
                userName = "Ana",
                nickName = "anaclara",
                date = "2h",
                tweetText = "Dia incrível com a galera! #verao2020 #tbt",
                commentsCount = 5,
                retweetCount = 1,
                likesCount = 18,
                viewsCount = 180,
                tweetImageId = null
            ),
            TweetUiState(
                userName = "Lucas",
                nickName = "lucaspixalerta",
                date = "3h",
                tweetText = "Alguém mais viciado nesse jogo novo? 🎮",
                commentsCount = 10,
                retweetCount = 3,
                likesCount = 25,
                viewsCount = 400,
                tweetImageId = null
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
        val titles = listOf(
            "Verão 2026",
            "Copa do Mundo",
            "Nova atualização",
            "Assunto do momento",
            "Notícia urgente"
        )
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
