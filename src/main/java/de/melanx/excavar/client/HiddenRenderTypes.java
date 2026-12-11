package de.melanx.excavar.client;

import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.CompareOp;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import net.minecraft.client.renderer.pipeline.RenderPipelines;
import net.minecraft.client.renderer.pipeline.variant.LineRenderPipelineVariant;
import net.minecraft.client.renderer.rendertype.LayeringTransform;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;

public class HiddenRenderTypes {

    public static final LineRenderPipelineVariant HIDDEN_RENDER_PIPELINE = new LineRenderPipelineVariant(
            "excavar_hidden_outlines",
            new ColorTargetState(BlendFunction.TRANSLUCENT),
            new DepthStencilState(CompareOp.LESS_THAN, false, 0, 0),
            false
    );

    public static final RenderType HIDDEN_OUTLINES = RenderType.create(
            "excavar_hidden_outlines",
            RenderSetup.nonOitBuilder(RenderPipelines.lines(new RenderPipelines.LinesParameters(HIDDEN_RENDER_PIPELINE, null)))
                    .setLayeringTransform(LayeringTransform.VIEW_OFFSET_Z_LAYERING)
                    .createRenderSetup()
    );
}
