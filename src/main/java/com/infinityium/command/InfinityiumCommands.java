package com.infinityium.command;

import com.infinityium.registry.ModBlocks;
import com.infinityium.registry.ModItems;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public final class InfinityiumCommands {
    @SubscribeEvent
    public static void register(RegisterCommandsEvent event) {
        var root = Commands.literal("infinityium").then(Commands.literal("help")
                .executes(ctx -> { ctx.getSource().sendSuccess(() -> net.minecraft.network.chat.Component.literal(
                        "/infinityium give armour|materials|forge [player], /infinityium effects, /infinityium repair"), false); return 1; }))
            .then(Commands.literal("give").requires(source -> source.hasPermission(2))
                .then(Commands.literal("armour").executes(ctx -> giveArmour(ctx.getSource().getPlayerOrException()))
                    .then(Commands.argument("targets", EntityArgument.players()).executes(ctx -> {
                        int count = 0; for (ServerPlayer player : EntityArgument.getPlayers(ctx, "targets")) count += giveArmour(player);
                        return count;
                    })))
                .then(Commands.literal("materials").executes(ctx -> giveMaterials(ctx.getSource().getPlayerOrException()))
                    .then(Commands.argument("targets", EntityArgument.players()).executes(ctx -> {
                        int count = 0; for (ServerPlayer player : EntityArgument.getPlayers(ctx, "targets")) count += giveMaterials(player);
                        return count;
                    })))
                .then(Commands.literal("forge").executes(ctx -> giveForge(ctx.getSource().getPlayerOrException()))
                    .then(Commands.argument("targets", EntityArgument.players()).executes(ctx -> {
                        int count = 0; for (ServerPlayer player : EntityArgument.getPlayers(ctx, "targets")) count += giveForge(player);
                        return count;
                    }))))
            .then(Commands.literal("effects").executes(ctx -> {
                ServerPlayer player = ctx.getSource().getPlayerOrException();
                player.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.NIGHT_VISION, 1200, 0));
                ctx.getSource().sendSuccess(() -> net.minecraft.network.chat.Component.literal("Granted temporary Infinityium test effects."), false); return 1;
            }))
            .then(Commands.literal("repair").executes(ctx -> {
                ServerPlayer player = ctx.getSource().getPlayerOrException(); int repaired = 0;
                for (ItemStack stack : player.getInventory().items) if (!stack.isEmpty() && stack.isDamageableItem()) { stack.setDamageValue(0); repaired++; }
                for (ItemStack stack : player.getInventory().armor) if (!stack.isEmpty() && stack.isDamageableItem()) { stack.setDamageValue(0); repaired++; }
                int result = repaired; ctx.getSource().sendSuccess(() -> net.minecraft.network.chat.Component.literal("Repaired " + result + " items."), false); return repaired;
            }))
            .then(Commands.literal("enchant").requires(source -> source.hasPermission(2))
                .then(Commands.argument("enchantment", net.minecraft.commands.arguments.ResourceLocationArgument.id())
                    .then(Commands.argument("level", com.mojang.brigadier.arguments.IntegerArgumentType.integer(1, 255))
                        .executes(ctx -> {
                            ServerPlayer player = ctx.getSource().getPlayerOrException();
                            var key = net.minecraft.commands.arguments.ResourceLocationArgument.getId(ctx, "enchantment");
                            var enchantment = net.minecraftforge.registries.ForgeRegistries.ENCHANTMENTS.getValue(key);
                            ItemStack held = player.getMainHandItem();
                            if (enchantment == null || held.isEmpty()) {
                                ctx.getSource().sendFailure(net.minecraft.network.chat.Component.literal("Hold an item and use a registered enchantment ID."));
                                return 0;
                            }
                            held.enchant(enchantment, com.mojang.brigadier.arguments.IntegerArgumentType.getInteger(ctx, "level"));
                            ctx.getSource().sendSuccess(() -> net.minecraft.network.chat.Component.literal("Applied " + key + " to the held item."), false);
                            return 1;
                        }))));
        event.getDispatcher().register(root);
    }
    private static int giveArmour(ServerPlayer player) {
        give(player, ModItems.HELMET.get()); give(player, ModItems.CHESTPLATE.get()); give(player, ModItems.LEGGINGS.get()); give(player, ModItems.BOOTS.get());
        player.sendSystemMessage(net.minecraft.network.chat.Component.literal("Infinityium armour delivered.")); return 1;
    }
    private static int giveMaterials(ServerPlayer player) {
        give(player, ModItems.CORE_INGOT.get());
        give(player, ModItems.ETERNAL_INGOT.get());
        give(player, ModItems.CELESTIAL_INGOT.get());
        give(player, ModItems.ASTRAL_INGOT.get());
        give(player, ModItems.INFINITYIUM_INGOT.get());
        give(player, ModItems.COSMIC_KEYSTONE.get());
        give(player, ModItems.VOID_ESSENCE.get());
        give(player, ModItems.ETERNAL_ALLOY.get());
        give(player, ModItems.DIVINE_CORE.get());
        give(player, ModItems.INFINITY_SHARD.get());
        player.sendSystemMessage(net.minecraft.network.chat.Component.literal("Infinityium materials delivered.")); return 1;
    }
    private static int giveForge(ServerPlayer player) { give(player, ModBlocks.COSMIC_FORGE.get().asItem()); return 1; }
    private static void give(ServerPlayer player, net.minecraft.world.item.Item item) {
        if (!player.getInventory().add(new ItemStack(item))) player.drop(new ItemStack(item), false);
    }
    private InfinityiumCommands() {}
}
