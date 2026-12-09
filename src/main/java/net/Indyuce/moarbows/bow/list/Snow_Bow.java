package net.Indyuce.moarbows.bow.list;

import net.Indyuce.moarbows.MoarBows;
import net.Indyuce.moarbows.bow.ArrowMetadata;
import net.Indyuce.moarbows.bow.MoarBow;
import net.Indyuce.moarbows.bow.modifier.DoubleModifier;
import net.Indyuce.moarbows.bow.particle.ParticleData;
import net.Indyuce.moarbows.util.LinearFormula;
import net.Indyuce.moarbows.version.Sounds;
import net.Indyuce.moarbows.version.VParticle;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Snowball;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityShootBowEvent;
import net.Indyuce.moarbows.bow.effect.EffectTask;

public class Snow_Bow extends MoarBow {
	private static final ParticleData SNOWBALL_BURST = new ParticleData(VParticle.SNOWFLAKE.get());

	public Snow_Bow() {
		super(new String[] { "Shoots a few snowballs.", "The number depends on", "the bow pull force." }, new ParticleData(VParticle.ITEM_SNOWBALL.get()),
				new String[] { "SNOW_BLOCK,SNOW_BLOCK,SNOW_BLOCK", "SNOW_BLOCK,BOW,SNOW_BLOCK", "SNOW_BLOCK,SNOW_BLOCK,SNOW_BLOCK" });

		addModifier(new DoubleModifier("cooldown", new LinearFormula(2, 0)));
	}

    @Override
    public boolean usesVanillaArrow() {
        return false;
    }

	@Override
	public boolean canShoot(EntityShootBowEvent event, ArrowMetadata data) {
		new EffectTask(data) {
			double ti = 0;

			public void tick() {
				if (ti++ > 20 * event.getForce()) {
					cancel();
					return;
					}

				Location loc = data.getShooter().getEyeLocation().clone();
				SNOWBALL_BURST.displayParticle(loc, 6, .2);
				data.getShooter().getWorld().playSound(data.getShooter().getLocation(), Sounds.ENTITY_ARROW_SHOOT, 1, 1.5f);
				Snowball snowball = net.Indyuce.moarbows.MoarBows.plugin.getArrowManager().trackEffect(data.getShooter().launchProjectile(Snowball.class), data);
				loc.setPitch(loc.getPitch() + random.nextInt(3) - 1);
				loc.setYaw(loc.getYaw() + random.nextInt(3) - 1);
				snowball.setVelocity(loc.getDirection().multiply(3.3 * event.getForce()));
			}
		}.runTaskTimer(MoarBows.plugin, 0, 2);
		return false;
	}

	@Override
	public void whenHit(EntityDamageByEntityEvent event, ArrowMetadata data, Entity target) {
	}

	@Override
	public void whenLand(ArrowMetadata data) {
	}
}
