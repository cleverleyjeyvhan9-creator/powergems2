package com.contoh.namai.mixin;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemStack.class)
public abstract class ItemStackMixin {
    @Inject(method = "toHoverableText", at = @At("HEAD"), cancellable = true)
    private void namai$kosong(CallbackInfoReturnable<Text> cir) {
        ItemStack self = (ItemStack) (Object) this;
        Text nama = self.get(DataComponentTypes.CUSTOM_NAME);
        if (nama != null && nama.getString().isBlank()) {
            cir.setReturnValue(Text.literal(""));
        }
    }
}
