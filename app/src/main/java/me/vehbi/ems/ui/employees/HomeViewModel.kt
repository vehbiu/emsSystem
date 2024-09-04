package me.vehbi.ems.ui.employees

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import me.vehbi.ems.ems.Employee
import me.vehbi.ems.util.DatabaseHelper

class HomeViewModel(context: Context) : ViewModel() {
    private val _employeeList = MutableLiveData<ArrayList<Employee>>().apply {
        value = DatabaseHelper.getInstance(context).getEmployees();
    }

    val employeeList: LiveData<ArrayList<Employee>> = _employeeList
}