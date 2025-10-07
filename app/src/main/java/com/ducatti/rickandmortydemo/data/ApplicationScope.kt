package com.ducatti.rickandmortydemo.data

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlin.coroutines.CoroutineContext

interface ApplicationScope : CoroutineScope

internal class DefaultApplicationScope(
    override val coroutineContext: CoroutineContext
) : ApplicationScope {
    constructor(dispatchers: Dispatchers) : this(
        coroutineContext = SupervisorJob() + dispatchers.default
    )
}
