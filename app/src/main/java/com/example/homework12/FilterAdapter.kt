import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import androidx.core.content.ContextCompat
import com.example.homework12.R
class FilterAdapter(
    private var categories: List<Category>,
    private val onCategoryClick: (CategoryType) -> Unit
) : RecyclerView.Adapter<FilterAdapter.FilterViewHolder>() {
    class FilterViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val textView: TextView = view.findViewById(R.id.tv_filter_chip)
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FilterViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_filter_chip, parent, false)
        return FilterViewHolder(view)
    }
    override fun onBindViewHolder(holder: FilterViewHolder, position: Int) {
        val category = categories[position]
        val context = holder.textView.context
        holder.textView.text = category.label
        if (category.isActive) {
            holder.textView.setBackgroundResource(R.drawable.chip_background_active)
            holder.textView.setTextColor(ContextCompat.getColor(context, R.color.white))
            holder.textView.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0)
        } else {
            holder.textView.setBackgroundResource(R.drawable.chip_background_inactive)
            holder.textView.setTextColor(ContextCompat.getColor(context, R.color.light_gray))

            val iconRes = category.iconResId ?: 0
            holder.textView.setCompoundDrawablesWithIntrinsicBounds(iconRes, 0, 0, 0)
        }
        holder.textView.setOnClickListener {
            onCategoryClick(category.type)
        }
    }
    override fun getItemCount() = categories.size
    fun updateCategories(newCategories: List<Category>) {
        categories = newCategories
        notifyDataSetChanged()
    }
}