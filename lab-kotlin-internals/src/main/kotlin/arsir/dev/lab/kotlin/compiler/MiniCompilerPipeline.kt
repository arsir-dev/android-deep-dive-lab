package arsir.dev.lab.kotlin.compiler

sealed interface MiniToken {
    data object ValKeyword : MiniToken
    data class Identifier(val name: String) : MiniToken
    data object Equals : MiniToken
    data class IntLiteral(val value: Int) : MiniToken
    data class DoubleLiteral(val value: Double) : MiniToken
    data object Plus : MiniToken
}

sealed interface AstExpr {
    data class IntNode(val value: Int) : AstExpr
    data class DoubleNode(val value: Double) : AstExpr
    data class AddNode(val left: AstExpr, val right: AstExpr) : AstExpr
}

data class AstValDecl(val name: String, val initializer: AstExpr)

enum class MiniType { INT, DOUBLE }

sealed interface IrExpr {
    val type: MiniType

    data class IrIntConst(val value: Int) : IrExpr {
        override val type: MiniType = MiniType.INT
    }

    data class IrDoubleConst(val value: Double) : IrExpr {
        override val type: MiniType = MiniType.DOUBLE
    }

    data class IrAdd(
        val left: IrExpr,
        val right: IrExpr,
        override val type: MiniType,
    ) : IrExpr
}

data class IrValDecl(val name: String, val type: MiniType, val initializer: IrExpr)

sealed interface MiniBytecode {
    data class IConst(val value: Int) : MiniBytecode
    data object IAdd : MiniBytecode
    data class IStore(val variableName: String) : MiniBytecode
    data class DConst(val value: Double) : MiniBytecode
    data object DAdd : MiniBytecode
    data class DStore(val variableName: String) : MiniBytecode
}

object MiniCompilerPipeline {
    fun lex(source: String): List<MiniToken> {
        val rawTokens = source.trim().split(Regex("\\s+")).filter { it.isNotEmpty() }
        return rawTokens.map { raw ->
            when {
                raw == "val" -> MiniToken.ValKeyword
                raw == "=" -> MiniToken.Equals
                raw == "+" -> MiniToken.Plus
                raw.toIntOrNull() != null -> MiniToken.IntLiteral(value = raw.toInt())
                raw.toDoubleOrNull() != null -> MiniToken.DoubleLiteral(value = raw.toDouble())
                raw.matches(Regex("[a-zA-Z_][a-zA-Z0-9_]*")) -> MiniToken.Identifier(name = raw)
                else -> error("Lexer error: token tidak dikenali '$raw'")
            }
        }
    }

    fun parse(tokens: List<MiniToken>): AstValDecl {
        require(tokens.size >= 4) { "Parser error: deklarasi tidak lengkap" }
        require(tokens[0] == MiniToken.ValKeyword) { "Parser error: harus diawali 'val'" }
        val ident = tokens[1] as? MiniToken.Identifier
            ?: error("Parser error: ekspektasi identifier setelah 'val'")
        require(tokens[2] == MiniToken.Equals) { "Parser error: ekspektasi '=' setelah '${ident.name}" }

        var index = 3
        var expr: AstExpr = parserNumberNode(token = tokens[index++])

        while (index < tokens.size) {
            require(tokens[index++] == MiniToken.Plus) { "Parser error: ekspektasi operator '+'" }
            val right = tokens.getOrNull(index++) as? MiniToken.IntLiteral
                ?: error("Parser error: ekspektasi angka setelah '+'")
            expr = AstExpr.AddNode(expr, AstExpr.IntNode(right.value))
        }

        return AstValDecl(ident.name, expr)
    }

    private fun parserNumberNode(token: MiniToken?): AstExpr = when (token) {
        is MiniToken.DoubleLiteral -> AstExpr.DoubleNode(value = token.value)
        is MiniToken.IntLiteral -> AstExpr.IntNode(value = token.value)
        else -> error("Parser error: ekspektasi angka di sisi kanan '='")
    }

    fun analyze(ast: AstValDecl): IrValDecl {
        require(ast.name != "val") { "Semantic error: keyword tidak boleh jadi nama variable" }
        val irExpr = lowerExpr(ast.initializer)
        return IrValDecl(name = ast.name, type = irExpr.type, initializer = irExpr)
    }

    private fun lowerExpr(expr: AstExpr): IrExpr = when (expr) {
        is AstExpr.DoubleNode -> IrExpr.IrDoubleConst(expr.value)
        is AstExpr.IntNode -> IrExpr.IrIntConst(expr.value)
        is AstExpr.AddNode -> {
            val leftIr = lowerExpr(expr.left)
            val rightIr = lowerExpr(expr.right)

            require(leftIr.type == rightIr.type) {
                "Type error: tidak bisa menjumlahkan ${leftIr.type} dengan ${rightIr.type}"
            }

            IrExpr.IrAdd(left = leftIr, right = rightIr, type = leftIr.type)
        }
    }

    fun emitBytecode(ir: IrValDecl): List<MiniBytecode> {
        val instruction = mutableListOf<MiniBytecode>()
        fun emitExpr(expr: IrExpr) {
            when (expr) {
                is IrExpr.IrIntConst -> instruction += MiniBytecode.IConst(expr.value)
                is IrExpr.IrDoubleConst -> instruction += MiniBytecode.DConst(expr.value)
                is IrExpr.IrAdd -> {
                    emitExpr(expr.left)
                    emitExpr(expr.right)
                    instruction += when (expr.type) {
                        MiniType.INT -> MiniBytecode.IAdd
                        MiniType.DOUBLE -> MiniBytecode.DAdd
                    }
                }
            }
        }
        emitExpr(ir.initializer)
        instruction += when (ir.type) {
            MiniType.INT -> MiniBytecode.IStore(ir.name)
            MiniType.DOUBLE -> MiniBytecode.DStore(ir.name)
        }
        return instruction
    }

    fun compile(source: String): List<MiniBytecode> {
        val tokens = lex(source = source)
        val ast = parse(tokens)
        val ir = analyze(ast)
        return emitBytecode(ir)
    }
}