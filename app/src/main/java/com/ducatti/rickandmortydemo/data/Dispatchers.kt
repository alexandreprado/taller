package com.ducatti.rickandmortydemo.data

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.MainCoroutineDispatcher
import kotlinx.coroutines.Dispatchers as CoroutinesDispatchers

interface Dispatchers {
    val applicationScope: ApplicationScope
    val default: CoroutineDispatcher
    val io: CoroutineDispatcher
    val main: CoroutineDispatcher
    val mainImmediate: CoroutineDispatcher
    val unconfined: CoroutineDispatcher

    class DefaultDispatchers : Dispatchers {
        override val applicationScope: ApplicationScope =
            DefaultApplicationScope(dispatchers = this)
        override val default: CoroutineDispatcher get() = CoroutinesDispatchers.Default
        override val io: CoroutineDispatcher get() = CoroutinesDispatchers.IO
        override val main: MainCoroutineDispatcher get() = CoroutinesDispatchers.Main
        override val mainImmediate: CoroutineDispatcher get() = CoroutinesDispatchers.Main.immediate
        override val unconfined: CoroutineDispatcher get() = CoroutinesDispatchers.Unconfined
    }

    companion object {
        internal val DispatchersInternal: Dispatchers = DefaultDispatchers()
    }
}
