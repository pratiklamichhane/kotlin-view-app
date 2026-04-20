package com.example.q4bottom.ui.list

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView
import com.example.q4bottom.R
import com.example.q4bottom.data.Country
import com.example.q4bottom.ui.CountryFormatter

class CountryListAdapter(
    context: Context,
    private val countries: List<Country>
) : BaseAdapter() {

    private val inflater = LayoutInflater.from(context)

    override fun getCount(): Int = countries.size

    override fun getItem(position: Int): Country = countries[position]

    override fun getItemId(position: Int): Long = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: inflater.inflate(R.layout.item_country_list, parent, false)
        val country = getItem(position)

        view.findViewById<TextView>(R.id.flagTextView).text = country.flagEmoji
        view.findViewById<TextView>(R.id.nameTextView).text =
            view.context.getString(R.string.country_name, country.name)
        view.findViewById<TextView>(R.id.capitalTextView).text =
            view.context.getString(R.string.country_capital, country.capital)
        view.findViewById<TextView>(R.id.populationTextView).text =
            view.context.getString(
                R.string.country_population,
                CountryFormatter.population(country.population)
            )

        return view
    }
}
