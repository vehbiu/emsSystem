package me.vehbi.ems.ui.roles

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import me.vehbi.ems.ems.Employee
import me.vehbi.ems.ems.Role
import me.vehbi.ems.util.DatabaseHelper

class RolesViewModel(context: Context) : ViewModel() {

    private val _roleList = MutableLiveData<ArrayList<Role>>().apply {
        value = DatabaseHelper.getInstance(context).getRoles();
    }

    val roleList: LiveData<ArrayList<Role>> = _roleList
}