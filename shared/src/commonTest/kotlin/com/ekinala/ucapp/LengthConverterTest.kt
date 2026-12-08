package com.ekinala.ucapp

import kotlin.test.Test
import kotlin.test.assertEquals

class LengthConverterTest {
    @Test
    fun convertsTwoKilometersToMeters() {
        val result = LengthConverter().kilometersToMeters(2.0)
        assertEquals(2000.0, result)
    }
    @Test
    fun convertsCentimetersToMeters() {
        val result = LengthConverter().convert(
            250.0,
            LengthUnit.CENTIMETER,
            LengthUnit.METER
        )

        assertEquals(2.5, result)
    }
}