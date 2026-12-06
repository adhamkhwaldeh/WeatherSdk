package com.sons.jawad.mainlibrary.activities

import android.graphics.drawable.ColorDrawable
import android.os.Build
import android.os.Bundle
import android.view.ViewGroup
import androidx.annotation.LayoutRes
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.databinding.DataBindingUtil
import androidx.databinding.ViewDataBinding
import com.sons.jawad.mainlibrary.R

/**
 * Base Activity supporting DataBinding for refactoring legacy activities.
 *
 * @param B the type of [ViewDataBinding] associated with the activity layout.
 * @param layoutResId the layout resource ID. Can be passed in constructor or overridden via [layoutId].
 */
abstract class BaseActivityLegacyRefactor<B : ViewDataBinding>(
    @get:LayoutRes private val layoutResId: Int = 0
) : BaseActivity() {

    lateinit var binding: B
        protected set

    @get:LayoutRes
    protected open val layoutId: Int
        get() = layoutResId

    override fun onBaseCreate(savedInstanceState: Bundle?) {
        val resId = layoutId
        require(resId != 0) {
            "Layout resource ID must be specified via constructor or overriding 'layoutId'"
        }
        binding = DataBindingUtil.setContentView(this, resId)
        binding.lifecycleOwner = this
        applySystemBarInsets()
        initView(savedInstanceState)
    }

    private fun applySystemBarInsets() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.VANILLA_ICE_CREAM) return

        val content = findViewById<ViewGroup>(android.R.id.content)
        val initialLeft = content.paddingLeft
        val initialTop = content.paddingTop
        val initialRight = content.paddingRight
        val initialBottom = content.paddingBottom
        val statusBarBackground = ColorDrawable(getColor(R.color.colorPrimaryDark))
        var statusBarHeight = 0

        // Paint behind the icons of Android's transparent status bar.
        content.overlay.add(statusBarBackground)
        WindowCompat.getInsetsController(window, content).isAppearanceLightStatusBars = false

        ViewCompat.setOnApplyWindowInsetsListener(content) { view, insets ->
            val safeArea = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            view.setPadding(
                initialLeft + safeArea.left,
                initialTop + safeArea.top,
                initialRight + safeArea.right,
                initialBottom + safeArea.bottom
            )

            statusBarHeight = insets.getInsets(WindowInsetsCompat.Type.statusBars()).top
            statusBarBackground.setBounds(0, 0, view.width, statusBarHeight)
            statusBarBackground.invalidateSelf()

            // Pass remaining insets, including the keyboard area, to child views.
            insets.inset(safeArea.left, safeArea.top, safeArea.right, safeArea.bottom)
        }

        content.addOnLayoutChangeListener { view, left, _, right, _, oldLeft, _, oldRight, _ ->
            if (right - left != oldRight - oldLeft) {
                statusBarBackground.setBounds(0, 0, view.width, statusBarHeight)
            }
        }
        content.requestApplyInsets()
    }

    /**
     * Called after [binding] has been initialized and set as content view.
     * Perform view setup, adapter bindings, and observer registrations here.
     *
     * @param savedInstanceState Saved instance bundle from [onCreate].
     */
    protected abstract fun initView(savedInstanceState: Bundle?)
}
