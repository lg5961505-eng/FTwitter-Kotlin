package com.jetpack.compose.twitter_clone.ui.componenets

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val TwBlue = Color(0xFF1DA1F2)
private val TwDivider = Color(0xFFE1E8ED)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainTopAppBar(
    onNavigationIconClicked: () -> Unit = {},
    // mantido só para não quebrar quem chama (agora o ícone é o menu azul)
    navigationIcon: @Composable () -> Unit = {},
    // mantido só para não quebrar quem chama; o botão "Change App Icon" foi removido
    onChangeAppIconClicked: () -> Unit = {}
) {
    Column {
        CenterAlignedTopAppBar(
            title = {
                Text(
                    text = "Página Inicial",
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 18.sp
                )
            },
            navigationIcon = {
                IconButton(onClick = onNavigationIconClicked) {
                    Icon(
                        imageVector = Icons.Filled.Menu,
                        contentDescription = "Menu",
                        tint = TwBlue
                    )
                }
            },
            actions = {
                IconButton(onClick = {}) {
                    Icon(
                        imageVector = Icons.Outlined.AutoAwesome,
                        contentDescription = "Destaques",
                        tint = TwBlue
                    )
                }
            }
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(0.5.dp)
                .background(TwDivider)
        )
    }
}
