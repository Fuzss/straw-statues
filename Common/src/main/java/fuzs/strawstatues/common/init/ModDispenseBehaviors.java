package fuzs.strawstatues.common.init;

import fuzs.strawstatues.common.StrawStatues;
import fuzs.strawstatues.common.core.dispenser.StrawStatueDispenseBehavior;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;

import java.util.List;

public class ModDispenseBehaviors {
    public static final ResourceKey<List<DispenseBehavior>> STRAW_STATUE_DISPENSE_BEHAVIOR = register("straw_statue");

    private static ResourceKey<List<DispenseBehavior>> register(String path) {
        return ResourceKey.create(Registries.DISPENSE_BEHAVIOR, StrawStatues.id(path));
    }

    public static void bootstrap(BootstrapContext<List<DispenseBehavior>> context) {
        context.register(STRAW_STATUE_DISPENSE_BEHAVIOR, List.of(StrawStatueDispenseBehavior.INSTANCE));
    }
}
