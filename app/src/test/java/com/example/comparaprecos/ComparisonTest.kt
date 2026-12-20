package com.example.comparaprecos

import org.junit.Assert.assertEquals
import org.junit.Test

class ComparisonTest {
    private fun success(priceA: String, qtyA: String, priceB: String, qtyB: String, unit: UnitOption) =
        evaluateComparison(priceA, qtyA, unit, priceB, qtyB, unit) as EvaluationResult.Success

    @Test
    fun savingsPercentIsRelativeToTheMoreExpensiveProduct() {
        val result = success("8", "1", "10", "1", UnitOption.KG)
        assertEquals(Winner.PRODUCT_A, result.winner)
        assertEquals(20.0, result.savingsPercent!!, 1e-9)
    }

    @Test
    fun tieHasNoSavings() {
        assertEquals(null, success("5", "1", "10", "2", UnitOption.L).savingsPercent)
    }

    @Test
    fun extraDecimalsKeepTheShortUnitLabel() {
        val result = success("1,001", "1", "1,002", "1", UnitOption.L)
        assertEquals("R$ 1,001 / L", result.formattedCostA)
        assertEquals("R$ 1,002 / L", result.formattedCostB)
    }
}
