package com.wuxuanan.interviewstockboardxml.ui.component

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.LinearLayout
import com.wuxuanan.interviewstockboardxml.databinding.ViewBaseAppTopBarBinding

class BaseAppTopBarView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : LinearLayout(context, attrs, defStyleAttr) {
    private val binding = ViewBaseAppTopBarBinding.inflate(LayoutInflater.from(context), this, true)

    fun setTitle(title: String) {
        binding.tvTopBarTitle.text = title
    }

    fun setSubtitle(subtitle: CharSequence?) {
        binding.tvTopBarSubtitle.apply {
            text = subtitle ?: ""
            visibility = if (subtitle.isNullOrBlank()) GONE else VISIBLE
        }
    }

    fun isShowNavBack(show: Boolean) {
        binding.ibBackButton.visibility = if (show) VISIBLE else GONE
        binding.tvTopBarSubtitle.setPaddingRelative(
            dp(if (show) 52 else 16),
            binding.tvTopBarSubtitle.paddingTop,
            dp(16),
            dp(16)
        )
    }

    fun setOnNavBackListener(listener: OnClickListener) {
        binding.ibBackButton.setOnClickListener(listener)
    }

    fun showRightActionButton(
        iconRes: Int,
        contentDescription: String,
        listener: OnClickListener,
    ) {
        binding.ibRightActionButton.apply {
            setImageResource(iconRes)
            setContentDescription(contentDescription)
            setOnClickListener(listener)
            visibility = VISIBLE
        }
    }

    fun hideRightActionButton() {
        binding.ibRightActionButton.apply {
            visibility = GONE
            setOnClickListener(null)
        }
    }

    private fun dp(value: Int): Int =
        (value * resources.displayMetrics.density).toInt()

}
