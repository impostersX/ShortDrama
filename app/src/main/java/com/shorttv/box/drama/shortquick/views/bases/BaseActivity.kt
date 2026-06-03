package com.shorttv.box.drama.shortquick.views.bases

import android.content.Context
import android.os.Build
import android.os.Bundle
import android.view.View
import androidx.activity.OnBackPressedCallback
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.databinding.DataBindingUtil
import androidx.databinding.ViewDataBinding
import com.shorttv.box.drama.shortquick.app.GlobalApp
import com.shorttv.box.drama.shortquick.notification.ServiceNotificationManager
import com.shorttv.box.drama.shortquick.utils.ConnectionLiveData
import com.shorttv.box.drama.shortquick.utils.LanguageUtils
import com.shorttv.box.drama.shortquick.utils.applyInsetsVerticalPadding
import com.shorttv.box.drama.shortquick.views.bases.ext.onCheckActivityIsFinished
import com.shorttv.box.drama.shortquick.views.dialogs.NoInternetDialog

abstract class BaseActivity<VB : ViewDataBinding> : AppCompatActivity() {
    lateinit var mBinding: VB
    var serviceNotificationManager: ServiceNotificationManager? = null
    private lateinit var connectionLiveData: ConnectionLiveData
    private lateinit var noInternetDialog: NoInternetDialog

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        LanguageUtils.setLocale(this)

        val layoutView = getLayoutActivity()
        if (!::mBinding.isInitialized) {
            mBinding = DataBindingUtil.setContentView(this, layoutView)
        }

        applyEdgeAndTransparentNav()
        mBinding.root.applyInsetsVerticalPadding()

        mBinding.lifecycleOwner = this
        serviceNotificationManager = (application as? GlobalApp)?.serviceNotificationManager
        initViews()
        onClickViews()
        initDialogInternet()
        observerData()
        val backCallback = object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                onBackPressedCallback()
            }
        }
        onBackPressedDispatcher.addCallback(this, backCallback)
    }

    fun applyEdgeAndTransparentNav() {
        enableEdgeToEdge()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            window.isNavigationBarContrastEnforced = false
        }
    }

    open fun onBackPressedCallback() {
        finish()
    }

    abstract fun getLayoutActivity(): Int

    open fun initViews() {}

    open fun onClickViews() {}

    open fun observerData() {}

    private fun initDialogInternet() {
        noInternetDialog = NoInternetDialog(this)
        connectionLiveData = ConnectionLiveData(this)
        connectionLiveData.observe(this) { hasConnection ->
            if (hasConnection) {
                if (!onCheckActivityIsFinished() && noInternetDialog.isShowing) {
                    noInternetDialog.dismiss()
                    recreate()
                }
            } else {
                noInternetDialog.show()
            }
        }
    }

    override fun onWindowFocusChanged(hasFocus: Boolean) {
        super.onWindowFocusChanged(hasFocus)
        hideNavigationBar()
    }

    private fun hideNavigationBar() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            WindowCompat.setDecorFitsSystemWindows(window, false)
            WindowInsetsControllerCompat(window, window.decorView).let { controller ->
                controller.hide(WindowInsetsCompat.Type.systemBars())
                controller.systemBarsBehavior =
                    WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
            }
        } else {
            hideSystemUIBelowR()
        }
    }

    override fun onResume() {
        super.onResume()
        connectionLiveData.updateConnection()
        serviceNotificationManager?.cancelAllNotification()
    }

    private fun hideSystemUIBelowR() {
        val decorView: View = window.decorView
        val uiOptions = decorView.systemUiVisibility
        var newUiOptions = uiOptions
        newUiOptions = newUiOptions or View.SYSTEM_UI_FLAG_LOW_PROFILE
        newUiOptions = newUiOptions or View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
        newUiOptions = newUiOptions or View.SYSTEM_UI_FLAG_IMMERSIVE
        newUiOptions = newUiOptions or View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
        decorView.systemUiVisibility = newUiOptions
    }

    override fun attachBaseContext(newBase: Context) {
        val localeUpdatedContext = LanguageUtils.setLocale(newBase)
        super.attachBaseContext(localeUpdatedContext)
    }

    fun logEvent(event: String, bundle: Bundle? = null) {
    }
}