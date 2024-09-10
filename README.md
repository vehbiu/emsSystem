# EMS System
A small Android app for keeping track of employees and their roles, stored on the phone.

<p align="center"><img src="docs/demo.gif" alt="Adding an employee, browsing roles and generating a PDF report" width="300"></p>

## Screenshots
<table>
  <tr>
    <td align="center"><img src="docs/employees.png" alt="Employee list" width="220"><br>Employees</td>
    <td align="center"><img src="docs/add-employee.png" alt="Add employee dialog" width="220"><br>Add employee</td>
    <td align="center"><img src="docs/employee-details.png" alt="Employee details" width="220"><br>Employee details</td>
  </tr>
  <tr>
    <td align="center"><img src="docs/roles.png" alt="Role list" width="220"><br>Roles</td>
    <td align="center"><img src="docs/report.png" alt="Report screen" width="220"><br>Reports</td>
    <td></td>
  </tr>
</table>

The names in the screenshots are made-up sample data.

## Features
- Bottom navigation with Home, Employees, Roles and Reports tabs
- List of employees with their ID
- Add an employee with a name, role and yearly salary
- Open an employee to change their name and salary, or delete them
- List of roles; add a role with a name and description, edit it or delete it (it warns how many employees have that role)
- Make a PDF report with employees, roles or both, saved to `Documents/MyApp`
- Everything is saved in a local SQLite database; the first launch fills it with placeholder employees and roles

## Built with
- Kotlin
- Android SDK (Fragments, SQLite through `SQLiteOpenHelper`, `PdfDocument` and `MediaStore` for the report)
- AndroidX Navigation and View Binding
- Material Components

## Running it
Open the project in Android Studio and run it on an emulator or phone running Android 7.0 (API 24) or newer. It targets API 34.
