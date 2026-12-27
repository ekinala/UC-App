package com.ekinala.ucapp

enum class LengthUnit(val metersPerUnit: Double, val symbol: String) {
    MILLIMETER(0.001, "mm"),
    CENTIMETER(0.01, "cm"),
    METER(1.0, "m"),
    KILOMETER(1_000.0, "km"),
    INCH(0.0254, "in"),
    FOOT(0.3048, "ft"),
    YARD(0.9144, "yd"),
    MILE(1_609.344, "mi")
}
class LengthConverter {
    fun kilometersToMeters(kilometers: Double): Double {
        return kilometers * 1_000
    }

    fun convert(value: Double, from: LengthUnit, to: LengthUnit): Double {
        return value * from.metersPerUnit / to.metersPerUnit
    }
}