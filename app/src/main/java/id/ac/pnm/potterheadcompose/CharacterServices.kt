package id.ac.pnm.potterheadcompose

import id.ac.pnm.potterheadcompose.model.Character
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path

interface CharacterServices {

    @GET("/{language}/characters")
    suspend fun getAllCharacters(@Path("language") language : String = "en") : List<Character>

}

object ChracterApi {
    private const val BASE_URL = "https://potterapi-fedeperin.vercel.app/"

    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val serviceCharacter: CharacterServices by lazy {
        retrofit.create(CharacterServices::class.java)
    }
}