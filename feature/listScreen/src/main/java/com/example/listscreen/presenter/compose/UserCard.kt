package com.example.listscreen.presenter.compose

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.listscreen.R
import com.example.listscreen.presenter.compose.ui.AppTypography


@Composable
fun UserCard(){


}

@Composable
private fun Card(){
    Row(
        modifier = Modifier
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clip(RoundedCornerShape(CornerSize(8.dp)))
            .background(color = Color.White)
            .fillMaxWidth()

    ) {
        Image(
            painter = painterResource(R.drawable.user_test_icon),
            contentDescription = null,
            modifier = Modifier
                .padding(8.dp)
                .size(100.dp)
                .clip(RoundedCornerShape(CornerSize(16.dp)))

        )
        Column(modifier = Modifier
            .padding( horizontal = 8.dp, vertical = 16.dp)
        ){
            Text(
                text = "Maksim Chernov",
                style = AppTypography.bodyLarge,
                modifier = Modifier.padding(vertical = 4.dp)
            )
            Text(
                text = "89089594074",
                style = AppTypography.labelSmall,
                color = Color.Gray
            )
            Text(
                text = "ru",
                style = AppTypography.labelSmall,
                color = Color.Gray
            )

        }

    }
}


@Preview
@Composable
fun preview(){
    Card()
}