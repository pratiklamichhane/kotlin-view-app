package com.example.q4bottom.ui.list

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ListView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.q4bottom.R
import com.example.q4bottom.data.CountryRepository
import com.example.q4bottom.ui.CountryFormatter

class CountryListFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View = inflater.inflate(R.layout.fragment_list_view, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val countries = CountryRepository.countries
        val listView = view.findViewById<ListView>(R.id.countryListView)
        listView.adapter = CountryListAdapter(requireContext(), countries)
        listView.setOnItemClickListener { _, _, position, _ ->
            val country = countries[position]
            val message = getString(
                R.string.toast_list_details,
                country.name,
                country.capital,
                CountryFormatter.population(country.population)
            )
            Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
        }
    }
}
