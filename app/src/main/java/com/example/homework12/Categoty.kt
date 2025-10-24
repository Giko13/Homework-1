enum class CategoryType {
    ALL, PARTY, CAMPING, CATEGORY1, CATEGORY2, CATEGORY3
}
data class Category(
    val type: CategoryType,
    val label: String,
    val iconResId: Int? = null,
    val isActive: Boolean = false
)