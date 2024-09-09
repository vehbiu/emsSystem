package me.vehbi.ems.activity

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.addCallback
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import me.vehbi.ems.MainActivity
import me.vehbi.ems.R
import me.vehbi.ems.ems.Role
import me.vehbi.ems.util.DatabaseHelper

class RoleViewActivity : AppCompatActivity() {
    private lateinit var role: Role
    private lateinit var roleIdTextView: TextView
    private lateinit var roleNameEditText: TextView
    private lateinit var roleDescriptionEditText: TextView
    private lateinit var saveButton: Button
    private lateinit var deleteButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_role_view)

        // Initialize DatabaseHelper and Role object
        val roleId = intent.getLongExtra("roleId", -1)
        role = DatabaseHelper.getInstance(this).getRole(roleId)!!

        // Initialize UI elements
        initializeUI()

        // Handle back press to navigate to MainActivity
        onBackPressedDispatcher.addCallback(this) {
            val intent = Intent(this@RoleViewActivity, MainActivity::class.java).apply {
                putExtra("switchTo", "roles")
            }
            startActivity(intent)
            finish()
        }

        // Populate UI with role data
        updateView()
    }

    private fun initializeUI() {
        roleIdTextView = findViewById(R.id.roleId)
        roleNameEditText = findViewById(R.id.editTextRoleName)
        roleDescriptionEditText = findViewById(R.id.editTextRoleDescription)
        saveButton = findViewById(R.id.buttonSave)
        deleteButton = findViewById(R.id.buttonDelete)

        saveButton.setOnClickListener { saveRole() }
        deleteButton.setOnClickListener { deleteRole() }
    }

    private fun deleteRole() {
        val count: UInt = DatabaseHelper.getInstance(this).countEmployees(role)
        AlertDialog.Builder(this)
            .setTitle("Delete Role")
            .setMessage("Are you sure you want to delete this role? This role is assigned to $count employees.")
            .setPositiveButton(android.R.string.ok) { _, _ ->
                DatabaseHelper.getInstance(this).deleteRole(role)
                val intent = Intent(this, MainActivity::class.java).apply {
                    putExtra("switchTo", "roles")
                }
                startActivity(intent)
                finish()
            }
            .setNegativeButton(android.R.string.cancel, null)
            .setIcon(android.R.drawable.ic_dialog_alert)
            .show()
    }

    private fun saveRole() {
        role.name = roleNameEditText.text.toString()
        role.description = roleDescriptionEditText.text.toString()
        DatabaseHelper.getInstance(this).updateRole(role)
        updateView()
        Toast.makeText(this, "Role updated", Toast.LENGTH_SHORT).show()
    }

    private fun updateView() {
        roleIdTextView.text = getString(R.string.id, role.id)
        roleNameEditText.text = role.name
        roleDescriptionEditText.text = role.description
    }
}
