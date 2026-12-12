package pigcart.particlerain.compat;

import net.irisshaders.iris.api.v0.IrisApi;
import pigcart.particlerain.VersionUtil;
import pigcart.particlerain.particle.render.BlendedParticleRenderType;

public class IrisCompat {
    public static boolean shadersEnabled() {
        return irisLoaded() && IrisApi.getInstance().isShaderPackInUse();

    }
    public static boolean irisLoaded() {
        //~ if forge 'iris' -> 'oculus'
        return VersionUtil.isModLoaded("iris");
    }
    public static void registerRenderPipelines() {
        //? if >=1.21.9 {
        /*if (irisLoaded()) {
            IrisApi.getInstance().assignPipeline(
                    //? if >=26.4 {
                    /^net.minecraft.client.renderer.pipeline.RenderPipelines.particle(
                            new net.minecraft.client.renderer.pipeline.RenderPipelines.ParticleParameters(
                                    BlendedParticleRenderType.PIPELINE_VARIANT, null)),
                    ^///?} else {
                    BlendedParticleRenderType.BLENDED_PARTICLE,
                    //?}
                    net.irisshaders.iris.api.v0.IrisProgram.PARTICLES_TRANSLUCENT
            );
        }
        *///?}
    }
}
