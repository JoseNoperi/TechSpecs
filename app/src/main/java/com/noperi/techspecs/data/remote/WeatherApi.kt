package com.noperi.techspecs.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

// 1. Clases para mapear la respuesta de la API
data class WeatherResponse(
    val name: String,
    val main: MainData,
    val weather: List<WeatherData>
)
data class MainData(val temp: Double)
data class WeatherData(val description: String)

// 2. Interfaz de Retrofit
interface WeatherApiService {
    @GET("weather")
    suspend fun getCityWeather(
        @Query("q") ciudad: String,
        @Query("appid") apiKey: String,
        @Query("units") units: String = "metric", // Para grados Celsius
        @Query("lang") lang: String = "es" // Para descripciones en español
    ): WeatherResponse
}

// 3. Instancia global de Retrofit
object RetrofitInstance {
    private const val BASE_URL = "https://api.openweathermap.org/data/2.5/"

    val api: WeatherApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(WeatherApiService::class.java)
    }
}