package com.sons.jawad.mainlibrary.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.annotation.LayoutRes
import androidx.databinding.DataBindingUtil
import androidx.databinding.ViewDataBinding
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

/**
 * Base BottomSheetDialogFragment supporting DataBinding for refactoring legacy fragments.
 *
 * @param B the type of [ViewDataBinding] associated with the fragment layout.
 * @param layoutResId the layout resource ID.
 */
abstract class BaseBottomSheetLegacyRefactor<B : ViewDataBinding>(
    @get:LayoutRes private val layoutResId: Int
) : BottomSheetDialogFragment() {

    private var _binding: B? = null
    val binding: B
        get() = _binding ?: throw IllegalStateException(
            "Cannot access binding before onCreateView() or after onDestroyView()"
        )

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = DataBindingUtil.inflate(inflater, layoutResId, container, false)
        _binding?.lifecycleOwner = viewLifecycleOwner
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initView(view, savedInstanceState)
    }

    /**
     * Called after [binding] has been initialized and the view has been created.
     * Perform view setup and observer registrations here.
     *
     * @param view The View returned by [onCreateView].
     * @param savedInstanceState Saved instance bundle.
     */
    protected abstract fun initView(view: View, savedInstanceState: Bundle?)

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
