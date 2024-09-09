package me.vehbi.ems.util

import android.annotation.SuppressLint
import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.util.Log
import me.vehbi.ems.ems.Employee
import me.vehbi.ems.ems.Role

class DatabaseHelper(ctx: Context) : SQLiteOpenHelper(ctx, "ems-db", null, 1) {

    object Constants {
        // Employees table constants
        const val TABLE_EMPLOYEES = "employees"
        const val TABLE_EMPLOYEE_ID = "id"
        const val TABLE_EMPLOYEE_NAME = "name"
        const val TABLE_EMPLOYEE_ROLE = "role"
        const val TABLE_EMPLOYEE_SALARY = "salary"

        // Roles table constants
        const val TABLE_ROLES = "roles"
        const val TABLE_ROLE_ID = "id"
        const val TABLE_ROLE_NAME = "name"
        const val TABLE_ROLE_DESCRIPTION = "description"
    }

    companion object {
        private var instance: DatabaseHelper? = null

        fun getInstance(ctx: Context): DatabaseHelper {
            if (instance == null) {
                instance = DatabaseHelper(ctx)
            }
            return instance!!
        }
    }

    override fun onCreate(db: SQLiteDatabase?) {
        db?.execSQL(
            """
            CREATE TABLE IF NOT EXISTS ${Constants.TABLE_ROLES} (
                ${Constants.TABLE_ROLE_ID} INTEGER PRIMARY KEY AUTOINCREMENT, 
                ${Constants.TABLE_ROLE_NAME} TEXT, 
                ${Constants.TABLE_ROLE_DESCRIPTION} TEXT
            )
        """
        )

        db?.execSQL(
            """
            CREATE TABLE IF NOT EXISTS ${Constants.TABLE_EMPLOYEES} (
                ${Constants.TABLE_EMPLOYEE_ID} INTEGER PRIMARY KEY AUTOINCREMENT, 
                ${Constants.TABLE_EMPLOYEE_ROLE} INTEGER,
                ${Constants.TABLE_EMPLOYEE_NAME} TEXT, 
                ${Constants.TABLE_EMPLOYEE_SALARY} REAL,
                FOREIGN KEY (${Constants.TABLE_EMPLOYEE_ROLE}) REFERENCES ${Constants.TABLE_ROLES} (${Constants.TABLE_ROLE_ID})
            )
        """
        )

        for (i in 1..5) {
            db?.execSQL(
                """
                INSERT INTO ${Constants.TABLE_ROLES} (${Constants.TABLE_ROLE_NAME}, ${Constants.TABLE_ROLE_DESCRIPTION}) 
                VALUES ('Role $i', 'Role $i description')
            """
            )
        }

        for (i in 1..10) {
            db?.execSQL(
                """
                INSERT INTO ${Constants.TABLE_EMPLOYEES} (${Constants.TABLE_EMPLOYEE_NAME}, ${Constants.TABLE_EMPLOYEE_SALARY}, ${Constants.TABLE_EMPLOYEE_ROLE}) 
                VALUES ('Employee $i', ${i * 1000.0}, ${i % 5 + 1})
            """
            )
        }



        Log.i("DATABASE", "DATABASE CREATED")
    }

    // Employee methods
    fun insertEmployee(employee: Employee) {
        println("Inserting employee rn")
        val db = writableDatabase
        val values = ContentValues().apply {
            put(Constants.TABLE_EMPLOYEE_NAME, employee.name)
            put(Constants.TABLE_EMPLOYEE_SALARY, employee.salary)
            put(Constants.TABLE_EMPLOYEE_ROLE, employee.role)
        }
        db.insert(Constants.TABLE_EMPLOYEES, null, values)
        println("Done inserting, closing")
        db.close()
        println("Closed Database")
    }

    fun countEmployees(role: Role): UInt {
        val db = readableDatabase
        val cursor = db.rawQuery(
            "SELECT COUNT(*) FROM ${Constants.TABLE_EMPLOYEES} WHERE ${Constants.TABLE_EMPLOYEE_ROLE} = ?",
            arrayOf(role.id.toString())
        )
        var count: UInt = 0u
        if (cursor.moveToFirst()) {
            count = cursor.getInt(0).toUInt()
        }
        cursor.close()
        db.close()
        return count
    }

    fun updateEmployee(employee: Employee) {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(Constants.TABLE_EMPLOYEE_NAME, employee.name)
            put(Constants.TABLE_EMPLOYEE_SALARY, employee.salary)
        }
        db.update(
            Constants.TABLE_EMPLOYEES,
            values,
            "${Constants.TABLE_EMPLOYEE_ID} = ?",
            arrayOf(employee.id.toString())
        )
        db.close()
    }

    @SuppressLint("Range")
    fun getEmployee(id: Long): Employee? {
        val db = readableDatabase
        val cursor = db.rawQuery(
            "SELECT * FROM ${Constants.TABLE_EMPLOYEES} WHERE ${Constants.TABLE_EMPLOYEE_ID} = ?",
            arrayOf(id.toString())
        )
        var employee: Employee? = null
        if (cursor.moveToFirst()) {
            val name = cursor.getString(cursor.getColumnIndex(Constants.TABLE_EMPLOYEE_NAME))
            val salary = cursor.getDouble(cursor.getColumnIndex(Constants.TABLE_EMPLOYEE_SALARY))
            val role = cursor.getLong(cursor.getColumnIndex(Constants.TABLE_EMPLOYEE_ROLE))
            employee = Employee(id, name, role, salary)
        }
        cursor.close()
        db.close()
        return employee
    }

    fun deleteEmployee(employee: Employee) {
        val db = writableDatabase
        db.delete(
            Constants.TABLE_EMPLOYEES,
            "${Constants.TABLE_EMPLOYEE_ID} = ?",
            arrayOf(employee.id.toString())
        )
        db.close()
    }

    @SuppressLint("Range")
    fun getEmployees(): ArrayList<Employee> {
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM ${Constants.TABLE_EMPLOYEES}", null)
        val employees = ArrayList<Employee>()
        if (cursor.moveToFirst()) {
            do {
                val id = cursor.getLong(cursor.getColumnIndex(Constants.TABLE_EMPLOYEE_ID))
                val name = cursor.getString(cursor.getColumnIndex(Constants.TABLE_EMPLOYEE_NAME))
                val role = cursor.getLong(cursor.getColumnIndex(Constants.TABLE_EMPLOYEE_ROLE))
                val salary =
                    cursor.getDouble(cursor.getColumnIndex(Constants.TABLE_EMPLOYEE_SALARY))
                employees.add(Employee(id, name, role, salary))
            } while (cursor.moveToNext())
        }
        cursor.close()
        db.close()
        return employees
    }

    // Role methods
    fun insertRole(name: String, description: String) {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(Constants.TABLE_ROLE_NAME, name)
            put(Constants.TABLE_ROLE_DESCRIPTION, description)
        }
        db.insert(Constants.TABLE_ROLES, null, values)
        db.close()
    }

    fun deleteRole(role: Role) {
        val db = writableDatabase
        db.delete(
            Constants.TABLE_ROLES,
            "${Constants.TABLE_ROLE_ID} = ?",
            arrayOf(role.id.toString())
        )
        db.close()
    }


    fun updateRole(role: Role) {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(Constants.TABLE_ROLE_NAME, role.name)
            put(Constants.TABLE_ROLE_DESCRIPTION, role.description)
        }
        db.update(
            Constants.TABLE_ROLES,
            values,
            "${Constants.TABLE_ROLE_ID} = ?",
            arrayOf(role.id.toString())
        )
        db.close()
    }

    @SuppressLint("Range")
    fun getRole(id: Long): Role? {
        val db = readableDatabase
        val cursor = db.rawQuery(
            "SELECT * FROM ${Constants.TABLE_ROLES} WHERE ${Constants.TABLE_ROLE_ID} = ?",
            arrayOf(id.toString())
        )
        var role: Role? = null
        if (cursor.moveToFirst()) {
            val name = cursor.getString(cursor.getColumnIndex(Constants.TABLE_ROLE_NAME))
            val description =
                cursor.getString(cursor.getColumnIndex(Constants.TABLE_ROLE_DESCRIPTION))
            role = Role(id, name, description)
        }
        cursor.close()
        db.close()
        return role
    }

    @SuppressLint("Range")
    fun getRoles(): ArrayList<Role> {
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM ${Constants.TABLE_ROLES}", null)
        val roles = ArrayList<Role>()
        if (cursor.moveToFirst()) {
            do {
                val id = cursor.getLong(cursor.getColumnIndex(Constants.TABLE_ROLE_ID))
                val name = cursor.getString(cursor.getColumnIndex(Constants.TABLE_ROLE_NAME))
                val description =
                    cursor.getString(cursor.getColumnIndex(Constants.TABLE_ROLE_DESCRIPTION))
                roles.add(Role(id, name, description))
            } while (cursor.moveToNext())
        }
        cursor.close()
        db.close()
        return roles
    }

    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
        // Handle database schema upgrades here
    }
}
