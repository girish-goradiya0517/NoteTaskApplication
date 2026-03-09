package com.example.notestaskapplication.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.notestaskapplication.R
import androidx.compose.ui.unit.sp


@Composable
fun EmptyState(
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
    iconResourceId: Int? = null,
    title: String?,
    message: String?,
    iconBackgroundColor: Color = colorResource(id = R.color.purple_200),
    iconTint: Color = Color.White,
    titleColor: Color = Color.Black,
    messageColor: Color = Color.Gray,
    iconSize: Dp = 200.dp,
    actionButton: (@Composable () -> Unit)? = null
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        icon?.let { safeIcon ->
            // Icon in circular background
            Box(
                modifier = Modifier
                    .wrapContentSize()
                    .clip(CircleShape)
                    .background(iconBackgroundColor)
                    .padding(8.dp)
                ,
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = safeIcon,
                    contentDescription = null,
                    tint = iconTint,
                    modifier = Modifier.size(iconSize)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
        iconResourceId?.let { iconId ->
            Box(
                modifier = Modifier
                    .wrapContentSize()
                    .clip(CircleShape)
                    .padding(8.dp)
                ,
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = iconId),
                    contentDescription = null,
                    modifier = Modifier.size(iconSize)
                )
            }
            Spacer(modifier = Modifier.height(24.dp))
        }

        // Title
        Text(
            text = title?: "Unknown",
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            color = titleColor,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Message
        Text(
            text = message?: "Something went wrong",
            fontSize = 14.sp,
            fontWeight = FontWeight.Normal,
            color = messageColor,
            textAlign = TextAlign.Center,
            lineHeight = 20.sp,
            modifier = Modifier.fillMaxWidth()
        )

        // Optional action button
        actionButton?.let {
            Spacer(modifier = Modifier.height(32.dp))
            it()
        }
    }
}
