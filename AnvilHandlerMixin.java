package com.contoh.namai.mixin;

import com.contoh.namai.WarnaTeks;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.screen.AnvilScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AnvilScreenHandler.class)
public abstract class AnvilHandlerMixin {
    @Shadow private String newItemName;

    @Inject(method = "updateResult", at = @At("TAIL"))
    private void namai$update(CallbackInfo ci) {
        namai$warnai();
    }

    @Inject(method = "setNewItemName", at = @At("TAIL"))
    private void namai$rename(String name, CallbackInfoReturnable<Boolean> cir) {
        namai$warnai();
    }

    private void namai$warnai() {
        Slot out = ((ScreenHandler) (Object) this).getSlot(2);
        if (out.hasStack() && newItemName != null && !newItemName.isBlank()) {
            out.getStack().set(DataComponentTypes.CUSTOM_NAME, WarnaTeks.parse(newItemName));
        }
    }
}
