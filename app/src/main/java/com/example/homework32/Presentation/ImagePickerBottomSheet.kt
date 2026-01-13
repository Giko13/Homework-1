package com.example.homework32.Presentation
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.core.os.bundleOf
import androidx.fragment.app.setFragmentResult
import com.example.homework32.R
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class ImagePickerBottomSheet : BottomSheetDialogFragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val view = inflater.inflate(R.layout.layout_bottom_sheet, container, false)
        view.findViewById<Button>(R.id.btnCamera).setOnClickListener {
            setFragmentResult(REQUEST_KEY, bundleOf(CHOICE_KEY to true))
            dismiss()
        }
        view.findViewById<Button>(R.id.btnGallery).setOnClickListener {
            setFragmentResult(REQUEST_KEY, bundleOf(CHOICE_KEY to false))
            dismiss()
        }
        return view
    }

    companion object {
        const val REQUEST_KEY = "image_picker_request"
        const val CHOICE_KEY = "choice"
        fun newInstance(): ImagePickerBottomSheet {
            return ImagePickerBottomSheet()
        }
    }
}