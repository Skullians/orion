package net.skullian.orion.check.inventory

import net.bytebuddy.agent.builder.AgentBuilder
import net.bytebuddy.asm.Advice
import net.bytebuddy.description.method.MethodDescription
import net.bytebuddy.description.type.TypeDescription
import net.bytebuddy.dynamic.DynamicType
import net.bytebuddy.matcher.ElementMatcher
import net.bytebuddy.matcher.ElementMatchers
import net.bytebuddy.matcher.ElementMatchers.nameContains
import net.bytebuddy.matcher.ElementMatchers.named
import net.bytebuddy.matcher.ElementMatchers.takesArguments
import net.skullian.orion.api.check.Check
import net.skullian.orion.api.check.annotation.CheckInfo
import org.bukkit.inventory.ItemStack

/**
 * This is a class.
 *
 * @author Skullians
 * @since 07/06/2026
 */
@CheckInfo(
    name = "GiveItem",
    description = "Detects when an item is given to a player",
    experimental = true
)
object GiveItemCheck : Check {
    override val matcher: ElementMatcher<TypeDescription> =
        nameContains("CraftInventory")

    override fun buildTransformer(): AgentBuilder.Transformer {
        return AgentBuilder.Transformer { builder, _, _, _, _ ->
            builder.visit(Advice.to(GiveItemAdvice::class.java)
                .on(named<MethodDescription>("giveItem")
                    .and(takesArguments(ItemStack::class.java.arrayType())))
            ) as DynamicType.Builder<*>
        }
    }

    object GiveItemAdvice {
        @JvmStatic
        @Advice.OnMethodEnter
        fun enter(@Advice.Argument(0) vararg items: ItemStack) {

        }
    }
}