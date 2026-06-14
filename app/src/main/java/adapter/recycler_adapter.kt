package adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.enesduvan.retrofitkripto.databinding.RecyclerRowBinding
import model.kripto_model

/////////// LİSTENER KISMINI YAPMADIM ///// DERS ADAPTÖR YAZIMI
class recycler_adapter(val kripto_list : ArrayList<kripto_model>)
    : RecyclerView.Adapter<recycler_adapter.Recycler_holder> (){
    val color: Array<String> = arrayOf(
        "#F44336", // kırmızı
        "#E91E63", // pembe
        "#9C27B0", // mor
        "#673AB7", // deep mor
        "#3F51B5", // indigo
        "#2196F3", // mavi
        "#009688", // teal
        "#4CAF50", // yeşil
        "#FF9800", // turuncu
        "#795548"  // kahverengi
    )


    class Recycler_holder(val binding: RecyclerRowBinding): RecyclerView.ViewHolder(binding.root) {
            //ilk oluşturduğunda ne olacak
            fun bind(kriptoModel: kripto_model){

            }
        }
        override fun onCreateViewHolder(//recyler_row burada bağlanır (olşturulan layout)
            parent: ViewGroup,
            viewType: Int
        ): Recycler_holder {
            val binding = RecyclerRowBinding.inflate(LayoutInflater.from(parent.context),parent,false)
            return Recycler_holder(binding)
        }

        override fun onBindViewHolder(
            //bağlandıktan sonra ne olacak
            holder: Recycler_holder,
            position: Int
        ) {
            holder.binding.nameText.text = kripto_list.get(position).name.toString()
            holder.binding.currentPriceText.text = kripto_list.get(position).current_price.toString()
            val selectedColor = Color.parseColor(color[position % color.size])
            holder.binding.root.setBackgroundColor(selectedColor)
            //liste içindeki isimleri al recyler içine yaz

        }

        override fun getItemCount(): Int {
            //kaç kere kullanılacak
            return kripto_list.count()
        }
    }
