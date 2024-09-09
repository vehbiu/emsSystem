package me.vehbi.ems.ui.employees

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ListView
import androidx.fragment.app.Fragment
import me.vehbi.ems.R
import me.vehbi.ems.activity.EmployeeViewActivity
import me.vehbi.ems.databinding.FragmentEmployeesBinding
import me.vehbi.ems.ems.Employee
import me.vehbi.ems.ems.Role
import me.vehbi.ems.ui.dialog.AddEmployeeDialogFragment
import me.vehbi.ems.util.DatabaseHelper

class EmployeeFragment : Fragment(), AddEmployeeDialogFragment.AddEmployeeListener {

    private var _binding: FragmentEmployeesBinding? = null
    private val binding get() = _binding!!
    private lateinit var db: DatabaseHelper
    private lateinit var employeeAdapter: EmployeeAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentEmployeesBinding.inflate(inflater, container, false)
        val root: View = binding.root

        db = DatabaseHelper.getInstance(requireContext())
        val employeeList: ListView = binding.employeeList

        // Initialize the adapter with the current employee list
        updateEmployeeList()

        employeeList.setOnItemClickListener { _, _, position, _ ->
            val employee = employeeList.getItemAtPosition(position) as Employee
            val intent = Intent(requireContext(), EmployeeViewActivity::class.java)
            intent.putExtra("employeeId", employee.id)
            startActivity(intent)
            requireActivity().finish()
        }

        binding.addEmployeeButton.setOnClickListener {
            val dialog = AddEmployeeDialogFragment()
            dialog.setTargetFragment(this, 0)
            dialog.show(parentFragmentManager, "AddEmployeeDialog")
        }

        return root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    override fun onEmployeeAdded(name: String, role: Role, salary: Double) {
        println("on employee added")
        val newEmployee = Employee(id = -1, name = name, role = role.id, salary = salary)
        println("new employee $newEmployee")
        db.insertEmployee(newEmployee)

        // Refresh the employee list
        updateEmployeeList()
    }

    private fun updateEmployeeList() {
        val employees = db.getEmployees()
        employeeAdapter = EmployeeAdapter(requireContext(), employees)
        binding.employeeList.adapter = employeeAdapter
    }
}
