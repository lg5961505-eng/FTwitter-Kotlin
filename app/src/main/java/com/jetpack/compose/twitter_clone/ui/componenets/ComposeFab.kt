package com.jetpack.compose.twitter_clone.ui.componenets

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Botão azul flutuante de "Tweetar"
@Composable
fun ComposeFab(onClick: () -> Unit = {}) {
    FloatingActionButton(
        onClick = onClick,
        shape = CircleShape,
        containerColor = Color(0xFF1DA1F2),
        contentColor = Color.White
    ) {
        Icon(
            imageVector = Icons.Filled.Edit,
            contentDescription = "Tweetar"
        )
    }
}
