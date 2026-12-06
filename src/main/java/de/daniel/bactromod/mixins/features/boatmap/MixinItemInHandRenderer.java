package de.daniel.bactromod.mixins.features.boatmap;

import de.daniel.bactromod.config.Config;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(ItemInHandRenderer.class)
public class MixinItemInHandRenderer {

    @Final
    @Shadow
    private Minecraft minecraft;

    @Shadow
    private ItemStack mainHandItem;

    @Shadow
    private ItemStack offHandItem;

    @Shadow
    private float mainHandHeight;

    @Shadow
    private float offHandHeight;

    @Redirect(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/Mth;clamp(FFF)F", ordinal = 0))
    private float bactromod$clampMainHand(float f, float g, float h) {
        LocalPlayer player = this.minecraft.player;
        if (player == null || !Config.load().showMapWhileInBoat || !this.mainHandItem.is(Items.FILLED_MAP)) {
            return Mth.clamp(f, g, h);
        }
        ItemStack current = player.getMainHandItem();
        float i = player.getAttackStrengthScale(1.0F);
        return this.mainHandHeight
                + Mth.clamp((this.mainHandItem == current ? i * i * i : 0.0F) - this.mainHandHeight, -0.4F, 0.4F);
    }

    @Redirect(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/Mth;clamp(FFF)F", ordinal = 1))
    private float bactromod$clampOffHand(float f, float g, float h) {
        LocalPlayer player = this.minecraft.player;
        if (player == null || !Config.load().showMapWhileInBoat || !this.offHandItem.is(Items.FILLED_MAP)) {
            return Mth.clamp(f, g, h);
        }
        ItemStack current = player.getOffhandItem();
        return this.offHandHeight
                + Mth.clamp((float) (this.offHandItem == current ? 1 : 0) - this.offHandHeight, -0.4F, 0.4F);
    }

}
