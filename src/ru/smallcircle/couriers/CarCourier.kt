package ru.smallcircle.couriers

class CarCourier(name: String) : ACourier(name) {
    override val speedKmH: Double
        get() = 40.0
    override val costPerKm: Double
        get() = 25.0

    private val minCost = 100.0

    override fun canCarryWeight(weight: Double) = true

    override fun calculateCost(distance: Double) =
        super.calculateCost(distance).coerceAtLeast(minCost)
}