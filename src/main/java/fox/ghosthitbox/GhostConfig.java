package fox.ghosthitbox;

import net.minecraft.block.Block;
import net.minecraft.block.Blocks;

import java.util.LinkedHashMap;
import java.util.Map;

public final class GhostConfig {
    public static volatile boolean enabled = true;

    /** Block -> is its outline hitbox ignored by the crosshair ray. Insertion order = GUI order. */
    public static final Map<Block, Boolean> BLOCKS = new LinkedHashMap<>();

    static {
        Block[] list = {
            Blocks.COBWEB, Blocks.POWDER_SNOW, Blocks.SUNFLOWER, Blocks.LILAC, Blocks.ROSE_BUSH,
            Blocks.PEONY, Blocks.PITCHER_PLANT, Blocks.TALL_GRASS, Blocks.LARGE_FERN,
            Blocks.SMALL_DRIPLEAF, Blocks.SHORT_GRASS, Blocks.FERN, Blocks.SHORT_DRY_GRASS,
            Blocks.TALL_DRY_GRASS, Blocks.BUSH, Blocks.FIREFLY_BUSH, Blocks.DEAD_BUSH,
            Blocks.SWEET_BERRY_BUSH, Blocks.SUGAR_CANE, Blocks.NETHER_SPROUTS, Blocks.CRIMSON_ROOTS,
            Blocks.WARPED_ROOTS, Blocks.SEAGRASS, Blocks.TALL_SEAGRASS, Blocks.VINE,
            Blocks.GLOW_LICHEN, Blocks.SCULK_VEIN
        };
        for (Block b : list) BLOCKS.put(b, true);
    }

    public static boolean isGhost(Block b) {
        return enabled && Boolean.TRUE.equals(BLOCKS.get(b));
    }

    private GhostConfig() {}
}
