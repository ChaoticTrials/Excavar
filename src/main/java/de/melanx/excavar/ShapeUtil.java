package de.melanx.excavar;

import de.melanx.excavar.api.shape.Shapes;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.VegetationBlock;
import net.minecraft.world.level.block.state.BlockState;

public class ShapeUtil {

    public static boolean miningAllowed(BlockState state) {
        Type configured = ConfigHandler.allowedBlocks.get();
        return switch(configured) {
            case ALL -> true;
            case ORES_AND_LOGS -> state.is(BlockTags.ORES) || state.is(BlockTags.LOGS);
            case ORES -> state.is(BlockTags.ORES);
            case LOGS -> state.is(BlockTags.LOGS);
        };
    }

    public static Identifier getShapeId(Block block) {
        if (block instanceof VegetationBlock) {
            return Shapes.PLANTS_SHAPELESS;
        }

        return ConfigHandler.disableDiagonals.get() ? Shapes.EASY_SHAPELESS : Shapes.SHAPELESS;
    }

    public enum Type {
        ORES,
        LOGS,
        ORES_AND_LOGS,
        ALL
    }
}
