package com.wuxuanan.interviewstockboardxml.ui.feature.stockDetail

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation.findNavController
import com.wuxuanan.interviewstockboardxml.R
import com.wuxuanan.interviewstockboardxml.data.StockRepository
import com.wuxuanan.interviewstockboardxml.data.stockApiService
import com.wuxuanan.interviewstockboardxml.databinding.FragmentStockDetailBinding
import com.wuxuanan.interviewstockboardxml.ui.uiState.StockDetailUiState
import com.wuxuanan.interviewstockboardxml.utils.StockUtils
import com.wuxuanan.interviewstockboardxml.viewModels.StockDetailViewModel
import kotlinx.coroutines.launch

class StockDetailFragment : Fragment() {
    private var _binding: FragmentStockDetailBinding? = null
    private val binding
        get() = _binding
            ?: error("FragmentStockDetailBinding is only valid between onCreateView and onDestroyView")
    private var code: String? = null
    private var name: String? = null
    private val viewModel: StockDetailViewModel by viewModels {
        viewModelFactory {
            addInitializer(StockDetailViewModel::class) {
                StockDetailViewModel(StockRepository(stockApiService))
            }
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        val fragmentBinding = FragmentStockDetailBinding.inflate(inflater, container, false)
        _binding = fragmentBinding
        return fragmentBinding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        code = arguments?.getString("code")
        name = arguments?.getString("name")
        setUpTopBar(code ?: "", name ?: "")
        observerUiState()
        viewModel.getStockDetail(code ?: "")
    }

    private fun setUpTopBar(
        code: String,
        name: String,
    ) {
        binding.stockTopBarTitle.apply {
            isShowNavBack(true)
            setOnNavBackListener {
                findNavController().navigateUp()
            }
            setTitle(getString(R.string.str_stock_detail_top_title, code, name))
        }
    }

    private fun observerUiState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.uiState.collect { state ->
                render(state)
            }
        }
    }

    private fun render(state: StockDetailUiState){
        val stockDetail = state.stockDetail
        val priceChange = stockDetail?.priceChange
        val changePercent = stockDetail?.changePercent
        val priceColor = when {
            priceChange == null -> R.color.color_475569
            priceChange > 0 -> R.color.color_D92D20
            priceChange < 0 -> R.color.color_16803C
            else -> R.color.color_475569
        }
        val formattedPriceChange = when {
            priceChange == null -> getString(R.string.str_no_data)
            changePercent == null -> StockUtils.formatSignedPrice(priceChange)
            else -> getString(
                R.string.str_change_precent_display,
                StockUtils.formatSignedPrice(priceChange),
                StockUtils.formatSignedPrice(changePercent)
            )
        }

        binding.apply {
            tvClosingPrice.text = StockUtils.formatPrice(stockDetail?.closingPrice)
            tvClosingPrice.setTextColor(requireContext().getColor(priceColor))
            tvMonthlyAveragePrice.text = StockUtils.formatPrice(stockDetail?.monthlyAveragePrice)
            tvPriceChange.text = formattedPriceChange
            tvPriceChange.setTextColor(requireContext().getColor(priceColor))
            tvTradeVolume.text = stockDetail?.tradeVolume
                ?.let(StockUtils::formatInteger) ?: getString(R.string.str_no_data)
            tvTradeValue.text = stockDetail?.tradeValue
                ?.let(StockUtils::formatInteger) ?: getString(R.string.str_no_data)
            tvTransactionCount.text = stockDetail?.transactionCount
                ?.let(StockUtils::formatInteger) ?: getString(R.string.str_no_data)
            tvOpeningPrice.text = StockUtils.formatPrice(stockDetail?.openingPrice)
            tvHighestPrice.text = StockUtils.formatPrice(stockDetail?.highestPrice)
            tvLowestPrice.text = StockUtils.formatPrice(stockDetail?.lowestPrice)
            tvDividendYield.text = StockUtils.formatPrice(stockDetail?.dividendYield)
            tvPrRatio.text = StockUtils.formatPrice(stockDetail?.prRatio)
            tvPbRatio.text = StockUtils.formatPrice(stockDetail?.pbRatio)
            pbLoadingView.visibility = if (state.isLoading) View.VISIBLE else View.GONE
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
        code = null
        name = null
    }
}
