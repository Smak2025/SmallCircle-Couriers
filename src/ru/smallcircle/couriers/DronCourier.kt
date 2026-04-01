package ru.smallcircle.couriers

class DronCourier(name: String) : ACourier(name) {
    override val speedKmH: Double
        get() = 60.0
    override val costPerKm: Double
        get() = 50.0

    private val maxWeight = 3.0

    override fun canCarryWeight(weight: Double) = weight <= maxWeight
}