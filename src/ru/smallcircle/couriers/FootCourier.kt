package ru.smallcircle.couriers

import kotlin.math.sqrt

class FootCourier(name: String) : ACourier(name) {

    override val speedKmH: Double
        get() = 5.0
    override val costPerKm: Double
        get() = 5.0

    val a: Double = -2.0

    private val maxWeight = 10.0

    override fun canCarryWeight(weight: Double) = weight <= maxWeight

    override fun calculateTime(distance: Double): Double {
        return speedKmH - sqrt(speedKmH * speedKmH - 2 * a * distance) / a
    }


}