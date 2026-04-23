package com.example.androidunex

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.androidunex.ui.theme.AndroidUnexTheme
import java.util.Locale
import androidx.compose.material3.ButtonDefaults

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroidUnexTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    SaudacaoUsuario(
                        name = "Gustavo",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

val poppins = FontFamily(
    Font(resId=R.font.poppins_regular, weight=FontWeight.Normal),
    Font(resId=R.font.poppins_bold, weight=FontWeight.Bold),
    Font(resId=R.font.poppins_semibold, weight=FontWeight.SemiBold),
    Font(resId=R.font.poppins_thin, weight=FontWeight.Thin),
    Font(resId=R.font.poppins_medium, weight=FontWeight.Medium)
)

@Composable
fun SaudacaoUsuario(name: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
    ) {
        Text(
            text = "Olá, $name",
            color = Color.Black,
            fontWeight = FontWeight.Medium,
            fontSize = 32.sp,
            fontFamily = poppins
        )
        Text(
            text =  "O que você quer pedir hoje?",
            color = Color.Black,
            fontWeight = FontWeight.Normal,
            fontSize = 12.sp,
            fontFamily = poppins
        )
    }
}

@Preview(showBackground = true)
@Composable
fun SaudacaoUsuarioPreview() {
    SaudacaoUsuario(name = "Gustavo")
}

@Preview(showBackground = true)
@Composable
fun TipoPratoPreview() {
    TipoPrato(drawableId=R.drawable.all_plates, nomePrato="All")
}

@Composable
fun TipoPrato(drawableId: Int, nomePrato: String = "None") {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(id = drawableId),
            contentDescription = "Prato $nomePrato",
            modifier = Modifier.size(width = 27.dp, height = 21.dp)
        )
        Text(
            text = nomePrato,
            color = Color.Black,
            fontWeight = FontWeight.Normal,
            fontSize = 12.sp,
            fontFamily = poppins
        )
    }
}

@Composable
fun ItemPedido(
    imageId: Int,
    titulo: String,
    descricao: String,
    preco: Double,
    quantidade: Int
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth()
    ) {
        Image(
            painter = painterResource(id = imageId),
            contentDescription = titulo,
            modifier = Modifier
                .padding(start = 30.dp)
                .size(100.dp)
        )

        Column(
            modifier = Modifier
                .padding(start = 20.dp, top = 10.dp)
                .weight(1f)
        ) {
            Text(
                text = titulo,
                fontFamily = poppins,
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium,
                color = Color.Black
            )
            Text(
                text = descricao,
                fontFamily = poppins,
                fontSize = 12.sp,
                fontWeight = FontWeight.Normal,
                color = Color.Gray
            )
        }

        Column(
            modifier = Modifier
                .padding(start = 30.dp, top = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = String.format(Locale.forLanguageTag("pt-BR"), "R$ %.2f", preco),
                fontFamily = poppins,
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium,
                color = Color.Black
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(top = 8.dp)
            ) {
                Button(
                    onClick = { },
                    modifier = Modifier.size(24.dp),
                    contentPadding = PaddingValues(0.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Transparent,
                        contentColor = Color.Black
                    )
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.reduzir),
                        contentDescription = "Reduzir",
                        modifier = Modifier.fillMaxSize()
                    )
                }

                Text(
                    text = quantidade.toString(),
                    fontFamily = poppins,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.Black,
                    modifier = Modifier.padding(horizontal = 10.dp)
                )

                Button(
                    onClick = { },
                    modifier = Modifier.size(24.dp),
                    contentPadding = PaddingValues(0.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Transparent,
                        contentColor = Color.Black
                    )
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.somar),
                        contentDescription = "Somar",
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ItemPedidoPreview() {
    ItemPedido(
        imageId = R.drawable.macarrao,
        titulo = "Macarrão",
        descricao = "com camarão, ovos e porco",
        preco = 7.50,
        quantidade = 8000
    )
}