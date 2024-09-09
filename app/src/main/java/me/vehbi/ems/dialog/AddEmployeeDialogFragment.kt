package me.vehbi.ems.dialog

import android.app.Dialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import androidx.fragment.app.DialogFragment
import me.vehbi.ems.R
import me.vehbi.ems.ems.Role
import me.vehbi.ems.util.DatabaseHelper

class AddEmployeeDialogFragment : DialogFragment() {

    interface AddEmployeeListener {
        fun onEmployeeAdded(name: String, role: Role, salary: Double)
    }

    // UI elements
    private lateinit var nameEditText: EditText
    private lateinit var roleSpinner: Spinner
    private lateinit var salaryEditText: EditText
    private lateinit var addButton: Button
    private lateinit var cancelButton: Button

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val dialog = super.onCreateDialog(savedInstanceState)
        val view = LayoutInflater.from(context).inflate(R.layout.dialog_add_employee, null)
        dialog.setContentView(view)

        // Initialize UI elements
        initializeUI(view)

        addButton.setOnClickListener {
            val name = nameEditText.text.toString()
            val role = roleSpinner.selectedItem as Role
            val salary = salaryEditText.text.toString().toDoubleOrNull() ?: 0.0

            (targetFragment as? AddEmployeeListener)?.onEmployeeAdded(name, role, salary)
            dismiss()
        }

        cancelButton.setOnClickListener {
            dismiss()
        }

        return dialog
    }

    private fun initializeUI(view: View) {
        nameEditText = view.findViewById(R.id.nameEditText)
        roleSpinner = view.findViewById(R.id.spinnerRole)
        salaryEditText = view.findViewById(R.id.salaryEditText)
        addButton = view.findViewById(R.id.addButton)
        cancelButton = view.findViewById(R.id.cancelButton)

        val roleAdapter = ArrayAdapter(
            view.context,
            android.R.layout.simple_spinner_item,
            DatabaseHelper.getInstance(view.context).getRoles()
        ).apply {
            setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        }
        roleSpinner.adapter = roleAdapter
    }
}
