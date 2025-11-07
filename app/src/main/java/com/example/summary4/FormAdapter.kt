package com.example.summary4
import android.content.Context
import android.text.Editable
import android.text.InputType
import android.text.TextWatcher
import android.text.method.PasswordTransformationMethod
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.cardview.widget.CardView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.summary4.databinding.ItemChooserBinding
import com.example.summary4.databinding.ItemInputBinding
import com.example.summary4.model.FormField
interface FormInteractionListener {
    fun onChooserClicked(field: FormField)
    fun onInputTextChanged(fieldId: Int, text: String)
}
class FormAdapter(
    private val fieldList: List<FormField>,
    private val listener: FormInteractionListener,
    private val fieldValues: Map<Int, String>
) : RecyclerView.Adapter<FormAdapter.BaseViewHolder>() {
    private val groupedFields = fieldList.groupBy { it.fieldId / 100 }
    abstract class BaseViewHolder(itemView: CardView) : RecyclerView.ViewHolder(itemView) {
        abstract fun bind(fields: List<FormField>, values: Map<Int, String>, listener: FormInteractionListener)
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BaseViewHolder {
        val cardView = CardView(parent.context).apply {
            layoutParams = ViewGroup.MarginLayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            ).also {
                it.setMargins(0, 0, 0, (16 * resources.displayMetrics.density).toInt())
            }
            radius = 12 * resources.displayMetrics.density
            cardElevation = 0f
            setCardBackgroundColor(ContextCompat.getColor(context, android.R.color.white))
        }
        return GroupViewHolder(cardView)
    }
    override fun onBindViewHolder(holder: BaseViewHolder, position: Int) {
        val groupKey = groupedFields.keys.elementAt(position)
        val fieldsInGroup = groupedFields[groupKey]!!
        holder.bind(fieldsInGroup, fieldValues, listener)
    }
    override fun getItemCount(): Int = groupedFields.size
    class GroupViewHolder(private val card: CardView) : BaseViewHolder(card) {
        override fun bind(fields: List<FormField>, values: Map<Int, String>, listener: FormInteractionListener) {
            card.removeAllViews()
            val inflater = LayoutInflater.from(card.context)
            val container = android.widget.LinearLayout(card.context).apply {
                orientation = android.widget.LinearLayout.VERTICAL
                layoutParams = ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
                )
            }
            fields.forEachIndexed { index, field ->
                when (field.fieldType) {
                    "input" -> {
                        val binding = ItemInputBinding.inflate(inflater, container, false)
                        bindInput(binding, field, values[field.fieldId], listener, card.context)
                        container.addView(binding.root)
                    }
                    "chooser" -> {
                        val binding = ItemChooserBinding.inflate(inflater, container, false)
                        bindChooser(binding, field, values[field.fieldId], listener, card.context)
                        container.addView(binding.root)
                    }
                }
                if (index < fields.size - 1) {
                    val divider = android.view.View(card.context).apply {
                        layoutParams = android.widget.LinearLayout.LayoutParams(
                            android.widget.LinearLayout.LayoutParams.MATCH_PARENT,
                            (1 * resources.displayMetrics.density).toInt()
                        ).also {
                            it.setMargins((16 * resources.displayMetrics.density).toInt(), 0, (16 * resources.displayMetrics.density).toInt(), 0)
                        }
                        setBackgroundColor(ContextCompat.getColor(context, R.color.divider_color))
                    }
                    container.addView(divider)
                }
            }
            card.addView(container)
        }
        private fun bindInput(binding: ItemInputBinding, field: FormField, currentValue: String?, listener: FormInteractionListener, context: Context) {
            var textWatcher: TextWatcher? = null
            binding.textInputLayout.hint = if (field.isRequired) "${field.hint}*" else field.hint
            binding.textInputEditText.removeTextChangedListener(textWatcher)
            binding.textInputEditText.setText(currentValue)
            binding.textInputEditText.setSelection(currentValue?.length ?: 0)
            textWatcher = object : TextWatcher {
                override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                    listener.onInputTextChanged(field.fieldId, s.toString())
                }
                override fun afterTextChanged(s: Editable?) {}
            }
            binding.textInputEditText.addTextChangedListener(textWatcher)
            binding.textInputEditText.inputType = when (field.keyboardType) {
                "number" -> InputType.TYPE_CLASS_NUMBER
                "email" -> InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS
                "numberPassword" -> InputType.TYPE_CLASS_NUMBER or InputType.TYPE_NUMBER_VARIATION_PASSWORD
                else -> InputType.TYPE_CLASS_TEXT
            }
            if (field.keyboardType?.contains("Password") == true) {
                binding.textInputEditText.transformationMethod = PasswordTransformationMethod.getInstance()
            }

            val startIconResId = when (field.hint) {
                "Username", "Full Name" -> R.drawable.ic_person
                "Email", "PIN", "CONFIRM PIN" -> R.drawable.ic_lock
                "Phone" -> R.drawable.ic_phone
                else -> 0
            }
            if (startIconResId != 0) {
                binding.textInputLayout.startIconDrawable = ContextCompat.getDrawable(context, startIconResId)
            } else {
                binding.textInputLayout.startIconDrawable = null
            }
        }
        private fun bindChooser(binding: ItemChooserBinding, field: FormField, currentValue: String?, listener: FormInteractionListener, context: Context) {
            binding.chooserLayout.hint = null
            binding.chooserTextView.hint = if (field.isRequired) "${field.hint}*" else field.hint

            if (!currentValue.isNullOrEmpty()) {
                binding.chooserTextView.text = currentValue
                binding.chooserTextView.hint = null
            } else {
                binding.chooserTextView.text = ""
            }
            val startIconResId = when (field.hint) {
                "Birthday" -> R.drawable.ic_cake
                "Gender" -> R.drawable.ic_person
                else -> 0
            }
            if (startIconResId != 0) {
                binding.chooserLayout.startIconDrawable = ContextCompat.getDrawable(context, startIconResId)
            } else {
                binding.chooserLayout.startIconDrawable = null
            }

            binding.root.setOnClickListener { listener.onChooserClicked(field) }
        }
    }
}
