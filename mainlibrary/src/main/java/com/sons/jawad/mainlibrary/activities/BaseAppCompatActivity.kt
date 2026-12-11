package com.sons.jawad.mainlibrary.activities

import android.content.res.Configuration
import android.os.Bundle
import android.view.MenuInflater
import androidx.activity.OnBackPressedCallback
import androidx.annotation.LayoutRes
import androidx.appcompat.app.ActionBar
import androidx.appcompat.app.AppCompatCallback
import androidx.appcompat.app.AppCompatDelegate
import androidx.appcompat.view.ActionMode
import androidx.appcompat.widget.Toolbar
import androidx.databinding.ViewDataBinding

abstract class BaseAppCompatActivity<B : ViewDataBinding> @JvmOverloads constructor(
    @LayoutRes layoutResId: Int = 0
) : BaseActivityLegacyRefactor<B>(layoutResId), AppCompatCallback {

    val delegate: AppCompatDelegate by lazy {
        AppCompatDelegate.create(this, this)
    }

    val supportActionBar: ActionBar?
        get() = delegate.supportActionBar

    fun setSupportActionBar(toolbar: Toolbar?) {
        delegate.setSupportActionBar(toolbar)
    }

    override fun getMenuInflater(): MenuInflater {
        return delegate.menuInflater
    }

    override fun invalidateOptionsMenu() {
        delegate.invalidateOptionsMenu()
    }

    override fun onBaseCreate(savedInstanceState: Bundle?) {
        if (layoutId != 0) {
            super.onBaseCreate(savedInstanceState)
        } else {
            initView(savedInstanceState)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        delegate.onCreate(savedInstanceState)
        super.onCreate(savedInstanceState)
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                finish()
            }
        })
    }

    override fun onPostCreate(savedInstanceState: Bundle?) {
        super.onPostCreate(savedInstanceState)
        delegate.onPostCreate(savedInstanceState)
    }

    override fun onPostResume() {
        super.onPostResume()
        delegate.onPostResume()
    }

    override fun onStop() {
        super.onStop()
        delegate.onStop()
    }

    override fun onDestroy() {
        super.onDestroy()
        delegate.onDestroy()
    }

    override fun setTitle(title: CharSequence?) {
        super.setTitle(title)
        delegate.setTitle(title)
    }

    override fun setTitle(titleId: Int) {
        super.setTitle(titleId)
        delegate.setTitle(getString(titleId))
    }

    override fun onConfigurationChanged(newConfig: Configuration) {
        super.onConfigurationChanged(newConfig)
        delegate.onConfigurationChanged(newConfig)
    }

    override fun onSupportActionModeStarted(mode: ActionMode?) {}
    override fun onSupportActionModeFinished(mode: ActionMode?) {}
    override fun onWindowStartingSupportActionMode(callback: ActionMode.Callback?): ActionMode? =
        null
}
