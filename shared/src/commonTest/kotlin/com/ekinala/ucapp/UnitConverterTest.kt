package com.ekinala.ucapp

import com.ekinala.ucapp.ConversionUnit.*
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull

class UnitConverterTest {
    private val converter = UnitConverter()

    @Test
    fun convertsPhysicalUnits() {
        assertMeasurement(1_609.344, "1", MILE, METER)
        assertMeasurement(2.54, "1", INCH, CENTIMETER)
        assertMeasurement(1_500.0, "1,5", KILOGRAM, GRAM)
        assertMeasurement(0.45359237, "1", POUND, KILOGRAM)
        assertMeasurement(10.0, "36", KILOMETERS_PER_HOUR, METERS_PER_SECOND)
        assertMeasurement(10_000.0, "1", SQUARE_METER, SQUARE_CENTIMETER)
        assertMeasurement(10_000.0, "1", HECTARE, SQUARE_METER)
        assertMeasurement(1_000.0, "1", CUBIC_METER, LITER)
    }

    @Test
    fun convertsTemperaturesWithOffsets() {
        assertMeasurement(0.0, "32", FAHRENHEIT, CELSIUS)
        assertMeasurement(212.0, "100", CELSIUS, FAHRENHEIT)
        assertMeasurement(-273.15, "0", KELVIN, CELSIUS)
        assertMeasurement(0.0, "-459.67", FAHRENHEIT, KELVIN)
        assertNull(converter.convert("-1", KELVIN, CELSIUS))
        assertNull(converter.convert("-460", FAHRENHEIT, FAHRENHEIT))
    }

    @Test
    fun distinguishesDecimalAndBinaryDataSizes() {
        assertMeasurement(1_000.0, "1", KILOBYTE, BYTE)
        assertMeasurement(1_024.0, "1", KIBIBYTE, BYTE)
        assertMeasurement(1_024.0, "1", GIBIBYTE, MEBIBYTE)
    }

    @Test
    fun convertsNumberBasesAndRejectsInvalidIntegers() {
        assertEquals("A", converter.convert("1010", BINARY, HEXADECIMAL))
        assertEquals("377", converter.convert("ff", HEXADECIMAL, OCTAL))
        assertEquals("-10", converter.convert("-1010", BINARY, DECIMAL))
        assertNull(converter.convert("102", BINARY, DECIMAL))
        assertNull(converter.convert("9223372036854775808", DECIMAL, HEXADECIMAL))
    }

    @Test
    fun rejectsInvalidMeasurementsAndMixedCategories() {
        assertNull(converter.convert("abc", METER, CENTIMETER))
        assertNull(converter.convert("NaN", METER, CENTIMETER))
        assertNull(converter.convert("1e308", KILOMETER, MILLIMETER))
        assertNull(converter.convert("1", METER, GRAM))
    }

    private fun assertMeasurement(expected: Double, input: String, from: ConversionUnit, to: ConversionUnit) {
        val actual = assertNotNull(converter.convert(input, from, to)).toDouble()
        assertEquals(expected, actual, absoluteTolerance = 1e-8)
    }
}
