package arsir.dev.lab.kotlin.compiler

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class MiniCompilerPipelineTest {

    @Test
    fun `compiles source string through all 4 pipeline stages into stack bytecode`() {
        val bytecode = MiniCompilerPipeline.compile("val total = 10 + 25 + 5")

        val expected = listOf(
            MiniBytecode.IConst(value = 10),
            MiniBytecode.IConst(value = 25),
            MiniBytecode.IAdd,
            MiniBytecode.IConst(value = 5),
            MiniBytecode.IAdd,
            MiniBytecode.IStore(variableName = "total")
        )

        assertEquals(expected, bytecode)
    }
}