package ru.smallcircle.couriers

abstract class ACourier(val name: String) {
    abstract val speedKmH: Double
    abstract val costPerKm: Double

    open fun calculateTime(distance: Double) = distance / speedKmH

    open fun calculateCost(distance: Double) = distance * costPerKm

    abstract fun canCarryWeight(weight: Double): Boolean

    override fun toString(): String = "Курьер: $name"
}