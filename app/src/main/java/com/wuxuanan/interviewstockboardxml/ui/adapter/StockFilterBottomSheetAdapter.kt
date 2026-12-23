package com.wuxuanan.interviewstockboardxml.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat.getString
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.wuxuanan.interviewstockboardxml.R
import com.wuxuanan.interviewstockboardxml.databinding.ItemSheetOptionBinding
import com.wuxuanan.interviewstockboardxml.ui.uiState.MarketSortOption

class StockFilterBottomSheetAdapter(
    initialSelectedOption: MarketSortOption,
    private val onOptionClick: (MarketSortOption) -> Unit,
) :
    ListAdapter<MarketSortOption, StockFilterBottomSheetAdapter.StockOptionViewHolder>(diffCallback) {
    private var selectedOption = initialSelectedOption

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int,
    ): StockOptionViewHolder {
        return StockOptionViewHolder(
            binding = ItemSheetOptionBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )

    }

    override fun onBindViewHolder(
        holder: StockOptionViewHolder,
        position: Int,
    ) {
        val option = getItem(position)
        holder.bind(
            option = option,
            isSelected = option == selectedOption,
            onOptionClick = ::selectOption
        )
    }

    private fun selectOption(option: MarketSortOption) {
        val selectedPosition = currentList.indexOf(option)
        if (selectedPosition == -1) return

        if (selectedOption == option) {
            notifyItemChanged(selectedPosition)
            return
        }

        val previousPosition = currentList.indexOf(selectedOption)
        selectedOption = option

        if (previousPosition != -1) notifyItemChanged(previousPosition)
        notifyItemChanged(selectedPosition)
        onOptionClick(option)
    }

    companion object {
        val diffCallback = object : DiffUtil.ItemCallback<MarketSortOption>() {
            override fun areItemsTheSame(
                oldItem: MarketSortOption,
                newItem: MarketSortOption,
            ): Boolean {
                return oldItem == newItem
            }

            override fun areContentsTheSame(
                oldItem: MarketSortOption,
                newItem: MarketSortOption,
            ): Boolean {
                return oldItem == newItem
            }
        }
    }

    class StockOptionViewHolder(
        val binding: ItemSheetOptionBinding,
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(
            option: MarketSortOption,
            isSelected: Boolean,
            onOptionClick: (MarketSortOption) -> Unit,
        ) {
            val headingTex = when (option) {
                MarketSortOption.STOCK_CODE -> R.string.stock_option_stock_code
                MarketSortOption.CLOSING_PRICE -> R.string.stock_option_closing_price
                MarketSortOption.MONTHLY_AVERAGE_PRICE -> R.string.stock_option_monthly_average_price
                MarketSortOption.PRICE_CHANGE -> R.string.stock_option_change_price
                MarketSortOption.TRADE_VOLUME -> R.string.stock_option_traded_volumn
                MarketSortOption.TRADE_VALUE -> R.string.stock_option_traded_value
                MarketSortOption.TRANSACTION_COUNT -> R.string.stock_option_transaction_count
            }

            binding.apply {
                tvOptionTitle.text = getString(this.root.context, headingTex)
                rbOptionSelected.isChecked = isSelected
                optionItemRow.setOnClickListener { onOptionClick(option) }
                rbOptionSelected.setOnClickListener { onOptionClick(option) }
            }
        }
    }
}
