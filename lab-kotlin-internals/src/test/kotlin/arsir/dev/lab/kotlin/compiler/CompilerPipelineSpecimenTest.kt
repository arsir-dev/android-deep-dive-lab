package arsir.dev.lab.kotlin.compiler

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class CompilerPipelineSpecimenTest {

    @Test
    fun `top-level functions compile into Kt facade with synthetic default stub`() {
        val facadeClass = Class.forName("arsir.dev.lab.kotlin.compiler.CompilerPipelineSpecimenKt")
        val methodNames = facadeClass.declaredMethods.map { it.name }.toSet()

        assertTrue("greet" in methodNames)
        assertTrue("greet\$default" in methodNames)
        assertTrue("measureIfString" in methodNames)

        val defaultStub = facadeClass.declaredMethods.first { it.name == "greet\$default" }
        assertEquals(4, defaultStub.parameterCount)
        assertEquals(Int::class.javaPrimitiveType, defaultStub.parameterTypes[2])
    }

    @Test
    fun `data class method are synthesized during IR lowering`() {
        val methodNames = TokenSpecimen::class.java.declaredMethods.map { it.name }.toSet()

        assertTrue("component1" in methodNames)
        assertTrue("component2" in methodNames)
        assertTrue("copy" in methodNames)
        assertTrue("copy\$default" in methodNames)
        assertTrue("equals" in methodNames)
        assertTrue("hashCode" in methodNames)
        assertTrue("toString" in methodNames)
    }


    @Test
    fun `synthetic default stub resolves default value via bitmask`() {
        val facadeClass = Class.forName("arsir.dev.lab.kotlin.compiler.CompilerPipelineSpecimenKt")
        val defaultStub = facadeClass.getDeclaredMethod(
            "greet\$default",
            String::class.java,
            String::class.java,
            Int::class.javaPrimitiveType,
            Any::class.java
        )

        val result = defaultStub.invoke(null, "Android", null, 2, null)
        assertEquals("Hello, Android!", result)
    }

}