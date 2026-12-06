package com.contoh.namai.mixin.client;

import net.minecraft.client.gui.screen.ingame.AnvilScreen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.ScreenHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AnvilScreen.class)
public abstract class AnvilScreenMixin {
    @Shadow private TextFieldWidget nameField;

    @Inject(method = "onSlotUpdate", at = @At("TAIL"))
    private void namai$kosongkan(ScreenHandler handler, int slotId, ItemStack stack, CallbackInfo ci) {
        if (slotId == 0 && !stack.isEmpty()) {
            nameField.setText("");
        }
    }
}
