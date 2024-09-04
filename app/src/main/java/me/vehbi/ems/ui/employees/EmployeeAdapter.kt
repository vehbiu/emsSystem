package me.vehbi.ems.ui.employees

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView
import me.vehbi.ems.R
import me.vehbi.ems.ems.Employee

class EmployeeAdapter(
    context: Context,
    employees: List<Employee>
) : ArrayAdapter<Employee>(context, R.layout.list_item_employee, employees) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context).inflate(R.layout.list_item_employee, parent, false)
        val profilePicture: ImageView = view.findViewById(R.id.profilePicture)
        val employeeName: TextView = view.findViewById(R.id.employeeName)
        val employeeId: TextView = view.findViewById(R.id.employeeListItemId)

        val employee = getItem(position)
        employeeName.text = employee?.name
        employeeId.text = context.getString(R.string.id, employee?.id)
        // Set default profile picture
        profilePicture.setImageResource(R.drawable.default_profile_picture)

        return view
    }
}
