package com.mumu17.mekanismpipeexcavation.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.sugar.Local;
import mekanism.common.block.transmitter.BlockTransmitter;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.level.BlockEvent;
import org.spongepowered.asm.mixin.Debug;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Debug(export = true)
@Mixin(value = BlockTransmitter.class)
public class BlockTransmitterMixin {

    @ModifyExpressionValue(method = "m_6227_", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;m_6144_()Z"), remap = false)
    private boolean redirectDismantleBlock(boolean original, @Local(argsOnly = true) BlockState state, @Local(argsOnly = true) Level world, @Local(argsOnly = true) BlockPos pos, @Local(name = "player") Player player) {
        BlockEvent.BreakEvent event = new BlockEvent.BreakEvent(world, pos, state, player);
        return original && !MinecraftForge.EVENT_BUS.post(event);
    }
}
