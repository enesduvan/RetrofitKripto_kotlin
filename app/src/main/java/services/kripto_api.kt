package services


import model.kripto_model
import retrofit2.http.GET
import retrofit2.http.Query

interface kripto_api {

    //liiste halinde verileri çek
    @GET("coins/markets")
    fun get_data( @Query("vs_currency") currency: String = "usd") : retrofit2.Call <List<kripto_model>>
}