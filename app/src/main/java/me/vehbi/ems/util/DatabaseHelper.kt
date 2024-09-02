package me.vehbi.ems.util

import android.annotation.SuppressLint
import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.util.Log
import me.vehbi.ems.ems.Employee


class DatabaseHelper(ctx: Context) : SQLiteOpenHelper(ctx, "ems-db", null, 1) {

    object Constants {
        const val TABLE_EMPLOYEES = "employees"
        const val TABLE_EMPLOYEE_ID = "id"
        const val TABLE_EMPLOYEE_NAME = "name"
        const val TABLE_EMPLOYEE_SALARY = "salary"
    }

    companion object {
        private var instance: DatabaseHelper? = null;

        fun getInstance(ctx: Context): DatabaseHelper {
            if (instance == null) {
                instance = DatabaseHelper(ctx)
            }
            return instance!!
        }
    }

    override fun onCreate(db: SQLiteDatabase?) {
        db?.execSQL("CREATE TABLE IF NOT EXISTS ${Constants.TABLE_EMPLOYEES} (${Constants.TABLE_EMPLOYEE_ID} INTEGER PRIMARY KEY AUTOINCREMENT, ${Constants.TABLE_EMPLOYEE_NAME} TEXT, ${Constants.TABLE_EMPLOYEE_SALARY} REAL)")
        for (i in 1..10) {
            db?.execSQL("INSERT INTO ${Constants.TABLE_EMPLOYEES} (${Constants.TABLE_EMPLOYEE_NAME}, ${Constants.TABLE_EMPLOYEE_SALARY}) VALUES ('Employee $i', ${i * 1000.0})")
        }
//        db?.execSQL("INSERT INTO ${Constants.TABLE_EMPLOYEES} (${Constants.TABLE_EMPLOYEE_NAME}, ${Constants.TABLE_EMPLOYEE_SALARY}) VALUES ('Employee 1', 1000.0)")
        Log.i("DATABASE", "DATABASE CREATED")
    }

    fun insertEmployee(employee: Employee) {
        val db = writableDatabase
        val values = ContentValues()
        values.put(Constants.TABLE_EMPLOYEE_NAME, employee.name)
        values.put(Constants.TABLE_EMPLOYEE_SALARY, employee.salary)
        db.insert(Constants.TABLE_EMPLOYEES, null, values)
        db.close()
    }

    fun updateEmployee(employee: Employee) {
        val db = writableDatabase
        val values = ContentValues()
        values.put(Constants.TABLE_EMPLOYEE_NAME, employee.name)
        values.put(Constants.TABLE_EMPLOYEE_SALARY, employee.salary)
        db.update(Constants.TABLE_EMPLOYEES, values, "${Constants.TABLE_EMPLOYEE_ID} = ${employee.id}", null)
        db.close()
    }

    @SuppressLint("Range")
    fun getEmployee(id: Long): Employee? {
        val db = readableDatabase
        val cursor = db.rawQuery(
            "SELECT * FROM ${Constants.TABLE_EMPLOYEES} WHERE ${Constants.TABLE_EMPLOYEE_ID} = $id",
            null
        )
        var employee: Employee? = null
        if (cursor.moveToFirst()) {
            val name = cursor.getString(cursor.getColumnIndex(Constants.TABLE_EMPLOYEE_NAME))
            val salary = cursor.getDouble(cursor.getColumnIndex(Constants.TABLE_EMPLOYEE_SALARY))
            employee = Employee(id, name, salary)
        }
        cursor.close()
        db.close()
        return employee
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
                val salary =
                    cursor.getDouble(cursor.getColumnIndex(Constants.TABLE_EMPLOYEE_SALARY))
                employees.add(Employee(id, name, salary))
            } while (cursor.moveToNext())
        }
        cursor.close()
        db.close()
        return employees
    }

    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
        TODO("Not yet implemented")
    }

//    override fun onUpgrade(p0: SQLiteDatabase?, p1: Int, p2: Int) {
//        p0?.execSQL(DatabaseConstan.QUERY_UPGRADE)
//        Log.i("DATABASE", "DATABASE UPDATED")
//    }

}