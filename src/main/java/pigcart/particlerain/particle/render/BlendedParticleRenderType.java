package pigcart.particlerain.particle.render;

//? if >=26.4 {
/*import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.CompareOp;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.renderer.pipeline.RenderPipelines;
import net.minecraft.client.renderer.pipeline.variant.ParticleRenderPipelineVariant;
import net.minecraft.client.renderer.texture.TextureAtlas;

public class BlendedParticleRenderType {

    public static final ParticleRenderPipelineVariant PIPELINE_VARIANT = new ParticleRenderPipelineVariant(
			"particlerain_blended",
            new ColorTargetState(BlendFunction.TRANSLUCENT),
            new DepthStencilState(CompareOp.GREATER_THAN, false),
            true,
            false
    );
    public static final SingleQuadParticle.Layer INSTANCE =
            new SingleQuadParticle.Layer(
                    true,
                    TextureAtlas.LOCATION_PARTICLES,
                    stage -> RenderPipelines.particle(
                            new RenderPipelines.ParticleParameters(PIPELINE_VARIANT, stage)
                    )
            );
}
*///?} elif >=26.3 {
/*import com.mojang.renderpearl.api.pipeline.*;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.texture.TextureAtlas;
import pigcart.particlerain.VersionUtil;

import static net.minecraft.client.renderer.RenderPipelines.PARTICLE_SNIPPET;

public class BlendedParticleRenderType {

    public static final RenderPipeline BLENDED_PARTICLE = RenderPipelines.register(
            RenderPipeline.builder(PARTICLE_SNIPPET)
                    .withLocation(VersionUtil.getId("pipeline/particle_blended"))
                    .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
                    .withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN, false))
                    .build()
    );
    public static final SingleQuadParticle.Layer INSTANCE =
            new SingleQuadParticle.Layer(true, TextureAtlas.LOCATION_PARTICLES, BLENDED_PARTICLE, RenderPipelines.OIT_PARTICLE);
}
*///?} elif >=1.21.9 {
/*import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.texture.TextureAtlas;
import pigcart.particlerain.VersionUtil;

import static net.minecraft.client.renderer.RenderPipelines.PARTICLE_SNIPPET;

public class BlendedParticleRenderType {

    public static final RenderPipeline BLENDED_PARTICLE = RenderPipelines.register(
            RenderPipeline.builder(PARTICLE_SNIPPET)
                    .withLocation(VersionUtil.getId("pipeline/particle_blended"))
                    //? >=26.1 {
                    /^.withColorTargetState(new com.mojang.blaze3d.pipeline.ColorTargetState(
                            BlendFunction.TRANSLUCENT))
                    .withDepthStencilState(new com.mojang.blaze3d.pipeline.DepthStencilState(
                            //~ if 26.1 'GREATER_THAN' -> 'LESS_THAN'
                            com.mojang.blaze3d.platform.CompareOp.GREATER_THAN, false))
                    ^///?} else {
                    .withBlend(BlendFunction.TRANSLUCENT)
                    .withDepthWrite(false)
                    //?}
                    .build()
    );
    public static final SingleQuadParticle.Layer INSTANCE =
            new SingleQuadParticle.Layer(true, TextureAtlas.LOCATION_PARTICLES, BLENDED_PARTICLE);
}

*///?} else if 1.21.1 {
/*import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureManager;

public class BlendedParticleRenderType {
    public static final ParticleRenderType INSTANCE = new ParticleRenderType() {
        @Override
        public BufferBuilder begin(Tesselator tesselator, TextureManager textureManager) {
            Minecraft.getInstance().gameRenderer.lightTexture().turnOnLightLayer();
            RenderSystem.enableDepthTest();
            RenderSystem.depthMask(false);
            RenderSystem.setShaderTexture(0, TextureAtlas.LOCATION_PARTICLES);
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            return tesselator.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.PARTICLE);
        }
    };
}
*///?} else if 1.20.1 {
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureManager;

public class BlendedParticleRenderType {
    public static final ParticleRenderType INSTANCE = new ParticleRenderType() {
        @Override
        public void begin(BufferBuilder bufferBuilder, TextureManager textureManager) {
            Minecraft.getInstance().gameRenderer.lightTexture().turnOnLightLayer(); // fixes black texture on item pickup
            RenderSystem.enableDepthTest(); // fixes xray flickering on item pickup
            RenderSystem.depthMask(false); // controls whether particles are blended together or masked out

            // identical to vanilla translucent particle
            RenderSystem.setShaderTexture(0, TextureAtlas.LOCATION_PARTICLES);
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            bufferBuilder.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.PARTICLE);
        }
        @Override
        public void end(Tesselator tessellator) {
            tessellator.end();
            // reset state
            RenderSystem.disableBlend();
            RenderSystem.depthMask(true);
        }
    };
}
//?}