package me.vehbi.ems.ui

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.fragment.app.Fragment
import me.vehbi.ems.activity.RoleViewActivity
import me.vehbi.ems.databinding.FragmentRolesBinding
import me.vehbi.ems.ems.Role
import me.vehbi.ems.dialog.AddRoleDialogFragment
import me.vehbi.ems.util.DatabaseHelper

class RolesFragment : Fragment(), AddRoleDialogFragment.AddRoleListener {

    private var _binding: FragmentRolesBinding? = null
    private val binding get() = _binding!!
    private lateinit var db: DatabaseHelper

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentRolesBinding.inflate(inflater, container, false)
        val root: View = binding.root

        db = DatabaseHelper.getInstance(requireContext())

        val rolesList: ListView = binding.rolesList
        updateRolesList()

        binding.addRoleFloatingActionButton.setOnClickListener {
            val dialog = AddRoleDialogFragment()
            dialog.setTargetFragment(this, 0)
            dialog.show(parentFragmentManager, "AddRoleDialog")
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

    private fun updateRolesList() {
        val roles = db.getRoles()
        binding.rolesList.adapter = ArrayAdapter(requireContext(), android.R.layout.simple_list_item_1, roles)
    }

    override fun onRoleAdded(name: String, description: String) {
        db.insertRole(name, description)
        updateRolesList()
    }
}
