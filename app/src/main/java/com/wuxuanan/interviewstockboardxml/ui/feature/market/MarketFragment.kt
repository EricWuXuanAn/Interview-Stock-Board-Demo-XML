package com.wuxuanan.interviewstockboardxml.ui.feature.market

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.wuxuanan.interviewstockboardxml.R
import com.wuxuanan.interviewstockboardxml.data.StockRepository
import com.wuxuanan.interviewstockboardxml.data.stockApiService
import com.wuxuanan.interviewstockboardxml.databinding.FragmentMarketBinding
import com.wuxuanan.interviewstockboardxml.ui.adapter.MarketItemAdapter
import com.wuxuanan.interviewstockboardxml.ui.dialog.StockFilterBottomSheet
import com.wuxuanan.interviewstockboardxml.ui.uiState.MarketUiState
import com.wuxuanan.interviewstockboardxml.viewModels.MarketViewModel
import kotlinx.coroutines.launch

class MarketFragment : Fragment() {
    private var _binding: FragmentMarketBinding? = null
    private val binding
        get() = _binding
            ?: error("FragmentMarketBinding is only valid between onCreateView and onDestroyView")
    private lateinit var marketItemAdapter: MarketItemAdapter
    private var scrollToTopAfterSort = false
    private val viewModel: MarketViewModel by viewModels {
        viewModelFactory {
            addInitializer(MarketViewModel::class) {
                MarketViewModel(StockRepository(stockApiService))
            }
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        val fragmentBinding = FragmentMarketBinding.inflate(inflater, container, false)
        _binding = fragmentBinding
        return fragmentBinding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setUpTopBar()
        setUpRecycleView()
        observeUiState()
    }

    private fun setUpTopBar() {
        binding.marketTopBar.apply {
            setTitle(getString(R.string.market_top_bar_title))
            setSubtitle(getString(R.string.market_top_bar_subtitle))
            isShowNavBack(false)
            showRightActionButton(
                iconRes = R.drawable.ic_filter_sort,
                contentDescription = getString(R.string.str_filter_sort),
                listener = {
                    viewModel.showSortSheetVisibilityChange(true)
                }
            )
        }
    }

    private fun setUpRecycleView() {
        marketItemAdapter = MarketItemAdapter { code, name ->
            findNavController().navigate(
                resId = R.id.action_marketFragment_to_stockDetailFragment,
                args = Bundle().apply {
                    putString("code", code)
                    putString("name", name)
                }
            )
        }
        binding.rvStockList.layoutManager = LinearLayoutManager(requireContext())
        binding.rvStockList.adapter = marketItemAdapter
    }

    private fun observeUiState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    render(state)
                }
            }
        }
    }

    private fun render(state: MarketUiState) {
        marketItemAdapter.submitList(state.stockList) {
            if (scrollToTopAfterSort) {
                val recyclerView = _binding?.rvStockList ?: return@submitList
                (recyclerView.layoutManager as? LinearLayoutManager)
                    ?.scrollToPositionWithOffset(0, 0)
                scrollToTopAfterSort = false
            }
        }

        binding.pbLoadingView.visibility = if (state.isLoading) View.VISIBLE else View.GONE
        state.errorMessage?.let {
            Toast.makeText(this@MarketFragment.requireContext(), it, Toast.LENGTH_SHORT).show()
        }

        if (state.isSortSheetVisible &&
            !parentFragmentManager.isStateSaved &&
            parentFragmentManager.findFragmentByTag("StockFilterBottomSheet") == null
        ) {
            val filterBottomSheet = StockFilterBottomSheet(
                isDescending = state.isDescending,
                onConfirm = { sortBy, isDescending ->
                    scrollToTopAfterSort = true
                    viewModel.confirmSort(sortBy, isDescending)
                },
                sortBy = state.sortBy,
                onClosed = { viewModel.showSortSheetVisibilityChange(false) }
            )
            filterBottomSheet.showNow(parentFragmentManager, "StockFilterBottomSheet")
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}
