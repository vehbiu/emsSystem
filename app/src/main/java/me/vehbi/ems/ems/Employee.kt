package me.vehbi.ems.ems

class Employee(val id: Long = -1, val name: String, val salary: Double) {

    companion object {
        fun getByName(name: String): Employee {
            return Employee(0, name, 0.0);
        }
    }

    override fun toString(): String {
        return "$name (#$id)"
//        return "Employee(id=$id, name='$name', salary=$salary)"
    }


}