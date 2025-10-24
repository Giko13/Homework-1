data class Product(
    val id: Int,
    val title: String,
    val price: String,
    val imageResId: Int,
    val category: CategoryType,
    val isFavorite: Boolean = false
)