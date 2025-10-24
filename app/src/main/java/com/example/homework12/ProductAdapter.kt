import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.homework12.R
class ProductAdapter(private var products: List<Product>) :
    RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {
    class ProductViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imageView: ImageView = view.findViewById(R.id.iv_product_image)
        val nameTextView: TextView = view.findViewById(R.id.tv_product_name)
        val priceTextView: TextView = view.findViewById(R.id.tv_product_price)
        val favoriteIcon: ImageView = view.findViewById(R.id.iv_favorite)
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_product, parent, false)
        return ProductViewHolder(view)
    }
    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val product = products[position]
        holder.nameTextView.text = product.title
        holder.priceTextView.text = product.price
        holder.imageView.setImageResource(product.imageResId)
        val heartIconRes = if (product.isFavorite) R.drawable.ic_heart_filled else R.drawable.ic_heart_empty
        holder.favoriteIcon.setImageResource(heartIconRes)
    }
    override fun getItemCount() = products.size
    fun updateProducts(newProducts: List<Product>) {
        products = newProducts
        notifyDataSetChanged()
    }
}