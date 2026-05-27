package com.supermartijn642.core.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.world.item.ItemDisplayContext;

/**
 * Created 05/10/2025 by SuperMartijn642
 */
public class MutableCustomItemRendererContext implements CustomItemRenderer.RenderContext{

    private ItemDisplayContext displayContext;
    private PoseStack poseStack;
    private int packedLight, packedOverlay;

    MutableCustomItemRendererContext(){
    }

    public void set(ItemDisplayContext displayContext, PoseStack poseStack, int packedLight, int packedOverlay){
        this.displayContext = displayContext;
        this.poseStack = poseStack;
        this.packedLight = packedLight;
        this.packedOverlay = packedOverlay;
    }

    @Override
    public ItemDisplayContext displayContext(){
        return this.displayContext;
    }

    @Override
    public PoseStack poseStack(){
        return this.poseStack;
    }

    @Override
    public int packedLight(){
        return this.packedLight;
    }

    @Override
    public int packedBreakingOverlay(){
        return this.packedOverlay;
    }
}
