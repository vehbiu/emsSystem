package me.vehbi.ems.ui

import android.Manifest
import android.content.ContentValues
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.pdf.PdfDocument
import android.net.Uri
import android.os.Bundle
import android.os.Environment
import android.provider.MediaStore
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.CheckBox
import android.widget.Toast
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import me.vehbi.ems.R
import me.vehbi.ems.util.DatabaseHelper
import java.io.OutputStream

class GenerateReport : Fragment() {
    private var mCheckboxIncludeUsers: CheckBox? = null
    private var mCheckboxIncludeRoles: CheckBox? = null
    private var pdfUri: Uri? = null  // Add this property

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_generate_report, container, false)

        val generateButton: Button = view.findViewById(R.id.generate_button)
        generateButton.setOnClickListener {
            println("Clicked")
            // Directly try to generate PDF as WRITE_EXTERNAL_STORAGE is not needed
            generatePdf()
        }

        mCheckboxIncludeUsers = view.findViewById(R.id.checkbox_employees)
        mCheckboxIncludeRoles = view.findViewById(R.id.checkbox_roles)

        return view
    }

    private fun generatePdf() {
        val contentValues = ContentValues().apply {
            put(MediaStore.MediaColumns.DISPLAY_NAME, "report.pdf")
            put(MediaStore.MediaColumns.MIME_TYPE, "application/pdf")
            put(MediaStore.MediaColumns.RELATIVE_PATH, Environment.DIRECTORY_DOCUMENTS + "/MyApp")
        }

        pdfUri = requireContext().contentResolver.insert(MediaStore.Files.getContentUri("external"), contentValues)
        pdfUri?.let {
            requireContext().contentResolver.openOutputStream(it)?.use { outputStream ->
                createPdf(outputStream)
                openPdf()
            } ?: run {
                Toast.makeText(requireContext(), "Failed to create PDF", Toast.LENGTH_SHORT).show()
            }
        } ?: run {
            Toast.makeText(requireContext(), "Failed to get URI for PDF", Toast.LENGTH_SHORT).show()
        }
    }

    private fun createPdf(outputStream: OutputStream) {
        val document = PdfDocument()
        val pageInfo = PdfDocument.PageInfo.Builder(1080, 1920, 1).create()
        val page = document.startPage(pageInfo)

        val canvas = page.canvas
        val paint = android.graphics.Paint()
        paint.textSize = 50f
        paint.isAntiAlias = true

        var y = 100f

        val db: DatabaseHelper = DatabaseHelper.getInstance(requireContext())

        if (mCheckboxIncludeUsers?.isChecked == true) {
            canvas.drawText("Employees", 100f, y, paint)
            y += 50f
            for (employee in db.getEmployees()) {
                canvas.drawText("${employee.name} - ${employee.salary} - ${db.getRole(employee.role)!!.name}", 100f, y, paint)
                y += 50f
            }
        }

        if (mCheckboxIncludeRoles?.isChecked == true) {
            canvas.drawText("Roles", 100f, y, paint)
            y += 50f
            for (role in db.getRoles()) {
                canvas.drawText("${role.name} - ${role.description}", 100f, y, paint)
                y += 50f
            }
        }

        document.finishPage(page)
        document.writeTo(outputStream)
        document.close()
        Toast.makeText(requireContext(), "PDF generated successfully", Toast.LENGTH_SHORT).show()
    }

    private fun openPdf() {
        pdfUri?.let {
            val intent = Intent(Intent.ACTION_VIEW).apply {
                setDataAndType(it, "application/pdf")
                flags = Intent.FLAG_GRANT_READ_URI_PERMISSION
            }
            startActivity(Intent.createChooser(intent, "Open PDF with"))
        } ?: run {
            Toast.makeText(requireContext(), "Failed to open PDF", Toast.LENGTH_SHORT).show()
        }
    }
}

