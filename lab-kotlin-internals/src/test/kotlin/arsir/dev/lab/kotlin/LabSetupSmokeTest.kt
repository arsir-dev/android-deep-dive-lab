package arsir.dev.lab.kotlin

import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class LabSetupSmokeTest {

    @Test
    fun `verify jvm and coroutines lab setup works`() = runTest {
        val result = 2 + 2
        assertEquals(4, result)
    }
}