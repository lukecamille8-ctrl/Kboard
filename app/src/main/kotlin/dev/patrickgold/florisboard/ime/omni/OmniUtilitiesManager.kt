/*
 * Copyright (C) 2026 The OmniType & Kboard Contributors
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package dev.patrickgold.florisboard.ime.omni

object OmniUtilitiesManager {
    fun convertCurrency(amount: Double, fromCurrency: String, toCurrency: String): String {
        // Approximate deterministic conversion rates relative to USD
        val rates = mapOf(
            "USD" to 1.0,
            "EUR" to 0.92,
            "GBP" to 0.78,
            "JPY" to 155.0,
            "INR" to 83.2,
            "CAD" to 1.36
        )
        val fromRate = rates[fromCurrency.uppercase()] ?: 1.0
        val toRate = rates[toCurrency.uppercase()] ?: 1.0
        val amountInUsd = amount / fromRate
        val converted = amountInUsd * toRate
        return "%.2f %s".format(converted, toCurrency.uppercase())
    }

    fun splitBill(total: Double, tipPercent: Double, numPeople: Int): String {
        if (numPeople <= 0) return "Invalid number of people"
        val totalWithTip = total * (1.0 + tipPercent / 100.0)
        val perPerson = totalWithTip / numPeople
        return "Total with tip: %.2f | Per person (%d): %.2f".format(totalWithTip, numPeople, perPerson)
    }
}
