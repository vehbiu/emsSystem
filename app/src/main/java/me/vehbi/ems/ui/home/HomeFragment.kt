package me.vehbi.ems.ui.home

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import me.vehbi.ems.activity.EmployeeViewActivity
import me.vehbi.ems.databinding.FragmentHomeBinding
import me.vehbi.ems.ems.Employee
import me.vehbi.ems.factory.ViewModelFactory

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
//        val homeViewModel =
//            ViewModelProvider(this, HomeViewModelFactory(requireContext()))[HomeViewModel::class.java]

        val homeViewModel = (ViewModelFactory { HomeViewModel(requireContext()) }).create(HomeViewModel::class.java)

        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        val root: View = binding.root

        val employeeList: ListView = binding.employeeList
        homeViewModel.employeeList.observe(viewLifecycleOwner) {
            employeeList.adapter = EmployeeAdapter(requireContext(), it)
        }

        employeeList.setOnItemClickListener { _, _, position, _ ->
            val employee = employeeList.getItemAtPosition(position) as Employee
            val intent = Intent(requireContext(), EmployeeViewActivity::class.java)
            intent.putExtra("employeeId", employee.id)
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
