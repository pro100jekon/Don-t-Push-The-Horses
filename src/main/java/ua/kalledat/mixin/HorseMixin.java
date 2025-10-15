package ua.kalledat.mixin;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.passive.AbstractHorseEntity;
import net.minecraft.entity.passive.HorseEntity;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(HorseEntity.class)
public abstract class HorseMixin extends AbstractHorseEntity {

    protected HorseMixin(EntityType<? extends AbstractHorseEntity> entityType, World world) {
        super(entityType, world);
        System.out.println("HorseMixin");
    }

    @Override
    public float getStepHeight() {
        return Math.max(super.getStepHeight(), 1.2F);
    }
}