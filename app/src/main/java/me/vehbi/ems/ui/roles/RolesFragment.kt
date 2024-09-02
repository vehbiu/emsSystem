package me.vehbi.ems.ui.roles

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.fragment.app.Fragment
import me.vehbi.ems.databinding.FragmentRolesBinding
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

        return root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}