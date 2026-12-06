package de.maxhenkel.easyvillagers.items;

import com.mojang.serialization.MapCodec;
import de.maxhenkel.easyvillagers.datacomponents.VillagerData;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.DispenserBlock;

public class VillagerDispenseBehavior implements DispenseBehavior {

    public static final VillagerDispenseBehavior INSTANCE = new VillagerDispenseBehavior();
    public static final MapCodec<VillagerDispenseBehavior> MAP_CODEC = MapCodec.unit(INSTANCE);

    private VillagerDispenseBehavior() {
    }

    @Override
    public DispenseResult execute(BlockSource source, ItemStack dispensed) {
        Direction direction = source.state().getValue(DispenserBlock.FACING);
        BlockPos blockpos = source.pos().relative(direction);
        Level world = source.level();
        Villager villager = VillagerData.getOrCreate(dispensed).createEasyVillager(world, dispensed);
        villager.snapTo(blockpos.getX() + 0.5D, blockpos.getY(), blockpos.getZ() + 0.5D, direction.toYRot(), 0F);
        world.addFreshEntity(villager);
        dispensed.shrink(1);
        return DispenseResult.success(dispensed);
    }

    @Override
    public MapCodec<VillagerDispenseBehavior> codec() {
        return MAP_CODEC;
    }

}
