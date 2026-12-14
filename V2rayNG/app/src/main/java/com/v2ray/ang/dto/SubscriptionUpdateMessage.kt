package com.v2ray.ang.dto

import java.io.Serializable

data class SubscriptionUpdateMessage(
    val key: Int,
    val forcedUpdate: Boolean,
    val subIds: List<String> = listOf(),
    // One-shot request from the update-test-sort button: run the real-delay
    // test and the sort for this batch regardless of the auto-test and
    // auto-sort settings. Defaults keep every existing caller unchanged.
    val testAfterUpdate: Boolean = false,
    val sortAfterTest: Boolean = false
) : Serializable
