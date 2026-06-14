package model

import com.google.gson.annotations.SerializedName

data class kripto_model (
    @SerializedName("name")
    val name : String ,
    @SerializedName("current_price")
    val current_price : String){
}