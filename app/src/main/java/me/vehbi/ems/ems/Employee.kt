package me.vehbi.ems.ems

import me.vehbi.ems.util.DatabaseHelper

class Employee(val id: Long = -1, var name: String, var salary: Double) {

        override fun toString(): String {
        return "$name (#$id)"
//        return "Employee(id=$id, name='$name', salary=$salary)"
    }


}