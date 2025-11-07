package com.example.summary4
import android.app.DatePickerDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.summary4.databinding.FragmentRegistrationBinding
import com.example.summary4.model.FormField
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.InputStreamReader
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
class RegistrationFragment : Fragment(), FormInteractionListener {
    private var _binding: FragmentRegistrationBinding? = null
    private val binding get() = _binding!!
    private val fieldValues = mutableMapOf<Int, String>()
    private var formAdapter: FormAdapter? = null
    private var allFields: List<FormField> = emptyList()
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentRegistrationBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.registrationRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.registerButton.setOnClickListener {
            if (validateFields()) {
                Toast.makeText(context, "Registration Successful!", Toast.LENGTH_SHORT).show()
            }
        }
        loadRegistrationFieldsFromRaw()
    }
    private fun loadRegistrationFieldsFromRaw() {
        lifecycleScope.launch {
            try {
                allFields = withContext(Dispatchers.IO) {
                    val inputStream = resources.openRawResource(R.raw.form_fields)
                    val reader = InputStreamReader(inputStream)
                    val listType = object : TypeToken<List<FormField>>() {}.type
                    Gson().fromJson(reader, listType) ?: emptyList()
                }
                updateUiWithFields()
            } catch (e: Exception) {
                Toast.makeText(context, "Error reading JSON: ${e.message}", Toast.LENGTH_LONG).show()
                e.printStackTrace()
            }
        }
    }
    private fun updateUiWithFields() {
        val activeFields = allFields.filter { it.isActive }
        formAdapter = FormAdapter(activeFields, this, fieldValues)
        binding.registrationRecyclerView.adapter = formAdapter
    }
    override fun onInputTextChanged(fieldId: Int, text: String) {
        fieldValues[fieldId] = text.trim()
    }
    override fun onChooserClicked(field: FormField) {
        when (field.hint) {
            "Birthday" -> showDatePicker(field)
            "Gender" -> showGenderChooser(field)
        }
    }
    private fun showDatePicker(field: FormField) {
        val calendar = Calendar.getInstance()
        val datePickerDialog = DatePickerDialog(
            requireContext(),
            { _, year, month, dayOfMonth ->
                val selectedDate = Calendar.getInstance()
                selectedDate.set(year, month, dayOfMonth)
                val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                val formattedDate = sdf.format(selectedDate.time)
                fieldValues[field.fieldId] = formattedDate
                formAdapter?.notifyDataSetChanged()
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        )
        datePickerDialog.show()
    }
    private fun showGenderChooser(field: FormField) {
        val options = field.options?.toTypedArray() ?: return
        AlertDialog.Builder(requireContext())
            .setTitle("Select Gender")
            .setItems(options) { _, which ->
                val selectedGender = options[which]
                fieldValues[field.fieldId] = selectedGender
                formAdapter?.notifyDataSetChanged()
            }
            .show()
    }
    private fun validateFields(): Boolean {
        allFields.filter { it.isActive }.forEach { field ->
            val value = fieldValues[field.fieldId] ?: ""
            if (field.isRequired && value.isBlank()) {
                Toast.makeText(context, "Field '${field.hint}' is required", Toast.LENGTH_SHORT).show()
                return false
            }
        }
        return true
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
