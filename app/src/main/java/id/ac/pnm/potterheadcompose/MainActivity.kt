package id.ac.pnm.potterheadcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import id.ac.pnm.potterheadcompose.model.Character
import id.ac.pnm.potterheadcompose.ui.theme.PotterHeadComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val db = AppDatabase.getDatabase(applicationContext)

        setContent {

            val listCharacter : MutableList<Character> = mutableStateListOf()

            PotterHeadComposeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    LaunchedEffect(Unit) {
                        val response = db.characterDao().getCharacters()
                        if (response.isEmpty()){
                            val onlineResponse = ChracterApi.serviceCharacter.getAllCharacters()
                            db.characterDao().insert(*onlineResponse.toTypedArray())

                            listCharacter.clear()
                            listCharacter.addAll(onlineResponse)
                        } else {
                            listCharacter.clear()
                            listCharacter.addAll(response)
                        }

                    }

                    LazyColumn {
                        items(listCharacter){ character ->
                            ItemBook(
                                character = character,
                                modifier = Modifier.padding(innerPadding)
                            )
                        }

                    }

                }
            }
        }
    }
}

@Composable
fun ItemBook(character: Character, modifier: Modifier = Modifier) {

    Row(modifier = Modifier.padding(8.dp, 4.dp)) {
        AsyncImage(
            character.image,
            "Photos",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(100.dp)
                .clip(CircleShape)
        )

        Column {

            Text(
                text = character.fullName ?: "",
                fontSize = 24.sp
            )

            Text(
                text = character.birthdate ?: "",
            )

        }

    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    PotterHeadComposeTheme {
        ItemBook(Character())
    }
}