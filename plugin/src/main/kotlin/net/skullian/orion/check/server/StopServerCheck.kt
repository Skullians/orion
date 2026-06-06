package net.skullian.orion.check.server

import net.bytebuddy.agent.builder.AgentBuilder
import net.bytebuddy.asm.Advice
import net.bytebuddy.description.method.MethodDescription
import net.bytebuddy.description.type.TypeDescription
import net.bytebuddy.dynamic.DynamicType
import net.bytebuddy.matcher.ElementMatcher
import net.bytebuddy.matcher.ElementMatchers.nameContains
import net.bytebuddy.matcher.ElementMatchers.named
import net.skullian.orion.api.check.Check
import net.skullian.orion.api.check.annotation.CheckInfo

/**
 * This is a class.
 *
 * @author Skullians
 * @since 06/06/2026
 */
@CheckInfo(
    name = "StopServer",
    description = "Detects when a server is stopped",
    experimental = true
)
object StopServerCheck : Check {
    override val matcher: ElementMatcher<TypeDescription> =
        nameContains("CraftServer")

    override fun buildTransformer(): AgentBuilder.Transformer {
        return AgentBuilder.Transformer { builder, _, _, _, _ ->
            builder.visit(
                Advice.to(StopServerAdvice::class.java)
                    .on(named<MethodDescription>("shutdown"))
            ) as DynamicType.Builder<*>
        }
    }

    object StopServerAdvice {
        @JvmStatic
        @Advice.OnMethodEnter
        fun enter() {
            // todo
        }
    }
}