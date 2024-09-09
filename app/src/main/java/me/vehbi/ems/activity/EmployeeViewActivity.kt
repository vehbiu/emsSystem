package me.vehbi.ems.activity

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.activity.addCallback
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import me.vehbi.ems.MainActivity
import me.vehbi.ems.R
import me.vehbi.ems.ems.Employee
import me.vehbi.ems.ems.Role
import me.vehbi.ems.util.DatabaseHelper

class EmployeeViewActivity : AppCompatActivity() {
    private lateinit var employee: Employee
    private lateinit var db: DatabaseHelper

    // UI elements
    private lateinit var employeeIdTextView: TextView
    private lateinit var nameEditText: TextView
    private lateinit var salaryEditText: TextView
    private lateinit var roleSpinner: Spinner
    private lateinit var saveButton: Button
    private lateinit var deleteButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_employee_view)

        db = DatabaseHelper.getInstance(this)

        // Initialize UI elements
        initializeUI()

        val employeeId = intent.getLongExtra("employeeId", -1)
        employee = db.getEmployee(employeeId)!!

        // Handle back press to navigate to MainActivity
        onBackPressedDispatcher.addCallback(this) {
            startActivity(Intent(this@EmployeeViewActivity, MainActivity::class.java))
            finish()
        }

        // Populate UI with employee data
        updateView()
    }

    private fun initializeUI() {
        employeeIdTextView = findViewById(R.id.employeeId)
        nameEditText = findViewById(R.id.editTextName)
        salaryEditText = findViewById(R.id.editTextSalary)
        roleSpinner = findViewById(R.id.spinnerRole)
        saveButton = findViewById(R.id.buttonSave)
        deleteButton = findViewById(R.id.buttonDelete)

        saveButton.setOnClickListener { saveEmployee() }
        deleteButton.setOnClickListener { deleteEmployee() }

        val roleAdapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            db.getRoles()
        ).apply {
            setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        }
        roleSpinner.adapter = roleAdapter
    }

    private fun deleteEmployee() {
        AlertDialog.Builder(this)
            .setTitle("Delete Employee")
            .setMessage("Are you sure you want to delete this employee?")
            .setPositiveButton(android.R.string.ok) { _, _ ->
                db.deleteEmployee(employee)
                startActivity(Intent(this, MainActivity::class.java))
                finish()
            }
            .setNegativeButton(android.R.string.cancel, null)
            .setIcon(android.R.drawable.ic_dialog_alert)
            .show()
    }

    private fun saveEmployee() {
        val name = nameEditText.text.toString()
        val salary = salaryEditText.text.toString().toDoubleOrNull() ?: return
        val roleId = (roleSpinner.selectedItem as Role).id

        employee.name = name
        employee.salary = salary
        employee.role = roleId

        db.updateEmployee(employee)
        updateView()
        Toast.makeText(this, "Employee updated", Toast.LENGTH_SHORT).show()
    }

    private fun updateView() {
        employeeIdTextView.text = getString(R.string.id, employee.id)
        nameEditText.text = employee.name
        salaryEditText.text = employee.salary.toString()
    }
}
