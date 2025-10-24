import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
class GalleryFragment : Fragment() {
    private lateinit var filterAdapter: FilterAdapter
    private lateinit var productAdapter: ProductAdapter
    private val allProducts = generateDummyProducts()
    private var currentFilter = CategoryType.ALL
    private var currentCategories = generateCategories(currentFilter)
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_gallery, container, false)
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupFilters(view)
        setupProducts(view)
    }
    private fun setupFilters(view: View) {
        val rvFilters: RecyclerView = view.findViewById(R.id.rv_filters)

        filterAdapter = FilterAdapter(currentCategories) { categoryType ->
            filterProducts(categoryType)
        }
        rvFilters.layoutManager = LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
        rvFilters.adapter = filterAdapter
    }
    private fun setupProducts(view: View) {
        val rvProducts: RecyclerView = view.findViewById(R.id.rv_products)
        productAdapter = ProductAdapter(allProducts)
        rvProducts.layoutManager = GridLayoutManager(context, 2)
        rvProducts.adapter = productAdapter
    }
    private fun filterProducts(categoryType: CategoryType) {
        if (currentFilter == categoryType) return

        currentFilter = categoryType
        val filteredProducts = if (categoryType == CategoryType.ALL) {
            allProducts
        } else {
            allProducts.filter { it.category == categoryType }
        }
        productAdapter.updateProducts(filteredProducts)
        currentCategories = generateCategories(categoryType)
        filterAdapter.updateCategories(currentCategories)
    }

    private fun generateCategories(active: CategoryType): List<Category> {
        return listOf(
            Category(CategoryType.ALL, "All", null, active == CategoryType.ALL),
            Category(CategoryType.PARTY, "Party", R.drawable.ic_play, active == CategoryType.PARTY),
            Category(CategoryType.CAMPING, "Camping", R.drawable.ic_tent, active == CategoryType.CAMPING),
            Category(CategoryType.CATEGORY1, "Category1", null, active == CategoryType.CATEGORY1),
            Category(CategoryType.CATEGORY2, "Category2", null, active == CategoryType.CATEGORY2),
            Category(CategoryType.CATEGORY3, "Category3", null, active == CategoryType.CATEGORY3)
        )
    }
    private fun generateDummyProducts(): List<Product> {
        return listOf(
            Product(1, "Belt suit blazer", "$120", R.drawable.product_black_jacket, CategoryType.PARTY, true),
            Product(2, "Yellow Hoodie", "$120", R.drawable.product_yellow_hoodie, CategoryType.PARTY),
            Product(3, "Blue Hoodie", "$120", R.drawable.product_blue_hoodie, CategoryType.CAMPING),
            Product(4, "Red Hoodie", "$120", R.drawable.product_red_hoodie, CategoryType.CAMPING, true),
            Product(5, "T-Shirt Summer", "$50", R.drawable.product_black_jacket, CategoryType.CATEGORY1),
            Product(6, "Warm Jacket", "$200", R.drawable.product_yellow_hoodie, CategoryType.CATEGORY2),
            Product(7, "Casual Top", "$80", R.drawable.product_blue_hoodie, CategoryType.CATEGORY3),
            Product(8, "Another Item", "$130", R.drawable.product_red_hoodie, CategoryType.CATEGORY1),
        )
    }
}