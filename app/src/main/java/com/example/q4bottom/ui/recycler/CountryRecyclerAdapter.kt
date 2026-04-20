package com.example.q4bottom.ui.recycler

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.q4bottom.R
import com.example.q4bottom.data.Country

class CountryRecyclerAdapter(
    private val countries: List<Country>,
    private val onCountryClick: (Country) -> Unit
) : RecyclerView.Adapter<CountryRecyclerAdapter.CountryViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CountryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_country_recycler, parent, false)
        return CountryViewHolder(view, onCountryClick)
    }

    override fun onBindViewHolder(holder: CountryViewHolder, position: Int) {
        holder.bind(countries[position])
    }

    override fun getItemCount(): Int = countries.size

    class CountryViewHolder(
        itemView: View,
        private val onCountryClick: (Country) -> Unit
    ) : RecyclerView.ViewHolder(itemView) {

        private val flagTextView: TextView = itemView.findViewById(R.id.flagTextView)
        private val nameTextView: TextView = itemView.findViewById(R.id.nameTextView)
        private val capitalTextView: TextView = itemView.findViewById(R.id.capitalTextView)
        private val continentTextView: TextView = itemView.findViewById(R.id.continentTextView)

        fun bind(country: Country) {
            flagTextView.text = country.flagEmoji
            nameTextView.text = itemView.context.getString(R.string.country_name, country.name)
            capitalTextView.text =
                itemView.context.getString(R.string.country_capital, country.capital)
            continentTextView.text =
                itemView.context.getString(R.string.country_continent, country.continent)

            itemView.setOnClickListener { onCountryClick(country) }
        }
    }
}
