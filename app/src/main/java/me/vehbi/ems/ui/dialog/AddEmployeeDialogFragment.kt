package me.vehbi.ems.ui.dialog

import android.app.Activity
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

class AddEmployeeDialogFragment() : DialogFragment() {

    interface AddEmployeeListener {
        fun onEmployeeAdded(name: String, role: Role, salary: Double)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val dialog = super.onCreateDialog(savedInstanceState)
        val view = LayoutInflater.from(context).inflate(R.layout.dialog_add_employee, null)
        dialog.setContentView(view)

        val nameEditText: EditText = view.findViewById(R.id.nameEditText)
        ArrayAdapter<Role>(
            view.context,
            android.R.layout.simple_spinner_item,
            DatabaseHelper.getInstance(view.context).getRoles()
        ).also { adapter ->
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            view.findViewById<Spinner>(R.id.spinnerRole).adapter = adapter
        }

        val salaryEditText: EditText = view.findViewById(R.id.salaryEditText)
        val addButton: Button = view.findViewById(R.id.addButton)
        val cancelButton: Button = view.findViewById(R.id.cancelButton)

        addButton.setOnClickListener {
            val name = nameEditText.text.toString()
            val role = (view.findViewById<Spinner>(R.id.spinnerRole).selectedItem as Role)
            val salary = salaryEditText.text.toString().toDoubleOrNull() ?: 0.0

            (targetFragment as? AddEmployeeListener)?.onEmployeeAdded(name, role, salary)
            dismiss()
        }

        cancelButton.setOnClickListener {
            dismiss()
        }

        return dialog
    }

}
