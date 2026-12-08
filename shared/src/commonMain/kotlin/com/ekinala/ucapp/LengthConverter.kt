package com.ekinala.ucapp

enum class LengthUnit(val metersPerUnit: Double, val symbol: String) {
    KILOMETER(1_000.0, "km"),
    METER(1.0, "m"),
    CENTIMETER(0.01, "cm")
}
class LengthConverter {
    fun kilometersToMeters(kilometers: Double): Double {
        return kilometers * 1_000
    }

    fun convert(value: Double, from: LengthUnit, to: LengthUnit): Double {
        return value * from.metersPerUnit / to.metersPerUnit
    }
}