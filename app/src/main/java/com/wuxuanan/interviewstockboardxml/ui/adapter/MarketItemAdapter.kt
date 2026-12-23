package com.wuxuanan.interviewstockboardxml.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.wuxuanan.interviewstockboardxml.R
import com.wuxuanan.interviewstockboardxml.databinding.ItemStockInfoBinding
import com.wuxuanan.interviewstockboardxml.ui.uiState.StockUiState
import com.wuxuanan.interviewstockboardxml.utils.StockUtils

class MarketItemAdapter(
    private val onStockClick: (String, String) -> Unit,
) :
    ListAdapter<StockUiState, MarketItemAdapter.MarketItemViewHolder>(diffCallback) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int,
    ): MarketItemViewHolder {
        return MarketItemViewHolder(
            binding = ItemStockInfoBinding.inflate(
                LayoutInflater.from(
                    parent.context
                ), parent, false
            ), onStockClick
        )
    }

    override fun onBindViewHolder(
        holder: MarketItemViewHolder,
        position: Int,
    ) {
        holder.bindView(
            code = getItem(position).code,
            name = getItem(position).name,
            closingPrice = getItem(position).closingPrice,
            monthlyAveragePrice = getItem(position).monthlyAveragePrice,
            priceChange = getItem(position).priceChange,
            changePercent = getItem(position).changePercent,
            tradeVolume = getItem(position).tradeVolume,
            tradeValue = getItem(position).tradeValue,
            transactionCount = getItem(position).transactionCount,
            openingPrice = getItem(position).openingPrice,
            highestPrice = getItem(position).highestPrice,
            lowestPrice = getItem(position).lowestPrice,
        )
    }

    companion object {
        val diffCallback = object : DiffUtil.ItemCallback<StockUiState>() {
            override fun areItemsTheSame(
                oldItem: StockUiState,
                newItem: StockUiState,
            ): Boolean {
                return oldItem.code == newItem.code
            }

            override fun areContentsTheSame(
                oldItem: StockUiState,
                newItem: StockUiState,
            ): Boolean {
                return oldItem == newItem
            }
        }
    }

    class MarketItemViewHolder(
        val binding: ItemStockInfoBinding,
        val onStockClick: (String, String) -> Unit,
    ) :
        RecyclerView.ViewHolder(binding.root) {
        fun bindView(
            code: String,
            name: String,
            closingPrice: Double?,
            monthlyAveragePrice: Double?,
            priceChange: Double?,
            changePercent: Double?,
            tradeVolume: Long?,
            tradeValue: Long?,
            transactionCount: Long?,
            openingPrice: Double?,
            highestPrice: Double?,
            lowestPrice: Double?,
        ) {
            binding.apply {
                val context = root.context
                val priceColor = when {
                    priceChange == null -> R.color.color_475569
                    priceChange > 0 -> R.color.color_D92D20
                    priceChange < 0 -> R.color.color_16803C
                    else -> R.color.color_475569
                }
                val resolvedPriceColor = context.getColor(priceColor)

                val changeText = when {
                    priceChange == null -> context.getString(R.string.str_no_data)
                    changePercent == null -> StockUtils.formatSignedPrice(priceChange)
                    else -> context.getString(
                        R.string.str_change_precent_display,
                        StockUtils.formatSignedPrice(priceChange),
                        StockUtils.formatSignedPrice(changePercent)
                    )
                }

                tvStockCode.text = code
                stockName.text = name
                tvClosingPrice.text = StockUtils.formatPrice(closingPrice)
                tvClosingPrice.setTextColor(resolvedPriceColor)
                tvMonthlyAverage.text = StockUtils.formatPrice(monthlyAveragePrice)
                tvChange.text = changeText
                tvChange.setTextColor(resolvedPriceColor)
                tvTradeVolume.text = tradeVolume?.let(StockUtils::formatInteger)
                    ?: context.getString(R.string.str_no_data)
                tvTradeValue.text = tradeValue?.let(StockUtils::formatInteger)
                    ?: context.getString(R.string.str_no_data)
                tvTransactionCount.text = transactionCount?.let(StockUtils::formatInteger)
                    ?: context.getString(R.string.str_no_data)
                tvOpeningPrice.text = StockUtils.formatPrice(openingPrice)
                tvHighestPrice.text = StockUtils.formatPrice(highestPrice)
                tvLowestPrice.text = StockUtils.formatPrice(lowestPrice)
                mainCardView.setOnClickListener {
                    onStockClick(code, name)
                }
            }
        }
    }
}
