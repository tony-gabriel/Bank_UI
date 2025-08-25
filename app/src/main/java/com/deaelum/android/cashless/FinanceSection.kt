package com.deaelum.android.cashless

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.InsertChart
import androidx.compose.material.icons.rounded.MonetizationOn
import androidx.compose.material.icons.rounded.StarHalf
import androidx.compose.material.icons.rounded.Wallet
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.deaelum.android.cashless.ui.theme.BlueStart
import com.deaelum.android.cashless.ui.theme.GreenStart
import com.deaelum.android.cashless.ui.theme.OrangeStart
import com.deaelum.android.cashless.ui.theme.PurpleStart

val finance = listOf(
    Finance(
        icon = Icons.Rounded.StarHalf,
        name = "My\nBusiness",
        iconContainerBackground = OrangeStart
    ),
    Finance(
        icon = Icons.Rounded.Wallet,
        name = "My\nWallet",
        iconContainerBackground = BlueStart
    ),
    Finance(
        icon = Icons.Rounded.InsertChart,
        name = "Finance\nAnalytics",
        iconContainerBackground = PurpleStart
    ),
    Finance(
        icon = Icons.Rounded.MonetizationOn,
        name = "My\nTransactions",
        iconContainerBackground = GreenStart
    ),
)

@Preview(showBackground = true)
@Composable
fun FinanceSection() {
    Column {
        Text(
            text = "Finance",
            fontSize = 20.sp,
            color = MaterialTheme.colorScheme.onBackground,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(16.dp)
        )

        LazyRow {
            items(finance.size) {
                FinanceItem(it)
            }
        }
    }
}

@Composable
fun FinanceItem(index: Int) {
    val financeObject = finance[index]
    val paddingEnd = if (index == finance.size - 1) 16.dp else 0.dp

    Box(
        modifier = Modifier
            .padding(start = 16.dp, end = paddingEnd)

    ) {
        Column(
            Modifier
                .clip(RoundedCornerShape(20.dp))
                .background(MaterialTheme.colorScheme.secondaryContainer)
                .size(120.dp)
                .clickable { }
                .padding(horizontal = 14.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Icon(
                imageVector = financeObject.icon,
                contentDescription = financeObject.name,
                modifier = Modifier
                    .clip(RoundedCornerShape(10.dp))
                    .background(financeObject.iconContainerBackground)
                    .padding(5.dp),
                tint = Color.White,
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = financeObject.name,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(bottom = 3.dp)
            )

        }
    }
}
