package me.vehbi.ems.activity

import android.app.Dialog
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
    private lateinit var employee: Employee;

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_employee_view);
        val employeeId = intent.getLongExtra("employeeId", -1)
        employee = DatabaseHelper.getInstance(this).getEmployee(employeeId)!!;

        onBackPressedDispatcher.addCallback(this) {
            val intent = Intent(this@EmployeeViewActivity, MainActivity::class.java)
            startActivity(intent)
            finish();
        }

        findViewById<Button>(R.id.buttonSave).setOnClickListener(this::saveEmployee)
        findViewById<Button>(R.id.buttonDelete).setOnClickListener(this::deleteEmployee)
//        findViewById<Spinner>(R.id.spinnerRole)
//        add items to Spinner
        ArrayAdapter<Role>(
            this,
            android.R.layout.simple_spinner_item,
            DatabaseHelper.getInstance(this).getRoles()
        ).also { adapter ->
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            findViewById<Spinner>(R.id.spinnerRole).adapter = adapter
        }
        updateView();
    }

    private fun deleteEmployee(view: View) {
        AlertDialog.Builder(this)
            .setTitle("Delete Employee")
            .setMessage("Are you sure you want to delete this employee?")
            .setPositiveButton(android.R.string.ok) { _, _ ->
                DatabaseHelper.getInstance(this).deleteEmployee(employee)
                val intent = Intent(this@EmployeeViewActivity, MainActivity::class.java)
                startActivity(intent)
                finish();
            }
            .setNegativeButton(android.R.string.cancel, null)
            .setIcon(android.R.drawable.ic_dialog_alert)
            .show()
    }


    private fun saveEmployee(view: View) {
        employee.name = findViewById<TextView>(R.id.editTextName).text.toString()
        employee.salary = findViewById<TextView>(R.id.editTextSalary).text.toString().toDouble()
        employee.role = (findViewById<Spinner>(R.id.spinnerRole).selectedItem as Role).id
        DatabaseHelper.getInstance(this).updateEmployee(employee)
        updateView();
        Toast.makeText(this, "Employee updated", Toast.LENGTH_SHORT).show()
    }

    private fun updateView() {
        findViewById<TextView>(R.id.employeeId).text = getString(R.string.id, employee.id)
        findViewById<TextView>(R.id.editTextName).text = employee.name
        findViewById<TextView>(R.id.editTextSalary).text = employee.salary.toString()
//        findViewById<Spinner>(R.id.spinnerRole).setSelection(employee.role.toInt() - 1)
    }

}