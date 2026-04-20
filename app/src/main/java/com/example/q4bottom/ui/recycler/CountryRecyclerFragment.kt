package com.example.q4bottom.ui.recycler

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.q4bottom.R
import com.example.q4bottom.data.CountryRepository

class CountryRecyclerFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View = inflater.inflate(R.layout.fragment_recycler_view, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val countries = CountryRepository.countries
        val recyclerView = view.findViewById<RecyclerView>(R.id.countryRecyclerView)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.setHasFixedSize(true)
        recyclerView.adapter = CountryRecyclerAdapter(countries) { country ->
            val message = getString(
                R.string.toast_recycler_details,
                country.name,
                country.capital,
                country.continent
            )
            Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
        }
    }
}
