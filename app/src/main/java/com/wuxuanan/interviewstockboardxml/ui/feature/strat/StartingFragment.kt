package com.wuxuanan.interviewstockboardxml.ui.feature.strat

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.core.view.doOnLayout
import androidx.navigation.fragment.findNavController
import com.wuxuanan.interviewstockboardxml.R
import com.wuxuanan.interviewstockboardxml.databinding.FragmentStartBinding
import kotlin.math.roundToInt

class StartingFragment : Fragment() {
    private var _binding: FragmentStartBinding? = null
    private val binding get() = _binding ?: error("FragmentStartBinding is only valid between onCreateView and onDestroyView")

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val fragmentBinding = FragmentStartBinding.inflate(inflater, container, false)
        _binding = fragmentBinding
        return fragmentBinding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.root.doOnLayout { root ->
            val density = resources.displayMetrics.density
            val topSpacing = (root.height * 0.17f).roundToInt()
                .coerceIn((24 * density).roundToInt(), (144 * density).roundToInt())
            binding.topSpacing.layoutParams = binding.topSpacing.layoutParams.apply {
                height = topSpacing
            }
        }

        binding.enterMarketButton.setOnClickListener {
            findNavController().navigate(R.id.action_startingFragment_to_marketFragment)
        }
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }
}
