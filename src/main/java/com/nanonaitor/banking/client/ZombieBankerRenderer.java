package com.nanonaitor.banking.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.nanonaitor.banking.BankingVillagers;
import net.minecraft.client.model.ZombieVillagerModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ZombieVillagerRenderer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.layers.VillagerProfessionLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.monster.ZombieVillager;

/** Renders banker clothes without interpreting their villager hat pixels as zombie geometry. */
public final class ZombieBankerRenderer extends ZombieVillagerRenderer {
    public ZombieBankerRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.layers.removeIf(layer -> layer instanceof VillagerProfessionLayer<?, ?>);
        this.addLayer(new HatlessBankerClothes(this));
    }

    private static final class HatlessBankerClothes
            extends RenderLayer<ZombieVillager, ZombieVillagerModel<ZombieVillager>> {
        private static final ResourceLocation TEXTURE = new ResourceLocation(
                BankingVillagers.ID,
                "textures/entity/zombie_villager/profession/banker.png"
        );

        private HatlessBankerClothes(ZombieBankerRenderer renderer) {
            super(renderer);
        }

        @Override
        public void render(PoseStack poseStack, MultiBufferSource buffers, int packedLight,
                           ZombieVillager zombie, float limbSwing, float limbSwingAmount,
                           float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
            if (zombie.isInvisible()) {
                return;
            }

            ZombieVillagerModel<ZombieVillager> model = this.getParentModel();
            model.hatVisible(false);
            renderColoredCutoutModel(model, TEXTURE, poseStack, buffers, packedLight, zombie,
                    1.0F, 1.0F, 1.0F);
            model.hatVisible(true);
        }
    }
}
