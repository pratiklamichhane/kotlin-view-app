package com.example.q4bottom.ui.grid

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.GridView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.q4bottom.R
import com.example.q4bottom.data.CountryRepository

class CountryGridFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View = inflater.inflate(R.layout.fragment_grid_view, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val countries = CountryRepository.countries
        val gridView = view.findViewById<GridView>(R.id.countryGridView)
        gridView.adapter = CountryGridAdapter(requireContext(), countries)
        gridView.setOnItemClickListener { _, _, position, _ ->
            val country = countries[position]
            val message = getString(
                R.string.toast_grid_details,
                country.flagEmoji,
                country.name,
                country.capital
            )
            Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
        }
    }
}
