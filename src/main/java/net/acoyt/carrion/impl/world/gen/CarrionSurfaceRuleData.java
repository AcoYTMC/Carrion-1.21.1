package net.acoyt.carrion.impl.world.gen;

import net.acoyt.carrion.impl.index.CarrionBlocks;
import net.acoyt.carrion.impl.index.data.CarrionBiomes;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.world.gen.YOffset;
import net.minecraft.world.gen.noise.NoiseParametersKeys;
import net.minecraft.world.gen.surfacebuilder.MaterialRules;

public class CarrionSurfaceRuleData {
    private static final MaterialRules.MaterialRule NETHERRACK = makeStateRule(Blocks.NETHERRACK);
    private static final MaterialRules.MaterialRule CARRION_FLESH = makeStateRule(CarrionBlocks.CARRION_FLESH);

    public static MaterialRules.MaterialRule makeRules() {
        MaterialRules.MaterialCondition materialCondition = MaterialRules.aboveY(YOffset.fixed(31), 0);
        MaterialRules.MaterialCondition materialCondition2 = MaterialRules.aboveY(YOffset.fixed(32), 0);
        MaterialRules.MaterialCondition materialCondition3 = MaterialRules.aboveYWithStoneDepth(YOffset.fixed(30), 0);
        MaterialRules.MaterialCondition materialCondition4 = MaterialRules.not(MaterialRules.aboveYWithStoneDepth(YOffset.fixed(35), 0));
        MaterialRules.MaterialCondition materialCondition6 = MaterialRules.hole();
        MaterialRules.MaterialCondition materialCondition7 = MaterialRules.noiseThreshold(NoiseParametersKeys.SOUL_SAND_LAYER, -0.012);
        MaterialRules.MaterialCondition materialCondition8 = MaterialRules.noiseThreshold(NoiseParametersKeys.GRAVEL_LAYER, -0.012);

        return MaterialRules.condition(
                MaterialRules.biome(CarrionBiomes.CARRION_VALLEY),
                MaterialRules.sequence(
                        MaterialRules.condition(
                                MaterialRules.STONE_DEPTH_FLOOR_WITH_SURFACE_DEPTH,
                                MaterialRules.condition(
                                        materialCondition7,
                                        MaterialRules.sequence(
                                                MaterialRules.condition(
                                                        MaterialRules.not(materialCondition6), MaterialRules.condition(materialCondition3, MaterialRules.condition(materialCondition4, CARRION_FLESH))
                                                ),
                                                CARRION_FLESH
                                        )
                                )
                        ),
                        MaterialRules.condition(
                                MaterialRules.STONE_DEPTH_FLOOR,
                                MaterialRules.condition(
                                        materialCondition,
                                        MaterialRules.condition(
                                                materialCondition4,
                                                MaterialRules.condition(
                                                        materialCondition8,
                                                        MaterialRules.sequence(MaterialRules.condition(materialCondition2, NETHERRACK), MaterialRules.condition(MaterialRules.not(materialCondition6), NETHERRACK))
                                                )
                                        )
                                )
                        )
                )
        );
    }

    private static MaterialRules.MaterialRule makeStateRule(Block block) {
        return MaterialRules.block(block.getDefaultState());
    }

    private static MaterialRules.MaterialCondition surfaceNoiseThreshold(double min) {
        return MaterialRules.noiseThreshold(NoiseParametersKeys.SURFACE, min / 8.25, Double.MAX_VALUE);
    }
}
