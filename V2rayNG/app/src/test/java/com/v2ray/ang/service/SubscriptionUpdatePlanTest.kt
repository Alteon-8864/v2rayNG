package com.v2ray.ang.service

import com.v2ray.ang.dto.SubscriptionUpdateMessage
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class SubscriptionUpdatePlanTest {

    private fun buttonMessage() = SubscriptionUpdateMessage(
        key = 8,
        forcedUpdate = true,
        subIds = listOf("sub-1"),
        testAfterUpdate = true,
        sortAfterTest = true
    )

    @Test
    fun buttonRunsUpdateTestSortEvenWithEveryAutoSettingOff() {
        val plan = subscriptionUpdatePlan(
            message = buttonMessage(),
            canUpdate = true,
            prefUpdate = false,
            prefAutoTest = false,
            prefAutoRemoveInvalid = false,
            prefAutoSort = false
        )
        assertEquals(
            SubscriptionUpdatePlan(update = true, test = true, sort = true, removeInvalid = false),
            plan
        )
    }

    @Test
    fun buttonNeverRemovesInvalidServers() {
        val plan = subscriptionUpdatePlan(
            message = buttonMessage(),
            canUpdate = true,
            prefUpdate = true,
            prefAutoTest = true,
            prefAutoRemoveInvalid = true,
            prefAutoSort = true
        )
        assertEquals(false, plan.removeInvalid)
        assertEquals(true, plan.sort)
    }

    @Test
    fun buttonStillTestsAndSortsAGroupWithoutAnUpdatableSubscription() {
        val plan = subscriptionUpdatePlan(
            message = buttonMessage(),
            canUpdate = false,
            prefUpdate = false,
            prefAutoTest = false,
            prefAutoRemoveInvalid = false,
            prefAutoSort = false
        )
        assertEquals(
            SubscriptionUpdatePlan(update = false, test = true, sort = true, removeInvalid = false),
            plan
        )
    }

    @Test
    fun settingsDrivenCallerKeepsTheAutoBehaviour() {
        val plan = subscriptionUpdatePlan(
            message = SubscriptionUpdateMessage(key = 8, forcedUpdate = false, subIds = listOf("sub-1")),
            canUpdate = true,
            prefUpdate = true,
            prefAutoTest = true,
            prefAutoRemoveInvalid = true,
            prefAutoSort = true
        )
        assertEquals(
            SubscriptionUpdatePlan(update = true, test = true, sort = true, removeInvalid = true),
            plan
        )
    }

    @Test
    fun settingsDrivenCallerStillSkipsADisabledSubscription() {
        val plan = subscriptionUpdatePlan(
            message = SubscriptionUpdateMessage(key = 8, forcedUpdate = true, subIds = listOf("sub-1")),
            canUpdate = false,
            prefUpdate = true,
            prefAutoTest = true,
            prefAutoRemoveInvalid = true,
            prefAutoSort = true
        )
        assertEquals(
            SubscriptionUpdatePlan(update = false, test = false, sort = false, removeInvalid = false),
            plan
        )
    }

    @Test
    fun sortNeedsTheTestToHaveRun() {
        val plan = subscriptionUpdatePlan(
            message = SubscriptionUpdateMessage(
                key = 8,
                forcedUpdate = true,
                subIds = listOf("sub-1"),
                sortAfterTest = true
            ),
            canUpdate = true,
            prefUpdate = false,
            prefAutoTest = false,
            prefAutoRemoveInvalid = false,
            prefAutoSort = true
        )
        assertEquals(false, plan.test)
        assertEquals(false, plan.sort)
    }
}
