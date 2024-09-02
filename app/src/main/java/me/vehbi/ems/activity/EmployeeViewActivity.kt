package me.vehbi.ems.activity

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.addCallback
import androidx.appcompat.app.AppCompatActivity
import me.vehbi.ems.MainActivity
import me.vehbi.ems.R
import me.vehbi.ems.ems.Employee
import me.vehbi.ems.util.DatabaseHelper

//extends appcompatactiviy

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

        updateView();
    }


    private fun saveEmployee(view: View) {
        employee.name = findViewById<TextView>(R.id.editTextName).text.toString()
        employee.salary = findViewById<TextView>(R.id.editTextSalary).text.toString().toDouble()
        DatabaseHelper.getInstance(this).updateEmployee(employee)
        updateView();
        Toast.makeText(this, "Employee updated", Toast.LENGTH_SHORT).show()
    }

    private fun updateView() {
        findViewById<TextView>(R.id.employeeId).text = getString(R.string.id, employee.id)
        findViewById<TextView>(R.id.editTextName).text = employee.name
        findViewById<TextView>(R.id.editTextSalary).text = employee.salary.toString()
    }

}