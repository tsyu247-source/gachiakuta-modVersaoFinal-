package com.gachiakuta.mod;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.minecraft.world.item.*;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.network.chat.Component;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;

@Mod("gachiakuta")
public class Main {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, "gachiakuta");
    public static final RegistryObject<Item> WATCHMAN = ITEMS.register("watchman", () -> new Watchman());
    public Main(FMLJavaModLoadingContext context) { ITEMS.register(context.getModEventBus()); }
    public static class Watchman extends SwordItem {
        public Watchman() { super(Tiers.DIAMOND, new Item.Properties().attributes(SwordItem.createAttributes(Tiers.DIAMOND, 5, -2.4f))); }
        @Override public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
            ItemStack stack = player.getItemInHand(hand);
            if (!level.isClientSide && !player.getCooldowns().isOnCooldown(this)) {
                player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 100, 1));
                player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 100, 0));
                player.getCooldowns().addCooldown(this, 240);
                ((ServerLevel)level).sendParticles(ParticleTypes.SOUL_FIRE_FLAME, player.getX(), player.getY()+1, player.getZ(), 30, .5, .7, .5, .03);
                player.displayClientMessage(Component.literal("Jinki: despertar!"), true);
            }
            return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
        }
    }
}
