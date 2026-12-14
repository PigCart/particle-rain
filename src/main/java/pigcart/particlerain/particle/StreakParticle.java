package pigcart.particlerain.particle;

import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.joml.*;
import pigcart.particlerain.VersionUtil;
import pigcart.particlerain.TextureUtil;
import pigcart.particlerain.config.ParticleData;
//? if >=1.21.9 {
/*import net.minecraft.client.renderer.state./^?>=26.1{^//^level.^//^?}^/QuadParticleRenderState;
import net.minecraft.util.RandomSource;
*///?}

import static pigcart.particlerain.config.ConfigManager.getConfig;

public class StreakParticle extends CustomParticle {

    private final Direction direction;

    public StreakParticle(ClientLevel level, double x, double y, double z, Direction direction, ParticleData data) {
        super(level, x, y, z, data);
        this.hasPhysics = true;
        this.yd = -0.1;
        this.direction = direction;
        this.alpha = data.opacity;
        this.setSize(0.01F, 0.01F);
    }

    @Override
    public void tick() {
        super.tick();
        if (this.age % 10 == 0) {
            if (random.nextBoolean()) {
                this.gravity = random.nextFloat() / 10;
            } else {
                this.gravity = 0;
            }
        }
    }

    @Override
    public void onPositionUpdate() {

    }

    @Override
    public void tickCollisions() {
        if (onGround) {
            doCollisionAnim = true;
        }
        Vec3 start = new Vec3(x, y, z);
        Vec3 end = start.relative(direction.getOpposite(), 0.06F);
        BlockHitResult hit = level.clip(VersionUtil.getClipContext(start, end));
        BlockState stateBehind = level.getBlockState(hit.getBlockPos());
        FluidState fluidState = level.getFluidState(pos);
        if (hit.getType().equals(HitResult.Type.MISS)) {
            if (!doCollisionAnim) {
                Minecraft.getInstance().particleEngine.createParticle(ParticleTypes.DRIPPING_WATER, x, y - 0.05, z, 0, 0, 0);
                doCollisionAnim = true;
            }
        } else if (!data.blockList.contains(stateBehind.getBlockHolder()) || !fluidState.isEmpty()) {
            doCollisionAnim = true;
        }
    }

    @Override
    public void tickCollisionAnim() {
        gravity = 0;
        yd = 0;
        collisionAnimProgress -= 0.1F;
        if (alpha <= 0) remove();
    }

    @Override
    public void tickFading() {
        alpha *= collisionAnimProgress;
    }

    @Override
    public void /*? if >=1.21.9 {*//*extract(QuadParticleRenderState*//*?} else {*/render(com.mojang.blaze3d.vertex.VertexConsumer/*?}*/ h, Camera camera, float f) {
        Vec3 camPos = VersionUtil.camPos(camera);
        float x = (float) (Mth.lerp(f, this.xo, this.x) - camPos.x());
        float y = (float) (Mth.lerp(f, this.yo, this.y) - camPos.y());
        float z = (float) (Mth.lerp(f, this.zo, this.z) - camPos.z());

        Quaternionf quaternion = new Quaternionf(new AxisAngle4d(direction.get2DDataValue() * Mth.HALF_PI, 0, 1, 0));
        this.turnBackfaceFlipways(quaternion, new Vector3f(x, y, z));
        this.renderRotatedQuad(h, quaternion, x, y + quadSize, z, f);
    }
}
