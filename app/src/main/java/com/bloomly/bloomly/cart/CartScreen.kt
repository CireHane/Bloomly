package com.bloomly.bloomly.cart

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalGridApi
import androidx.compose.foundation.layout.Grid
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCard
import androidx.compose.material.icons.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.FoodBank
import androidx.compose.material.icons.filled.RadioButtonChecked
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.StoreMallDirectory
import androidx.compose.material.icons.filled.Wallet
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import com.bloomly.bloomly.R
import com.bloomly.bloomly.data.Item
import com.bloomly.bloomly.formatPrice
import com.bloomly.bloomly.ui.theme.LiberationSansFamily

@Composable
fun CartScreen(
    uiState: CartUiState,
    onBack : () -> Unit,
    onNavBuy : () -> Unit,
    onPengirimanChecked : (Int) -> Unit,
    onPaymentChecked : (Int) -> Unit
){
    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Spacer(Modifier.height(4.dp))
        Text(
            "Checkout",
            fontSize = 6.em,
            fontFamily = LiberationSansFamily,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(12.dp))
        CartCard(uiState.item, onBack)
        Spacer(Modifier.height(12.dp))
        Text(
            text = "Metode Pengiriman",
            fontSize = 4.em,
            fontFamily = LiberationSansFamily,
            textAlign = TextAlign.Start,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(4.dp))
        PengirimanCard(1, "Instan(Same Day)", "Estimasi 2-4 Jam", 20000, uiState.pengiriman, onPengirimanChecked,)
        Spacer(Modifier.height(4.dp))
        PengirimanCard(2, "Regular", "Estimasi 1 Hari", 10000, uiState.pengiriman, onPengirimanChecked,)

        Spacer(Modifier.height(12.dp))
        Text(
            text = "Metode Pembayaran",
            fontSize = 4.em,
            fontFamily = LiberationSansFamily,
            textAlign = TextAlign.Start,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(4.dp))
        PaymentCard(1, Icons.Filled.StoreMallDirectory ,"Transfer Bank", uiState.payment, onPaymentChecked,)
        Spacer(Modifier.height(4.dp))
        PaymentCard(2, Icons.Filled.Wallet ,"E-Wallet", uiState.payment, onPaymentChecked,)


        Spacer(Modifier.height(50.dp))
        Button(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp, 18.dp),
            colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.tertiary),
            shape = RoundedCornerShape(12.dp),
            onClick = onNavBuy
        ) {
            Text(
                text = "Checkout",
                modifier = Modifier
                    .padding(12.dp),
                textAlign = TextAlign.Start,
                fontFamily = LiberationSansFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 5.em,
                color = MaterialTheme.colorScheme.primary
            )
        }

    }
}

@Composable
private fun CartCard(item: Item?, onClick:()->Unit){
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp, 5.dp),
        colors = CardDefaults.cardColors(
            MaterialTheme.colorScheme.primary,
            Color.Black
        ),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween

        ){
            Row(verticalAlignment = Alignment.CenterVertically){
                Box(
                    Modifier
                        .size(100.dp),
                    contentAlignment = Alignment.Center
                ){
                    Image(
                        painter = painterResource(item?.image ?: R.drawable.placeholder_400),
                        contentDescription = null,
                        contentScale = ContentScale.Fit
                    )
                }
                Column(
                    modifier = Modifier
                        .fillMaxHeight()
                        .padding(horizontal = 10.dp),
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = item?.name ?: "Name",
                        fontFamily = LiberationSansFamily,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = "Rp." + formatPrice(item?.price ?: 0),
                        fontFamily = LiberationSansFamily,
                        color = Color(0x65000000),
                        fontSize = 12.sp
                    )
                }

            }
            Icon(
                Icons.Filled.ExitToApp,
                tint = Color.Red,
                modifier = Modifier.clickable(onClick=onClick),
                contentDescription = null
            )

        }
    }
}

@Composable
private fun PengirimanCard(id:Int, text: String, subtext: String, price:Int, checked:Int, onClick: (Int) -> Unit){
    Row(
        Modifier
            .clickable(onClick = { onClick(id) })
            .fillMaxWidth()
            .background(
                MaterialTheme.colorScheme.primary,
                RoundedCornerShape(18.dp)
            )
            .padding(18.dp, 20.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row (verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Start)
            {
                Icon(
                    imageVector =
                    if(checked==id) {
                        Icons.Filled.RadioButtonChecked
                    }
                    else {
                        Icons.Filled.RadioButtonUnchecked
                    },
                    contentDescription = null,
                    modifier = Modifier
                        .background(MaterialTheme.colorScheme.secondary, RoundedCornerShape(25))
                        .padding(8.dp),
                    tint = MaterialTheme.colorScheme.tertiary
                )
                Spacer(Modifier.width(12.dp))
                Column {
                    Text(
                        text = text,
                        fontSize = 18.sp,
                        fontFamily = LiberationSansFamily,
                        color = Color.Black
                    )
                    Spacer(Modifier.height(2.dp))
                    Text(
                        text = subtext,
                        fontSize = 3.em,
                        fontFamily = LiberationSansFamily,
                        color = Color(0x60000000),
                    )
                }
            }

            Text(
                text = "Rp." + formatPrice(price),
                fontSize = 18.sp,
                fontFamily = LiberationSansFamily,
                color = Color.Black
            )
        }

    }
}

@Composable
private fun PaymentCard(id:Int, icon: ImageVector, text: String, checked:Int, onClick: (Int) -> Unit){
    Row(
        Modifier
            .clickable(onClick = { onClick(id) })
            .fillMaxWidth()
            .background(
                MaterialTheme.colorScheme.primary,
                RoundedCornerShape(18.dp)
            )
            .padding(18.dp, 20.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row (verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Start)
            {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    modifier = Modifier
                        .background(MaterialTheme.colorScheme.secondary, RoundedCornerShape(10))
                        .padding(8.dp),
                    tint = MaterialTheme.colorScheme.tertiary
                )
                Spacer(Modifier.width(12.dp))
                Column {
                    Text(
                        text = text,
                        fontSize = 18.sp,
                        fontFamily = LiberationSansFamily,
                        color = Color.Black
                    )
                }
            }

            Icon(
                imageVector =
                    if(checked==id) {
                        Icons.Filled.RadioButtonChecked
                    }
                    else {
                        Icons.Filled.RadioButtonUnchecked
                    },
                contentDescription = null,
                modifier = Modifier
                    .padding(8.dp),
                tint = MaterialTheme.colorScheme.tertiary
            )
        }

    }
}