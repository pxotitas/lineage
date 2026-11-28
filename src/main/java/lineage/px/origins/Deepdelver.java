package lineage.px.origins;

import arcana.px.util.Damage;
import arcana.px.util.Fx;
import lineage.px.data.Profile;
import lineage.px.origin.Kits;
import lineage.px.origin.OriginClass;
import lineage.px.world.PlacedOres;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.block.Biome;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.block.BlockDropItemEvent;
import org.bukkit.event.player.PlayerItemDamageEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.util.Vector;

import java.util.concurrent.ThreadLocalRandom;

public final class Deepdelver extends OriginClass {

    @Override
    protected ItemStack tune(ItemStack kit, Profile profile) {
        ItemStack tuned = profile.level() >= 20 && kit.getType() == Material.IRON_PICKAXE ? kit.withType(Material.DIAMOND_PICKAXE) : kit;
        Kits.set(tuned, Enchantment.EFFICIENCY, Kits.scale(profile.level(), 1, 5) + profile.rank("tempered"));
        Kits.set(tuned, Kits.arcana("vein_seeker"), profile.level() >= 20 ? 3 : profile.level() >= 10 ? 2 : 1);
        return tuned;
    }

    @Override
    protected boolean cast(Player player, Profile profile) {
        if (!player.getLocation().subtract(0, 0.2, 0).getBlock().isSolid()) {
            return false;
        }
        Location center = player.getLocation();
        double radius = 5 + profile.rank("aftershock");
        double damage = 4 + (profile.rank("fault_line") > 0 ? 4 : 0);
        for (int ring = 1; ring <= radius; ring++) {
            Fx.ring(center.clone().add(0, 0.1, 0), ring, Particle.DUST_PLUME, ring * 6);
        }
        Fx.block(center, center.clone().subtract(0, 1, 0).getBlock().getBlockData(), 60, radius / 2);
        Fx.sound(center, Sound.ENTITY_WARDEN_ATTACK_IMPACT, 1.2f, 0.6f);
        Fx.sound(center, Sound.BLOCK_POINTED_DRIPSTONE_FALL, 1f, 0.5f);
        for (LivingEntity target : center.getNearbyLivingEntities(radius)) {
            if (target == player) {
                continue;
            }
            target.setVelocity(new Vector(0, 0.7, 0));
            target.addPotionEffect(new PotionEffect(PotionEffectType.SLOWNESS, 60, 3));
            target.addPotionEffect(new PotionEffect(PotionEffectType.WEAKNESS, 60, 0));
            Damage.deal(target, damage, player);
        }
        return true;
    }

    @Override
    public void tick(Player player, Profile profile) {
        if (underground(player)) {
            player.addPotionEffect(new PotionEffect(PotionEffectType.NIGHT_VISION, 300, 0, true, false, true));
            effect(player, PotionEffectType.HASTE, 0);
        } else if (inSunlight(player)) {
            effect(player, PotionEffectType.WEAKNESS, 0);
        }
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onDrop(BlockDropItemEvent event) {
        Player player = event.getPlayer();
        if (!is(player) || !PlacedOres.tracked(event.getBlockState().getType()) || PlacedOres.placed(event.getBlock())) {
            return;
        }
        int rich = rank(player, "rich_vein");
        if (rich > 0 && ThreadLocalRandom.current().nextDouble() < 0.1 * rich) {
            event.getItems().forEach(item -> {
                ItemStack stack = item.getItemStack();
                stack.setAmount(Math.min(stack.getMaxStackSize(), stack.getAmount() * 2));
                item.setItemStack(stack);
            });
            Fx.burst(event.getBlock().getLocation().add(0.5, 0.5, 0.5), Particle.WAX_ON, 6, 0.3, 0);
        }
        xp(player, rank(player, "prospector") > 0 ? 6 : 3);
    }

    @EventHandler(ignoreCancelled = true)
    public void onWear(PlayerItemDamageEvent event) {
        int sturdy = rank(event.getPlayer(), "sturdy");
        if (sturdy > 0 && is(event.getPlayer()) && ThreadLocalRandom.current().nextDouble() < 0.2 * sturdy) {
            event.setCancelled(true);
        }
    }
}
