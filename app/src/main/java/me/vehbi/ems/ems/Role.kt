package me.vehbi.ems.ems

class Role(val id: Long = -1, var name: String, var description: String) {

    override fun toString(): String {
        return "$name (#$id)"
    }

}