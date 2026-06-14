package view

import adapter.recycler_adapter
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.enesduvan.retrofitkripto.databinding.ActivityMainBinding
import model.kripto_model
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import services.kripto_api

class MainActivity : AppCompatActivity()  {
    private lateinit var binding: ActivityMainBinding
    private val BASE_URL = "https://api.coingecko.com/api/v3/"
    private var kriptoModelist : ArrayList<kripto_model>? = null
    private var recycler_adapter2 : recycler_adapter? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)

        val layoutManager : RecyclerView.LayoutManager = LinearLayoutManager(this)
        binding.recyclerView.layoutManager = layoutManager



        load_data()

    }
    //url
    //https://api.coingecko.com/api/v3/coins/markets?vs_currency=usd
    //örnek veri
    //  {
    //    "id": "bitcoin",
    //    "symbol": "btc",
    //    "name": "Bitcoin",
    //    "image": "https://coin-images.coingecko.com/coins/images/1/large/bitcoin.png?1696501400",
    //    "current_price": 71430,
    //    "market_cap": 1427298581682,
    //    "market_cap_rank": 1,
    //    "fully_diluted_valuation": 1427298581682,
    //    "total_volume": 39529652141,
    //    "high_24h": 71455,
    //    "low_24h": 68886,
    //    "price_change_24h": 2107.62,
    //    "price_change_percentage_24h": 3.04032,
    //    "market_cap_change_24h": 40721820092,
    //    "market_cap_change_percentage_24h": 2.93686,
    //    "circulating_supply": 19986306,
    //    "total_supply": 19986306,
    //    "max_supply": 21000000,
    //    "ath": 126080,
    //    "ath_change_percentage": -43.34569,
    //    "ath_date": "2025-10-06T18:57:42.558Z",
    //    "atl": 67.81,
    //    "atl_change_percentage": 105239.54644,
    //    "atl_date": "2013-07-06T00:00:00.000Z",
    //    "roi": null,
    //    "last_updated": "2026-02-08T19:55:42.721Z"
    //  },


    private fun load_data(){

        //verileri çekme
        val retrofit = Retrofit.Builder().
        baseUrl( BASE_URL).
        addConverterFactory(GsonConverterFactory.create()).
        build()

        val service = retrofit.create(kripto_api::class.java)
        val call = service.get_data()
        call.enqueue(object : Callback<List<kripto_model>>{
            override fun onResponse(
                //veriler başarıyla çekildi
                p0: Call<List<kripto_model>>,
                p1: Response<List<kripto_model>>
            ) {
                if (p1.isSuccessful){
                    p1.body()?.let {

                        val list = ArrayList(it)
                        kriptoModelist = list

                        recycler_adapter2 = recycler_adapter(list)
                        binding.recyclerView.adapter = recycler_adapter2
                    }
                }
            }

            override fun onFailure(
                //veriler  çekilmedi
                p0: Call<List<kripto_model>>,
                p1: Throwable
            ) {
                p1.printStackTrace()
            }

        })
    }

}
