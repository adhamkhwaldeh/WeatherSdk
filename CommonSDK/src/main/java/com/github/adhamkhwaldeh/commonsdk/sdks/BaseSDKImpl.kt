package com.github.adhamkhwaldeh.commonsdk.sdks

import android.content.Context
import com.github.adhamkhwaldeh.commonsdk.BaseSDKOptionBuilder
import com.github.adhamkhwaldeh.commonsdk.listeners.callbacks.CallbackListener
import com.github.adhamkhwaldeh.commonsdk.listeners.configs.ManagerConfigInterface
import com.github.adhamkhwaldeh.commonsdk.listeners.errors.ErrorListener
import com.github.adhamkhwaldeh.commonsdk.logging.Logger
import com.github.adhamkhwaldeh.commonsdk.logging.LoggerProxy
import com.github.adhamkhwaldeh.commonsdk.managers.BaseManager
import com.github.adhamkhwaldeh.commonsdk.models.ManagerKey
import com.github.adhamkhwaldeh.commonsdk.options.BaseSDKOptions
import java.util.WeakHashMap

/**
 * Base s d k
 *
 * @param TSdkStatus
 * @param TConfig
 * @property context
 * @property sdkConfig
 * @constructor Create empty Base s d k
 * @param TError
 * @property callbackSdk the callback sdk
 * @property errorSdk the error sdk
 * @property configSDK the config sdk
 * @param sdkConfig the sdk config
 */
abstract class BaseSDKImpl<
    TSdkStatus : CallbackListener,
    TError : ErrorListener,
    TConfig : BaseSDKOptions,
>(
    val context: Context,
    sdkConfig: TConfig,
    private val callbackSdk: BaseStatusSDK<TSdkStatus> = BaseStatusSDKImpl(),
    private val errorSdk: BaseGlobalErrorSDK<TError> = BaseGlobalErrorSDKImpl(),
    private val configSDK: BaseConfigSDK<TConfig> = BaseConfigSDKImpl(sdkConfig),
) : BaseSDK<TSdkStatus, TError, TConfig>,
    BaseStatusSDK<TSdkStatus> by callbackSdk,
    BaseGlobalErrorSDK<TError> by errorSdk,
    BaseConfigSDK<TConfig> by configSDK {
    protected val logger: LoggerProxy
        get() {
            return (configSDK as BaseConfigSDKImpl<TConfig>).logger
        }

    protected val sdkConfig: TConfig
        get() {
            return (configSDK as BaseConfigSDKImpl<TConfig>).sdkConfig
        }

    protected val behaviorManagers:
        WeakHashMap<ManagerKey, BaseManager<out CallbackListener, out ErrorListener, out ManagerConfigInterface>>
        get() {
            return (configSDK as BaseConfigSDKImpl<TConfig>).behaviorManagers
        }

    /**
     * Returns the registered manager for [key], creating and configuring it if needed.
     * Keep a strong reference to [key] for as long as the manager should remain registered.
     *
     * @param T
     * @param key
     * @param create
     * @receiver
     * @return the t
     */
    inline fun <reified T : BaseManager<out CallbackListener, out ErrorListener, out ManagerConfigInterface>> getOrCreateManager(
        key: ManagerKey,
        noinline create: () -> T,
    ): T = getOrCreateRegisteredManager(key, create) as T

    /**
     * Returns the or create registered manager
     *
     * @param key
     * @param create
     * @receiver
     * @return the base manager
     */
    @PublishedApi
    internal fun getOrCreateRegisteredManager(
        key: ManagerKey,
        create: () -> BaseManager<out CallbackListener, out ErrorListener, out ManagerConfigInterface>,
    ): BaseManager<out CallbackListener, out ErrorListener, out ManagerConfigInterface> =
        synchronized(behaviorManagers) {
            behaviorManagers.getOrPut(key) {
                create().also { newManager ->
                    if (newManager.canOverride()) newManager.updateDefaultConfig(sdkConfig)
                }
            }
        }

    /**
     * Generic Builder for the SDK.
     *
     * @param T The concrete builder type for chaining.
     * @param TSdkStatus The type of SDK status listener.
     * @param TConfig The type of SDK options.
     * @param C The type of SDK being built.
     * @property context The application context.
     * @param TError
     * @constructor Creates a new Builder
     */
    abstract class Builder<
        T : Builder<T, TSdkStatus, TError, TConfig, C>,
        TSdkStatus : CallbackListener,
        TError : ErrorListener,
        TConfig : BaseSDKOptions,
        C : BaseSDK<TSdkStatus, TError, TConfig>,
    >(
        protected val context: Context,
    ) : BaseSDKOptionBuilder<T, TSdkStatus, TError, TConfig, C> {
        protected var sdkConfig: TConfig? = null
        protected val customLoggers = mutableListOf<Logger>()

        @Suppress("UNCHECKED_CAST")
        override fun setupOptions(options: TConfig): T {
            this.sdkConfig = options
            return this as T
        }

        /**
         * Adds the logger
         *
         * @param logger
         * @return the t
         */
        @Suppress("UNCHECKED_CAST")
        fun addLogger(logger: Logger): T {
            customLoggers.add(logger)
            return this as T
        }
    }
}
