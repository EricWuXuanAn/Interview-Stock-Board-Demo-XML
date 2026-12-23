package com.wuxuanan.interviewstockboardxml.ui.dialog

import android.os.Bundle
import android.content.DialogInterface
import android.content.res.Configuration
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.R
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.wuxuanan.interviewstockboardxml.databinding.DialogStockFilterBottomSheetBinding
import com.wuxuanan.interviewstockboardxml.ui.adapter.StockFilterBottomSheetAdapter
import com.wuxuanan.interviewstockboardxml.ui.uiState.MarketSortOption

class StockFilterBottomSheet(
    private val isDescending: Boolean,
    private val onConfirm: (MarketSortOption, Boolean) -> Unit,
    sortBy: MarketSortOption,
    private val onClosed: () -> Unit = {},
): BottomSheetDialogFragment() {
    private var _binding: DialogStockFilterBottomSheetBinding? = null
    private val binding
        get() = _binding
            ?: error("DialogStockFilterBottomSheetBinding is only valid between onCreateView and onDestroyView")
    private lateinit var stockFilterBottomSheetAdapter: StockFilterBottomSheetAdapter
    private var currentSortOption = sortBy

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        isCancelable = true
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val dialogBinding = DialogStockFilterBottomSheetBinding.inflate(inflater, container, false)
        _binding = dialogBinding
        return dialogBinding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initView()
    }

    override fun onStart() {
        super.onStart()

        // 這邊主要是要控制，彈窗的高度不要過高，並適應橫豎畫面的高度限制
        val bottomSheet = dialog?.findViewById<FrameLayout>(
            R.id.design_bottom_sheet
        ) ?: return
        val windowDecorView = dialog?.window?.decorView ?: return
        windowDecorView.post {
            val windowInsets = ViewCompat.getRootWindowInsets(windowDecorView)
                ?: ViewCompat.getRootWindowInsets(requireActivity().window.decorView)
            val systemInsets = windowInsets?.getInsets(
                WindowInsetsCompat.Type.systemBars() or
                    WindowInsetsCompat.Type.displayCutout()
            )
            val availableHeight = (
                windowDecorView.height - (systemInsets?.top ?: 0) - (systemInsets?.bottom ?: 0)
            ).coerceAtLeast(0)
            if (availableHeight == 0) return@post

            val isLandscape = resources.configuration.orientation == Configuration.ORIENTATION_LANDSCAPE
            val maxHeightRatio = when {
                isLandscape -> 0.92f
                availableHeight < (480 * resources.displayMetrics.density).toInt() -> 0.7f
                else -> 0.5f
            }
            val maxHeight = (availableHeight * maxHeightRatio).toInt()
            bottomSheet.layoutParams = bottomSheet.layoutParams.apply {
                height = maxHeight
            }

            val behavior = BottomSheetBehavior.from(bottomSheet)
            behavior.maxHeight = maxHeight
            if (isLandscape) {
                bottomSheet.post {
                    behavior.state = BottomSheetBehavior.STATE_EXPANDED
                }
            }
        }
    }

    override fun onDismiss(dialog: DialogInterface) {
        super.onDismiss(dialog)
        onClosed()
    }

    override fun onDestroyView() {
        binding.rvSheetOptions.adapter = null
        _binding = null
        super.onDestroyView()
    }

    private fun initView() {
        setUpRecycleView()

        binding.cbDescending.isChecked = isDescending
        binding.btnConfirmSort.setOnClickListener {
            onConfirm(currentSortOption, binding.cbDescending.isChecked)
            dismiss()
        }
    }

    private fun setUpRecycleView(){
        stockFilterBottomSheetAdapter = StockFilterBottomSheetAdapter(
            initialSelectedOption = currentSortOption,
            onOptionClick = { currentSortOption = it }
        )
        binding.rvSheetOptions.layoutManager = LinearLayoutManager(requireContext())
        binding.rvSheetOptions.adapter = stockFilterBottomSheetAdapter
        stockFilterBottomSheetAdapter.submitList(MarketSortOption.entries)
    }
}
