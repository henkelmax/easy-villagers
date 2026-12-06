package de.maxhenkel.easyvillagers.blocks.tileentity.render;

import de.maxhenkel.easyvillagers.EasyVillagersMod;
import de.maxhenkel.easyvillagers.blocks.tileentity.FakeWorldTileentity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.phys.Vec3;

public abstract class BlockRendererBase<T extends FakeWorldTileentity, S extends BlockEntityRenderState> implements BlockEntityRenderer<T, S> {

    protected static final Minecraft minecraft = Minecraft.getInstance();
    protected EntityModelSet entityModelSet;

    public BlockRendererBase(EntityModelSet entityModelSet) {
        this.entityModelSet = entityModelSet;
    }

    public static EntityRendererProvider.Context createEntityRenderer() {
        return new EntityRendererProvider.Context(
                minecraft.getEntityRenderDispatcher(),
                minecraft.getBlockModelResolver(),
                minecraft.getItemModelResolver(),
                minecraft.getMapRenderer(),
                minecraft.getResourceManager(),
                minecraft.getEntityModels(),
                minecraft.getEntityRenderDispatcher().equipmentAssets,
                minecraft.getAtlasManager(),
                minecraft.font,
                minecraft.playerSkinRenderCache(),
                minecraft.getPalettedTextureManager()
        );
    }

    @Override
    public boolean shouldRender(T blockEntity, Vec3 cameraPosition) {
        return EasyVillagersMod.CLIENT_CONFIG.renderBlockContents.get() && BlockEntityRenderer.super.shouldRender(blockEntity, cameraPosition);
    }

    @Override
    public int getViewDistance() {
        return EasyVillagersMod.CLIENT_CONFIG.blockRenderDistance.get();
    }
}
