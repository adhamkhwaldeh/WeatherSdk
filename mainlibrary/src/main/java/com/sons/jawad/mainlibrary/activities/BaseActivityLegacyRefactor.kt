package com.sons.jawad.mainlibrary.activities

import android.os.Bundle
import androidx.annotation.LayoutRes
import androidx.databinding.DataBindingUtil
import androidx.databinding.ViewDataBinding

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
        initView(savedInstanceState)
    }

    /**
     * Called after [binding] has been initialized and set as content view.
     * Perform view setup, adapter bindings, and observer registrations here.
     *
     * @param savedInstanceState Saved instance bundle from [onCreate].
     */
    protected abstract fun initView(savedInstanceState: Bundle?)
}
