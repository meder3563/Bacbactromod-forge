package de.daniel.bactromod.mixins.features.nopumpkinblur;

import de.daniel.bactromod.config.Config;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(Gui.class)
public class MixinGui {

    @Redirect(method = "renderCameraOverlays", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;getItemBySlot(Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;"))
    private ItemStack bactromod$pumpkin(LocalPlayer player, EquipmentSlot slot) {
        ItemStack real = player.getItemBySlot(slot);
        if (slot != EquipmentSlot.HEAD || Config.load().pumpkinBlur) return real;
        return real.is(Items.CARVED_PUMPKIN) ? ItemStack.EMPTY : real;
    }

}
