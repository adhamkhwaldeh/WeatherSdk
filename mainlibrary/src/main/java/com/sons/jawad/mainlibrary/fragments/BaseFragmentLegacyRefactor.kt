package com.sons.jawad.mainlibrary.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.annotation.LayoutRes
import androidx.databinding.DataBindingUtil
import androidx.databinding.ViewDataBinding
import androidx.fragment.app.Fragment

/**
 * Base Fragment supporting DataBinding for refactoring legacy fragments.
 *
 * @param B the type of [ViewDataBinding] associated with the fragment layout.
 * @param layoutResId the layout resource ID. Can be passed in constructor or overridden via [layoutId].
 */
abstract class BaseFragmentLegacyRefactor<B : ViewDataBinding>(
    @get:LayoutRes private val layoutResId: Int = 0
) : Fragment() {

    private var _binding: B? = null
    val binding: B
        get() = _binding ?: throw IllegalStateException(
            "Cannot access binding before onCreateView() or after onDestroyView()"
        )

    @get:LayoutRes
    protected open val layoutId: Int
        get() = layoutResId

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val resId = layoutId
        require(resId != 0) {
            "Layout resource ID must be specified via constructor or overriding 'layoutId'"
        }
        _binding = DataBindingUtil.inflate(inflater, resId, container, false)
        _binding?.lifecycleOwner = viewLifecycleOwner
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initView(view, savedInstanceState)
    }

    /**
     * Called after [binding] has been initialized and view has been created.
     * Perform view setup, adapter bindings, and observer registrations here.
     *
     * @param view The View returned by [onCreateView].
     * @param savedInstanceState Saved instance bundle from [onCreateView].
     */
    protected abstract fun initView(view: View, savedInstanceState: Bundle?)

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
