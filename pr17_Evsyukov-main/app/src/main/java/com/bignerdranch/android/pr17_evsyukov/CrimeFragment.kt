package com.bignerdranch.android.pr17_evsyukov

import android.app.DatePickerDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.EditText
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.snackbar.Snackbar
import java.text.DateFormat
import java.util.Calendar

class CrimeFragment : Fragment() {
    private lateinit var crime: Crime
    private lateinit var titleField: EditText
    private lateinit var dateText: TextView
    private lateinit var solvedCheckBox: CheckBox
    private lateinit var fab: FloatingActionButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        crime = Crime()
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.activity_fragment_crime, container, false)

        titleField = view.findViewById(R.id.crime_title)
        dateText = view.findViewById(R.id.crime_date_text)
        solvedCheckBox = view.findViewById(R.id.crime_solved)
        fab = view.findViewById(R.id.crime_fab)

        updateDateDisplay()

        return view
    }

    private fun updateDateDisplay() {
        val dateFormat = DateFormat.getDateInstance(DateFormat.SHORT, resources.configuration.locale)
        dateText.text = "${getString(R.string.crime_date_label)} ${dateFormat.format(crime.date)}"
    }

    override fun onStart() {
        super.onStart()

        titleField.addTextChangedListener(object : android.text.TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                crime.title = s.toString()
            }
            override fun afterTextChanged(s: android.text.Editable?) {}
        })

        fab.setOnClickListener {
            showDatePickerDialog()
        }

        solvedCheckBox.setOnCheckedChangeListener { _, isChecked ->
            if (titleField.text.isNullOrBlank()) {
                Toast.makeText(requireContext(), "Сначала заполните заголовок преступления.", Toast.LENGTH_SHORT).show()
                solvedCheckBox.isChecked = false
            } else {
                crime.isSolved = isChecked
                val message = if (isChecked) "Преступление отмечено как раскрытое."
                else "Преступление отмечено как нераскрытое."
                Snackbar.make(requireView(), message, Snackbar.LENGTH_LONG)
                    .setAction("Отмена") {
                        solvedCheckBox.isChecked = !isChecked
                        crime.isSolved = !isChecked
                    }
                    .show()
            }
        }
    }

    private fun showDatePickerDialog() {
        val calendar = Calendar.getInstance()
        calendar.time = crime.date

        val datePickerDialog = DatePickerDialog(
            requireContext(),
            { _, year, month, dayOfMonth ->
                calendar.set(year, month, dayOfMonth)
                crime.date = calendar.time
                updateDateDisplay()
                Snackbar.make(requireView(), "Дата изменена", Snackbar.LENGTH_SHORT).show()
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        )
        datePickerDialog.show()
    }
}