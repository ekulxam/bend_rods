package survivalblock.bend_rods.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Util;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.EndRodBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.joml.Vector3d;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;

public class BigEndRodBlock extends EndRodBlock {
    public static final Map<Direction, VoxelShape> SHAPES = Shapes.rotateAll(
            Shapes.join(
                    Shapes.box(
                            0.0625, 0.0625, 0,
                            0.9375, 0.9375, 0.9375
                    ),
                    Shapes.box(
                            0, 0, 0.9375,
                            1, 1, 1
                    ),
                    BooleanOp.OR
            )
    );
    public static final Map<Direction, VoxelShape> ACCURATE_END_ROD = Shapes.rotateAll(
            Shapes.join(
                    Shapes.box(
                            0.4375, 0.4375, 0,
                            0.5625, 0.5625, 0.9375
                    ),
                    Shapes.box(
                            0.375, 0.375, 0.9375,
                            0.625, 0.625, 1
                    ),
                    BooleanOp.OR
            )
    );
    public static final Function<Direction.Axis, Iterable<Direction.Axis>> OTHER_AXES = Util.<Direction.Axis, Iterable<Direction.Axis>>memoize(axis -> {
        Objects.requireNonNull(axis);
        if (axis == Direction.Axis.X) {
            return List.of(Direction.Axis.Y, Direction.Axis.Z);
        }
        if (axis == Direction.Axis.Y) {
            return List.of(Direction.Axis.Y, Direction.Axis.Z);
        }
        if (axis == Direction.Axis.Z) {
            return List.of(Direction.Axis.X, Direction.Axis.Z);
        }
        throw new MatchException("Direction$Axis was not X, Y, or Z! Given: " + axis, null);
    });

    public BigEndRodBlock(final BlockBehaviour.Properties properties) {
        super(properties);
    }

    protected VoxelShape getShape(final BlockState state, final BlockGetter level, final BlockPos pos, final CollisionContext context) {
        return SHAPES.get(state.getValue(FACING));
    }

    @Override
    public void animateTick(final BlockState state, final Level level, final BlockPos pos, final RandomSource random) {
        if (random.nextInt(5) != 0) {
            return;
        }
        Direction facing = state.getValue(FACING);
        Direction targetFace = Util.getRandom(Direction.stream().filter(direction -> direction != facing).toList(), random);
        Vec3i step = targetFace.getStep();
        Vector3d particlePos = new Vector3d(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5);
        particlePos.add(
                (random.nextFloat() - 0.5) * 0.1 - (step.getX() * 0.48),
                (random.nextFloat() - 0.5) * 0.1 - (step.getY() * 0.48),
                (random.nextFloat() - 0.5) * 0.1 - (step.getZ() * 0.48)
        );
        Direction.Axis align = targetFace.getAxis();
        for (Direction.Axis axis : OTHER_AXES.apply(align)) {
            Vec3i vec3i = axis.getPositive().getStep();
            double mul = (random.nextFloat() - 0.5) * 1.9;
            particlePos.add(vec3i.getX() * mul, vec3i.getY() * mul, vec3i.getZ() * mul);
        }
        level.addParticle(ParticleTypes.END_ROD, particlePos.x, particlePos.y, particlePos.z, random.nextGaussian() * 0.005, random.nextGaussian() * 0.005, random.nextGaussian() * 0.005);
    }
}