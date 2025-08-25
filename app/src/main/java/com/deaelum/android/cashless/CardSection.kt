package com.deaelum.android.cashless

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.deaelum.android.cashless.ui.theme.BlueEnd
import com.deaelum.android.cashless.ui.theme.BlueStart
import com.deaelum.android.cashless.ui.theme.GreenEnd
import com.deaelum.android.cashless.ui.theme.GreenStart
import com.deaelum.android.cashless.ui.theme.OrangeEnd
import com.deaelum.android.cashless.ui.theme.OrangeStart
import com.deaelum.android.cashless.ui.theme.PurpleEnd
import com.deaelum.android.cashless.ui.theme.PurpleStart

val cards = listOf(
    Card(
        cardType = "VISA",
        cardNumber = "4848 0383 4984 5959",
        cardName = "Business",
        balance = 532.49,
        color = getGradient(PurpleStart, PurpleEnd)
    ),

    Card(
        cardType = "MASTER CARD",
        cardNumber = "5956 0383 4984 5959",
        cardName = "Savings",
        balance = 103.49,
        color = getGradient(BlueStart, BlueEnd)
    ),

    Card(
        cardType = "VISA",
        cardNumber = "4848 0383 4984 5959",
        cardName = "School",
        balance = 52.49,
        color = getGradient(OrangeStart, OrangeEnd)
    ),

    Card(
        cardType = "MASTER CARD",
        cardNumber = "5666 0383 4984 5959",
        cardName = "Trips",
        balance = 132.20,
        color = getGradient(GreenStart, GreenEnd)
    ),
)

fun getGradient(startColor: Color, endColor: Color): Brush{
    return Brush.horizontalGradient(colors = listOf(startColor, endColor))
}

@Preview(showBackground = true)
@Composable
fun CardSection() {
    LazyRow {
        items(cards.size){ index ->
            CardItem(index)
        }
    }
}

@Composable
fun CardItem(index: Int){
    val card = cards[index]
    var itemPaddingEnd = 0.dp
    if (index == cards.size - 1){
        itemPaddingEnd = 16.dp
    }

    var image = painterResource(id = R.drawable.visa_logo)
    if (card.cardType == "MASTER CARD"){
        image = painterResource(id = R.drawable.mastercard_logo)
    }

    Box(modifier = Modifier.padding(start = 16.dp, end = itemPaddingEnd)){
        Column(
            modifier = Modifier
                .clip(RoundedCornerShape(16.dp))
                .background(card.color)
                .width(250.dp)
                .height(160.dp)
                .clickable {  }
                .padding(vertical = 12.dp, horizontal = 16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Image(
                painter = image,
                contentDescription = card.cardName,
                modifier = Modifier.width(60.dp)
            )

            Spacer(modifier = Modifier.width(8.dp))

            Text(text = card.cardName,
                color = Color.White,
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.width(8.dp))

            Text(text = "$${card.balance}",
                color = Color.White,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.width(8.dp))

            Text(text = card.cardNumber,
                color = Color.White,
                fontSize = 14.sp
            )
        }
    }
}