package org.aaaa.mekacore.registry;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import org.aaaa.mekacore.Mekacore;
import org.aaaa.mekacore.material.Material;
import org.aaaa.mekacore.material.MaterialRegistry;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * One fluid per material state:
 *   liquid_<id>    material.isLiquid()    thin  (water-based)
 *   molten_<id>    material.isMolten()    thick (lava-based)
 *   solution_<id>  material.isSolution()  thin  (water-based)
 *   gas_<id>       material.isGaseous()   thin  (water-based)
 * Each gets: FluidType, source, flowing, liquid block, and a bucket named <fluid>_bucket.
 */
public class MekaFluids {

    /** Material only stores one temperature, so solutions use room temperature. */
    private static final int AMBIENT_TEMP = 303;

    public enum FluidKind {
        LIQUID("liquid", false),
        MOLTEN("molten", true),
        SOLUTION("solution", false),
        GAS("gas", false);

        public final String prefix;
        /** thick = lava-based, otherwise thin = water-based */
        public final boolean thick;

        FluidKind(String prefix, boolean thick) {
            this.prefix = prefix;
            this.thick = thick;
        }
    }

    public static final DeferredRegister<FluidType> FLUID_TYPES =
            DeferredRegister.create(NeoForgeRegistries.FLUID_TYPES, Mekacore.MODID);

    public static final DeferredRegister<Fluid> FLUIDS =
            DeferredRegister.create(BuiltInRegistries.FLUID, Mekacore.MODID);

    public static final DeferredRegister.Blocks FLUID_BLOCKS =
            DeferredRegister.createBlocks(Mekacore.MODID);

    public static final DeferredRegister.Items BUCKETS =
            DeferredRegister.createItems(Mekacore.MODID);

    /** fluid name (e.g. "molten_iron") -> everything registered for it */
    public static final Map<String, FluidEntry> FLUID_ENTRIES = new LinkedHashMap<>();

    public record FluidEntry(
            Material material,
            FluidKind kind,
            String name,
            int temperature,
            DeferredHolder<FluidType, FluidType> type,
            DeferredHolder<Fluid, BaseFlowingFluid.Source> source,
            DeferredHolder<Fluid, BaseFlowingFluid.Flowing> flowing,
            DeferredBlock<LiquidBlock> block,
            DeferredItem<BucketItem> bucket
    ) {}

    public static void register(IEventBus bus) {
        for (Material mat : MaterialRegistry.getMaterials()) {
            if (mat.isLiquid())   registerFluid(mat, FluidKind.LIQUID, mat.getTemperature());
            if (mat.isMolten())   registerFluid(mat, FluidKind.MOLTEN, mat.getTemperature());
            if (mat.isSolution()) registerFluid(mat, FluidKind.SOLUTION, AMBIENT_TEMP);
            if (mat.isGaseous())  registerFluid(mat, FluidKind.GAS, mat.getTemperature());
        }

        FLUID_TYPES.register(bus);
        FLUIDS.register(bus);
        FLUID_BLOCKS.register(bus);
        BUCKETS.register(bus);

        if (FMLEnvironment.dist == Dist.CLIENT) {
            bus.addListener(MekaFluids::registerClientExtensions);
        }
    }

    private static void registerFluid(Material mat, FluidKind kind, int temperature) {
        boolean thick = kind.thick;
        String name = kind == FluidKind.GAS ? mat.getId() : kind.prefix + "_" + mat.getId();
        String bucketName = name + "_bucket";

        // Properties need the holders below, and the holders need the properties.
        // The array breaks the cycle: it's filled in before any registry event fires.
        BaseFlowingFluid.Properties[] props = new BaseFlowingFluid.Properties[1];

        DeferredHolder<FluidType, FluidType> type = FLUID_TYPES.register(name, () ->
                new FluidType(FluidType.Properties.create()
                        .temperature(temperature)
                        .density(kind == FluidKind.GAS ? -1000 : (thick ? 3000 : 1000))
                        .viscosity(thick ? 6000 : 1000)
                        .lightLevel(thick ? 12 : 0)
                ));

        DeferredHolder<Fluid, BaseFlowingFluid.Source> source = FLUIDS.register(name,
                () -> new BaseFlowingFluid.Source(props[0]));

        DeferredHolder<Fluid, BaseFlowingFluid.Flowing> flowing = FLUIDS.register("flowing_" + name,
                () -> new BaseFlowingFluid.Flowing(props[0]));

        DeferredBlock<LiquidBlock> block = FLUID_BLOCKS.register(name, () ->
                new LiquidBlock(source.get(), BlockBehaviour.Properties.of()
                        .noCollission()
                        .strength(100.0f)
                        .pushReaction(PushReaction.DESTROY)
                        .liquid()
                        .replaceable()
                        .noLootTable()
                        .lightLevel(state -> thick ? 12 : 0)
                ));

        DeferredItem<BucketItem> bucket = BUCKETS.register(bucketName, () ->
                new BucketItem(source.get(), new Item.Properties()
                        .craftRemainder(Items.BUCKET)
                        .stacksTo(1)
                ));

        BaseFlowingFluid.Properties fluidProps = new BaseFlowingFluid.Properties(type, source, flowing)
                .bucket(bucket)
                .block(block)
                .explosionResistance(100.0f);

        // water-like vs lava-like flow behavior
        if (thick) {
            fluidProps.slopeFindDistance(2).levelDecreasePerBlock(2).tickRate(30);
        } else {
            fluidProps.slopeFindDistance(4).levelDecreasePerBlock(1).tickRate(5);
        }
        props[0] = fluidProps;

        FLUID_ENTRIES.put(name, new FluidEntry(mat, kind, name, temperature, type, source, flowing, block, bucket));

        // lets MaterialTooltips find the bucket by its real name
        MekaItems.ITEM_MATERIALS.put(bucketName, mat);
    }

    // ============================================================
    // CLIENT: textures + tint (color comes from the material)
    // ============================================================

    private static void registerClientExtensions(RegisterClientExtensionsEvent event) {
        // thin = vanilla water textures (grayscale, so the tint works as-is)
        ResourceLocation thinStill = ResourceLocation.fromNamespaceAndPath("minecraft", "block/water_still");
        ResourceLocation thinFlow = ResourceLocation.fromNamespaceAndPath("minecraft", "block/water_flow");

        // thick = our own lava-based textures; make them grayscale so the tint works
        ResourceLocation thickStill = ResourceLocation.fromNamespaceAndPath(Mekacore.MODID, "block/fluid/molten_still");
        ResourceLocation thickFlow = ResourceLocation.fromNamespaceAndPath(Mekacore.MODID, "block/fluid/molten_flow");

        for (FluidEntry entry : FLUID_ENTRIES.values()) {
            boolean thick = entry.kind().thick;
            ResourceLocation still = thick ? thickStill : thinStill;
            ResourceLocation flow = thick ? thickFlow : thinFlow;
            int tint = 0xFF000000 | entry.material().getColor();

            event.registerFluidType(new IClientFluidTypeExtensions() {
                @Override
                public ResourceLocation getStillTexture() {
                    return still;
                }

                @Override
                public ResourceLocation getFlowingTexture() {
                    return flow;
                }

                @Override
                public int getTintColor() {
                    return tint;
                }
            }, entry.type().get());
        }
    }
}