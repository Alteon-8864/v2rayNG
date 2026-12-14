package com.v2ray.ang.ui.main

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
    fun noGroupsMeansNothingToRun() {
        assertEquals(emptyList<String>(), updateTestSortSubIds("", emptyList()))
    }
}
