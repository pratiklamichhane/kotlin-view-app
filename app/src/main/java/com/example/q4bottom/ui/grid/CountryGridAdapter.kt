package com.example.q4bottom.ui.grid

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView
import com.example.q4bottom.R
import com.example.q4bottom.data.Country

class CountryGridAdapter(
    context: Context,
    private val countries: List<Country>
) : BaseAdapter() {

    private val inflater = LayoutInflater.from(context)

    override fun getCount(): Int = countries.size

    override fun getItem(position: Int): Country = countries[position]

    override fun getItemId(position: Int): Long = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: inflater.inflate(R.layout.item_country_grid, parent, false)
        val country = getItem(position)

        view.findViewById<TextView>(R.id.flagTextView).text = country.flagEmoji
        view.findViewById<TextView>(R.id.nameTextView).text = country.name

        return view
    }
}
