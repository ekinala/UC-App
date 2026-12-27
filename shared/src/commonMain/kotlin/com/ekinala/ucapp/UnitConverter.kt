package com.ekinala.ucapp

enum class ConversionCategory(val label: String) {
    LENGTH("Länge"),
    MASS("Masse"),
    TEMPERATURE("Temperatur"),
    SPEED("Geschwindigkeit"),
    AREA("Fläche"),
    VOLUME("Volumen"),
    DATA_SIZE("Datengröße"),
    NUMBER_BASE("Zahlensystem")
}

enum class ConversionUnit(
    val category: ConversionCategory,
    val symbol: String,
    val factorToBase: Double = 1.0,
    val radix: Int? = null
) {
    KILOMETER(LengthUnit.KILOMETER),
    METER(LengthUnit.METER),
    CENTIMETER(LengthUnit.CENTIMETER),
    MILLIMETER(LengthUnit.MILLIMETER),
    INCH(LengthUnit.INCH),
    FOOT(LengthUnit.FOOT),
    YARD(LengthUnit.YARD),
    MILE(LengthUnit.MILE),

    KILOGRAM(ConversionCategory.MASS, "kg"),
    GRAM(ConversionCategory.MASS, "g", 0.001),
    MILLIGRAM(ConversionCategory.MASS, "mg", 0.000001),
    TONNE(ConversionCategory.MASS, "t", 1_000.0),
    OUNCE(ConversionCategory.MASS, "oz", 0.028349523125),
    POUND(ConversionCategory.MASS, "lb", 0.45359237),

    CELSIUS(ConversionCategory.TEMPERATURE, "°C"),
    FAHRENHEIT(ConversionCategory.TEMPERATURE, "°F"),
    KELVIN(ConversionCategory.TEMPERATURE, "K"),

    KILOMETERS_PER_HOUR(ConversionCategory.SPEED, "km/h", 1.0 / 3.6),
    METERS_PER_SECOND(ConversionCategory.SPEED, "m/s"),
    MILES_PER_HOUR(ConversionCategory.SPEED, "mph", 0.44704),

    SQUARE_METER(ConversionCategory.AREA, "m²"),
    SQUARE_CENTIMETER(ConversionCategory.AREA, "cm²", 0.0001),
    SQUARE_KILOMETER(ConversionCategory.AREA, "km²", 1_000_000.0),
    HECTARE(ConversionCategory.AREA, "ha", 10_000.0),

    LITER(ConversionCategory.VOLUME, "l"),
    MILLILITER(ConversionCategory.VOLUME, "ml", 0.001),
    CUBIC_METER(ConversionCategory.VOLUME, "m³", 1_000.0),

    KILOBYTE(ConversionCategory.DATA_SIZE, "kB", 1_000.0),
    BYTE(ConversionCategory.DATA_SIZE, "B"),
    MEGABYTE(ConversionCategory.DATA_SIZE, "MB", 1_000_000.0),
    GIGABYTE(ConversionCategory.DATA_SIZE, "GB", 1_000_000_000.0),
    KIBIBYTE(ConversionCategory.DATA_SIZE, "KiB", 1_024.0),
    MEBIBYTE(ConversionCategory.DATA_SIZE, "MiB", 1_048_576.0),
    GIBIBYTE(ConversionCategory.DATA_SIZE, "GiB", 1_073_741_824.0),

    DECIMAL(ConversionCategory.NUMBER_BASE, "Dezimal", radix = 10),
    BINARY(ConversionCategory.NUMBER_BASE, "Binär", radix = 2),
    OCTAL(ConversionCategory.NUMBER_BASE, "Oktal", radix = 8),
    HEXADECIMAL(ConversionCategory.NUMBER_BASE, "Hexadezimal", radix = 16);

    constructor(lengthUnit: LengthUnit) : this(
        ConversionCategory.LENGTH,
        lengthUnit.symbol,
        lengthUnit.metersPerUnit
    )
}

class UnitConverter {
    fun convert(input: String, from: ConversionUnit, to: ConversionUnit): String? {
        if (from.category != to.category) return null

        val trimmedInput = input.trim()
        if (from.category == ConversionCategory.NUMBER_BASE) {
            val fromRadix = requireNotNull(from.radix)
            val toRadix = requireNotNull(to.radix)
            return trimmedInput.toLongOrNull(fromRadix)?.toString(toRadix)?.uppercase()
        }

        val value = trimmedInput.replace(',', '.').toDoubleOrNull() ?: return null
        if (!value.isFinite()) return null

        val result = if (from.category == ConversionCategory.TEMPERATURE) {
            convertTemperature(value, from, to) ?: return null
        } else {
            value * (from.factorToBase / to.factorToBase)
        }

        if (!result.isFinite()) return null
        return formatMeasurement(result)
    }

    private fun convertTemperature(
        value: Double,
        from: ConversionUnit,
        to: ConversionUnit
    ): Double? {
        val absoluteZero = when (from) {
            ConversionUnit.CELSIUS -> -273.15
            ConversionUnit.FAHRENHEIT -> -459.67
            ConversionUnit.KELVIN -> 0.0
            else -> return null
        }

        if (value < absoluteZero) return null
        if (from == to) return value

        val celsius = when {
            value == absoluteZero -> -273.15
            from == ConversionUnit.FAHRENHEIT -> (value - 32.0) * (5.0 / 9.0)
            from == ConversionUnit.KELVIN -> value - 273.15
            else -> value
        }

        return when (to) {
            ConversionUnit.FAHRENHEIT -> celsius * (9.0 / 5.0) + 32.0
            ConversionUnit.KELVIN -> (celsius + 273.15).coerceAtLeast(0.0)
            else -> celsius
        }
    }

    private fun formatMeasurement(value: Double): String {
        if (value == 0.0) return "0"
        return value.toString().removeSuffix(".0")
    }
}
