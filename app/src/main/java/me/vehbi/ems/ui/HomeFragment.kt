package me.vehbi.ems.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView
import me.vehbi.ems.R


class HomeFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_home, container, false)

        // Set up button click listeners
        val employeesButton: View = view.findViewById(R.id.employeesButton)
        val rolesButton: View = view.findViewById(R.id.rolesButton)
        val generateReportButton: View = view.findViewById(R.id.generateReportButton)

        employeesButton.setOnClickListener {
            navigateToFragment(R.id.navigation_employees)
        }

        rolesButton.setOnClickListener {
            navigateToFragment(R.id.navigation_roles)
        }

        generateReportButton.setOnClickListener {
            navigateToFragment(R.id.navigation_reports)
        }

        return view
    }

    private fun navigateToFragment(id: Int) {
//        findNavController().navigate(id)
//        findNavController().navigate(id)
        val navView: BottomNavigationView = requireActivity().findViewById(R.id.nav_view)
        navView.selectedItemId = id
//        with transaction

//        val transaction: FragmentTransaction = requireActivity().supportFragmentManager.beginTransaction()
//        transaction.replace(R.id.nav_host_fragment_activity_main, EmployeeFragment())
//        transaction.setTransition(
//            FragmentTransaction.TRANSIT_FRAGMENT_FADE
//        )
//        transaction.addToBackStack(null)
//        transaction.commit()
    }
}
