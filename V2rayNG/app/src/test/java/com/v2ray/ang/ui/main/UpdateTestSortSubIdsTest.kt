package com.v2ray.ang.ui.main

import com.v2ray.ang.ui.mobile.main.currentSubscriptionId
import com.v2ray.ang.ui.mobile.main.updateTestSortSubIds
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class UpdateTestSortSubIdsTest {

    @Test
    fun selectedGroupRunsAlone() {
        assertEquals(
            listOf("sub-2"),
            updateTestSortSubIds("sub-2", listOf("", "sub-1", "sub-2"))
        )
    }

    @Test
    fun allGroupRunsEverySubscriptionInDisplayOrder() {
        assertEquals(
            listOf("default", "sub-1", "sub-2"),
            updateTestSortSubIds("", listOf("", "default", "sub-1", "sub-2"))
        )
    }

    @Test
    fun manualUpdateTargetsSelectedGroupAlone() {
        assertEquals("sub-2", currentSubscriptionId("sub-2", "sub-1"))
    }

    @Test
    fun manualUpdateInAllGroupTargetsSelectedServersSubscription() {
        assertEquals("sub-1", currentSubscriptionId("", "sub-1"))
    }

    @Test
    fun manualUpdateWithoutCurrentSubscriptionTargetsNothing() {
        assertEquals(null, currentSubscriptionId("", null))
        assertEquals(null, currentSubscriptionId("", ""))
    }

    @Test
    fun noGroupsMeansNothingToRun() {
        assertEquals(emptyList<String>(), updateTestSortSubIds("", emptyList()))
    }
}
