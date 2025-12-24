import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.prakpmob.proyekpmob.DetailActivity
import com.prakpmob.proyekpmob.Meal
import com.prakpmob.proyekpmob.R

class resepAdapter(private var listMeal: List<Meal>) : RecyclerView.Adapter<resepAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val name: TextView = view.findViewById(R.id.tvRecipeName)
        val image: ImageView = view.findViewById(R.id.imgRecipe)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_resep, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val meal = listMeal[position]
        holder.name.text = meal.strMeal

        Glide.with(holder.itemView.context)
            .load(meal.strMealThumb)
            .into(holder.image)

        // Cari ID tombol LIHAT RESEP Anda (misal ID-nya: btnLihatResep)
        val btnLihat = holder.itemView.findViewById<android.widget.Button>(R.id.btnDetail)

        btnLihat.setOnClickListener {
            val intent = android.content.Intent(holder.itemView.context, DetailActivity::class.java)
            intent.putExtra("EXTRA_MEAL", meal) // Mengirim data objek meal
            holder.itemView.context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = listMeal.size

    fun setData(newList: List<Meal>) {
        listMeal = newList
        notifyDataSetChanged()
    }
}