package fox.ghosthitbox.mixin;

import fox.ghosthitbox.GhostConfig;
import net.minecraft.block.BlockState;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.RaycastContext;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(RaycastContext.class)
public abstract class RaycastContextMixin {
    @Shadow @Final private RaycastContext.ShapeType shapeType;

    @Inject(method = "getBlockShape", at = @At("HEAD"), cancellable = true)
    private void ghosthitbox$ghost(BlockState state, BlockView world, BlockPos pos,
                                   CallbackInfoReturnable<VoxelShape> cir) {
        if (shapeType == RaycastContext.ShapeType.OUTLINE
                && world instanceof ClientWorld
                && GhostConfig.isGhost(state.getBlock())) {
            cir.setReturnValue(VoxelShapes.empty());
        }
    }
}
