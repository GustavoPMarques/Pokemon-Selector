package br.fiap.gustavo

import android.os.Bundle
import android.preference.PreferenceActivity.Header
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.fiap.gustavo.ui.theme.PokemonStarterTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PokemonStarterTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PokemonStarterScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}


val starters = listOf(
    Pokemon(ImageRes = R.drawable.charmander, nome = "Charmander"),
    Pokemon(ImageRes = R.drawable.bulbassaur, nome = "Bulbassaur"),
    Pokemon(ImageRes = R.drawable.squirtle, nome = "Squirtle")
)

@Composable
fun PokemonStarterScreen(
    modifier: Modifier = Modifier
) {
    var pokemonSelected by remember { mutableStateOf(starters.first()) }
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        PokeHeader(
            "Escolha seu Pokemon inicial!"

        )

        PokeCard(pokemonSelected)

        PokemonOptionList(
            pokemons = starters,
            pokemonSelected = pokemonSelected

        )  {
            pokemonSelected = it
        }


    }
}

@Composable
fun PokeHeader(
    label: String
) {
    Text(
        text = label,
        fontSize = 22.sp,
        fontWeight = FontWeight.Bold,
        textAlign = TextAlign.Center,
        modifier = Modifier.fillMaxWidth()

    )

}

data class Pokemon(
    val nome: String,
    val ImageRes: Int = R.drawable.pokeball_unselected
)

//VAL são variaveis imutaveis, diferente das VAR
@Composable
fun PokeCard(
    pokemon: Pokemon
) {
    Column(
        modifier = Modifier.fillMaxWidth().padding(25.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Image(
            painter = painterResource(pokemon.ImageRes),
            contentDescription = "Pokemon selecionado é o ${pokemon.nome}",
            modifier = Modifier.size(250.dp)
        )
    }
    Text(
        text = pokemon.nome.uppercase(),
        fontSize = 22.sp,
        fontWeight = FontWeight.Bold
    )

}

@Composable
fun PokemonOption(
    pokemon: Pokemon,
    selected: Boolean,
    onSelected: (Pokemon) -> Unit
) {

    Column(
        modifier = Modifier
            .clickable { onSelected(pokemon) }
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = if (selected)
                painterResource(R.drawable.pokeball_selected)
            else
                painterResource(R.drawable.pokeball_unselected),
            contentDescription = pokemon.nome,
            modifier = Modifier.size(40.dp),
            colorFilter = if (isSystemInDarkTheme() && !selected)
                ColorFilter.tint(Color.White)
            else
                null
        )
        Text(
            pokemon.nome,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,

        )
    }

}

@Composable
fun PokemonOptionList(
    pokemons: List<Pokemon>,
    pokemonSelected: Pokemon,
    onSelected: (Pokemon) -> Unit
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        pokemons.forEach { pokemon ->
            PokemonOption(
                pokemon = pokemon,
                selected = pokemon == pokemonSelected,
                onSelected = onSelected
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
private fun PokemonStarterScreenPreview() {

    PokemonStarterTheme {
        PokemonStarterScreen()
    }
}



