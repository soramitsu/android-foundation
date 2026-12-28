package jp.co.soramitsu.androidfoundation.format

import org.junit.Assert.assertEquals
import org.junit.Test
import java.math.BigDecimal

class AmountDivisionTest {
    @Test
    fun normalizedWholeNumbersKeepFractionalResults() {
        val first = BigDecimal("100").stripTrailingZeros()
        val second = BigDecimal("200").stripTrailingZeros()
        assertEquals(BigDecimal("0.500000000000000000"), first.divideBy(second))
        assertEquals(BigDecimal("-0.5000"), first.negate().divideBy(second, defaultScale = 4))
        assertEquals(BigDecimal("0.500"), first.safeDivide(BigDecimal("200.000")))
    }

    @Test
    fun explicitScaleStillUsesHalfEven() {
        assertEquals(BigDecimal.ZERO, BigDecimal("1E+2").divideBy(BigDecimal("2E+2"), scale = 0))
        assertEquals(BigDecimal("0.12"), BigDecimal.ONE.divideBy(BigDecimal("8"), scale = 2))
        assertEquals(BigDecimal("0.38"), BigDecimal("3").divideBy(BigDecimal("8"), scale = 2))
        assertEquals(BigDecimal.ZERO, BigDecimal.ONE.safeDivide(BigDecimal("0E+2")))
    }
}
