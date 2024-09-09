package me.vehbi.ems.dialog

import android.app.Dialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.widget.Button
import android.widget.EditText
import androidx.fragment.app.DialogFragment
import me.vehbi.ems.R

class AddRoleDialogFragment : DialogFragment() {

    interface AddRoleListener {
        fun onRoleAdded(name: String, description: String)
    }

    // UI elements
    private lateinit var nameEditText: EditText
    private lateinit var descriptionEditText: EditText
    private lateinit var addButton: Button
    private lateinit var cancelButton: Button

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val view = LayoutInflater.from(context).inflate(R.layout.dialog_add_role, null)
        val dialog = Dialog(requireContext()).apply {
            setContentView(view)
        }

        // Initialize UI elements
        initializeUI(view)

        addButton.setOnClickListener {
            val name = nameEditText.text.toString()
            val description = descriptionEditText.text.toString()

            (targetFragment as? AddRoleListener)?.onRoleAdded(name, description)
            dismiss()
        }

        cancelButton.setOnClickListener {
            dismiss()
        }

        return dialog
    }

    private fun initializeUI(view: View) {
        nameEditText = view.findViewById(R.id.nameEditText)
        descriptionEditText = view.findViewById(R.id.descriptionEditText)
        addButton = view.findViewById(R.id.addButton)
        cancelButton = view.findViewById(R.id.cancelButton)
    }
}
