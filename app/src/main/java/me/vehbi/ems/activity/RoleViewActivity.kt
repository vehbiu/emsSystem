package me.vehbi.ems.activity

import android.app.Dialog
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
import me.vehbi.ems.ems.Employee
import me.vehbi.ems.ems.Role
import me.vehbi.ems.util.DatabaseHelper


class RoleViewActivity : AppCompatActivity() {
    private lateinit var role: Role;

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_role_view);
        val roleId = intent.getLongExtra("roleId", -1)
        role = DatabaseHelper.getInstance(this).getRole(roleId)!!;

        onBackPressedDispatcher.addCallback(this) {
            val intent = Intent(this@RoleViewActivity, MainActivity::class.java)
            intent.putExtra("switchTo", "roles")
            startActivity(intent)
            finish();
        }

        findViewById<Button>(R.id.buttonSave).setOnClickListener(this::saveRole)
        findViewById<Button>(R.id.buttonDelete).setOnClickListener(this::deleteRole)
        updateView();
    }

    private fun deleteRole(view: View) {
        val count: UInt = DatabaseHelper.getInstance(this).countEmployees(role);
        AlertDialog.Builder(this)
            .setTitle("Delete Role")
            .setMessage("Are you sure you want to delete this role? This role is assigned to $count employees.")
            .setPositiveButton(android.R.string.ok) { _, _ ->
                DatabaseHelper.getInstance(this).deleteRole(role)
                val intent = Intent(this@RoleViewActivity, MainActivity::class.java)
                intent.putExtra("switchTo", "roles")
                startActivity(intent)
                finish();
            }
            .setNegativeButton(android.R.string.cancel, null)
            .setIcon(android.R.drawable.ic_dialog_alert)
            .show()
    }


    private fun saveRole(view: View) {
        role.name = findViewById<TextView>(R.id.editTextRoleName).text.toString()
        role.description = findViewById<TextView>(R.id.editTextRoleDescription).text.toString()
        DatabaseHelper.getInstance(this).updateRole(role)
        updateView();
        Toast.makeText(this, "Role updated", Toast.LENGTH_SHORT).show()
    }

    private fun updateView() {
        findViewById<TextView>(R.id.roleId).text = getString(R.string.id, role.id)
        findViewById<TextView>(R.id.editTextRoleName).text = role.name
        findViewById<TextView>(R.id.editTextRoleDescription).text = role.description
    }

}