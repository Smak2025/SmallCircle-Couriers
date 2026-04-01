package ru.smallcircle.couriers

class BikeCourier(name: String) : ACourier(name) {
    override val speedKmH: Double
        get() = 15.0
    override val costPerKm: Double
        get() = 10.0

    private val maxWeight = 10.0

    override fun canCarryWeight(weight: Double) = weight <= maxWeight

    override fun calculateTime(distance: Double): Double {
        return super.calculateTime(distance) + if (distance > 5.0) 1.0 / 6.0 else 0.0
    }
}