package net.skullian.orion.check.server

import net.bytebuddy.agent.builder.AgentBuilder
import net.bytebuddy.asm.Advice
import net.bytebuddy.description.method.MethodDescription
import net.bytebuddy.description.type.TypeDescription
import net.bytebuddy.dynamic.DynamicType
import net.bytebuddy.matcher.ElementMatcher
import net.bytebuddy.matcher.ElementMatchers.nameContains
import net.bytebuddy.matcher.ElementMatchers.named
import net.bytebuddy.matcher.ElementMatchers.takesArguments
import net.skullian.orion.api.check.Check
import net.skullian.orion.api.check.annotation.CheckInfo
import org.bukkit.command.CommandSender

/**
 * This is a class.
 *
 * @author Skullians
 * @since 06/06/2026
 */
@CheckInfo(
    name = "DispatchCommand",
    description = "Detects when a command is dispatched via API",
    experimental = true
)
object DispatchCommandCheck : Check {
    override val matcher: ElementMatcher<TypeDescription> =
        nameContains("CraftServer")

    override fun buildTransformer(): AgentBuilder.Transformer {
        return AgentBuilder.Transformer { builder, _, _, _, _ ->
            builder.visit(Advice.to(CommandAdvice::class.java)
                .on(named<MethodDescription>("dispatchCommand")
                    .and(takesArguments(CommandSender::class.java, String::class.java))
                )
            ) as DynamicType.Builder<*>
        }
    }

    object CommandAdvice {
        @JvmStatic
        @Advice.OnMethodEnter
        fun enter(@Advice.Argument(0) commandSender: CommandSender, @Advice.Argument(1) commandLine: String) {

        }
    }
}