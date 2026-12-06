package com.contoh.namai;

import com.mojang.brigadier.arguments.StringArgumentType;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.ItemStack;
import net.minecraft.server.command.CommandManager;
import net.minecraft.text.Style;
import net.minecraft.text.Text;

public class NamaiMod implements ModInitializer {
    @Override
    public void onInitialize() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            // /namai [nama]  -> beri nama (kode warna didukung); tanpa argumen = hapus nama
            dispatcher.register(CommandManager.literal("namai")
                .executes(ctx -> {
                    ItemStack s = ctx.getSource().getPlayerOrThrow().getMainHandStack();
                    s.remove(DataComponentTypes.CUSTOM_NAME);
                    return 1;
                })
                .then(CommandManager.argument("nama", StringArgumentType.greedyString())
                    .executes(ctx -> {
                        ItemStack s = ctx.getSource().getPlayerOrThrow().getMainHandStack();
                        if (s.isEmpty()) return 0;
                        String nama = StringArgumentType.getString(ctx, "nama");
                        s.set(DataComponentTypes.CUSTOM_NAME, WarnaTeks.parse(nama));
                        return 1;
                    })));

            // /warna <hex> -> ganti seluruh warna nama item di tangan
            dispatcher.register(CommandManager.literal("warna")
                .then(CommandManager.argument("hex", StringArgumentType.word())
                    .executes(ctx -> {
                        ItemStack s = ctx.getSource().getPlayerOrThrow().getMainHandStack();
                        Text lama = s.get(DataComponentTypes.CUSTOM_NAME);
                        if (lama == null) return 0;
                        try {
                            int rgb = Integer.parseInt(
                                StringArgumentType.getString(ctx, "hex").replace("#", ""), 16);
                            s.set(DataComponentTypes.CUSTOM_NAME,
                                Text.literal(lama.getString())
                                    .setStyle(Style.EMPTY.withItalic(false).withColor(rgb)));
                            return 1;
                        } catch (NumberFormatException e) {
                            return 0;
                        }
                    })));
        });
    }
}
