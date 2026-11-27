package com.github.iusmac.sevensim.test

import com.github.iusmac.sevensim.telephony.Subscriptions

/** Dummy subscriptions changed listener that will track the amount of times it was invoked. */
class DummySubscriptionsChangedListener : Subscriptions.OnSubscriptionsChangedListener {
    @JvmField
    var subscriptionChangedCount: Int = 0

    override fun onSubscriptionsChanged() {
        subscriptionChangedCount++;
    }
}
