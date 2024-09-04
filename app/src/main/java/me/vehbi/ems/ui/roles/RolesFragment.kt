package me.vehbi.ems.ui.roles

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import me.vehbi.ems.activity.EmployeeViewActivity
import me.vehbi.ems.activity.RoleViewActivity
import me.vehbi.ems.databinding.FragmentRolesBinding
import me.vehbi.ems.ems.Employee
import me.vehbi.ems.ems.Role
import me.vehbi.ems.factory.ViewModelFactory

class RolesFragment : Fragment() {

    private var _binding: FragmentRolesBinding? = null

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val dashboardViewModel = (ViewModelFactory { RolesViewModel(requireActivity()) }).create(
            RolesViewModel::class.java)

//        val dashboardViewModel =
//            ViewModelProvider(this).get(DashboardViewModel::class.java)

        _binding = FragmentRolesBinding.inflate(inflater, container, false)
        val root: View = binding.root

        val rolesList: ListView = binding.rolesList
        dashboardViewModel.roleList.observe(viewLifecycleOwner) {
            rolesList.adapter = ArrayAdapter(requireContext(), android.R.layout.simple_list_item_1, it)
            println("Roles: $it")
        }

        rolesList.setOnItemClickListener { _, _, position, _ ->
            val role = rolesList.getItemAtPosition(position) as Role
            val intent = Intent(requireContext(), RoleViewActivity::class.java)
            intent.putExtra("roleId", role.id)
            startActivity(intent)
            requireActivity().finish()
        }

        return root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}