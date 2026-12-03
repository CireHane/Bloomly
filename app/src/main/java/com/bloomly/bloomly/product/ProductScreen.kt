package com.bloomly.bloomly.product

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
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.modifier.ModifierLocal
import androidx.compose.ui.modifier.modifierLocalProvider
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
fun ProductScreen(
    uiState: ProductUiState,
    onBack: () -> Unit,
    onNavBuy : (String) -> Unit
){
    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Filled.ArrowBackIosNew,
                contentDescription = null,
                modifier = Modifier.clickable(onClick = onBack)
            )
            Text(
                text = "Products",
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                fontFamily = LiberationSansFamily
            )
        }

        when{
            uiState.isLoading -> LoadingCompose()
            uiState.item==null -> ItemLostCompose()
            else -> {
                Spacer(Modifier.height(20.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ){
                    Image(
                        painterResource(uiState.item?.image ?: R.drawable.placeholder_400),
                        contentDescription = null,
                        Modifier.fillMaxWidth()
                    )
                }
                Spacer(Modifier.height(48.dp))
                Row(
                    Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column() {
                        Text(
                            text = uiState.item?.name ?: "",
                            textAlign = TextAlign.Start,
                            fontFamily = LiberationSansFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 5.em
                        )
                        Spacer(Modifier.height(10.dp))
                        Text(
                            text = "Rp." + formatPrice(uiState.item?.price ?: 0),
                            textAlign = TextAlign.Start,
                            fontFamily = LiberationSansFamily,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.tertiary,
                            fontSize = 5.em
                        )
                    }
                    Row() {
                        Icon(
                            Icons.Filled.Star,
                            contentDescription = null
                        )
                        Text(
                            text = "5.0",
                            textAlign = TextAlign.Start,
                            fontFamily = LiberationSansFamily,
                            fontSize = 3.em
                        )
                        Spacer(Modifier.width(4.dp))
                        Text(
                            text = "(120)",
                            textAlign = TextAlign.Start,
                            fontFamily = LiberationSansFamily,
                            color = MaterialTheme.colorScheme.tertiary,
                            fontSize = 3.em
                        )
                    }
                }
                Text(
                    text = uiState.item?.desc ?: "Description",
                    Modifier.fillMaxWidth(0.9f),
                    textAlign = TextAlign.Start,
                    fontFamily = LiberationSansFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 3.em,
                    color = MaterialTheme.colorScheme.tertiary
                )
                Spacer(Modifier.height(50.dp))
                Button(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.tertiary),
                    shape = RoundedCornerShape(12.dp),
                    onClick = {onNavBuy(uiState.id)}
                ) {
                    Text(
                        text = "Beli Sekarang",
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
    }
}

@Composable
fun LoadingCompose(){
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(vertical = 64.dp),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator(
            color = MaterialTheme.colorScheme.tertiary,
            strokeWidth = 6.dp
        )
    }
}

@Composable
fun ErrorCompose(error : String){
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 64.dp),
        contentAlignment = Alignment.Center
    )
    {
        Text(
            error,
            fontFamily = LiberationSansFamily,
            fontWeight = FontWeight.Normal
        )
    }
}

@Composable
fun ItemLostCompose(){
    Box(
        modifier =
            Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ){
        Text(
            "Item not Found",
            fontFamily = LiberationSansFamily,
            fontWeight = FontWeight.Bold
        )
    }
}