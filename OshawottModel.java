package com.ltf.snowmammoth.entities.client.model;// Made with Blockbench 5.0.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.ltf.snowmammoth.entities.client.animation.OshawottAnimation;
import com.ltf.snowmammoth.world.entity.animal.oshawott.Oshawott;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;

public class OshawottModel<T extends Entity> extends HierarchicalModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation OSHAWOTT_LAYER = new ModelLayerLocation(new ResourceLocation("modid", "oshawott"), "main");
	private final ModelPart oshawott;
	private final ModelPart body;
	private final ModelPart torso;
	private final ModelPart head;
	private final ModelPart eyes;
	private final ModelPart eye_right;
	private final ModelPart highlight_right;
	private final ModelPart eyelid_right_cute;
	private final ModelPart eyelid_right;
	private final ModelPart eye_left;
	private final ModelPart highlight_left;
	private final ModelPart eyelid_left_cute;
	private final ModelPart eyelid_left;
	private final ModelPart mouth_open;
	private final ModelPart mouth_open_happy;
	private final ModelPart mouth_closed;
	private final ModelPart ear_right;
	private final ModelPart ear_left;
	private final ModelPart arm_right;
	private final ModelPart scalchop_hand;
	private final ModelPart arm_left;
	private final ModelPart scalchop_torso;
	private final ModelPart ruff_front_right;
	private final ModelPart ruff_front_left;
	private final ModelPart ruff_middle_right;
	private final ModelPart ruff_back_right;
	private final ModelPart ruff_middle_left;
	private final ModelPart ruff_back_left;
	private final ModelPart tail;
	private final ModelPart tail_bend;
	private final ModelPart leg_right;
	private final ModelPart foot_right;
	private final ModelPart toes_right;
	private final ModelPart leg_left;
	private final ModelPart foot_left;
	private final ModelPart toes_left;

	public OshawottModel(ModelPart root) {
		this.oshawott = root.getChild("oshawott");
		this.body = this.oshawott.getChild("body");
		this.torso = this.body.getChild("torso");
		this.head = this.torso.getChild("head");
		this.eyes = this.head.getChild("eyes");
		this.eye_right = this.eyes.getChild("eye_right");
		this.highlight_right = this.eye_right.getChild("highlight_right");
		this.eyelid_right_cute = this.eye_right.getChild("eyelid_right_cute");
		this.eyelid_right = this.eye_right.getChild("eyelid_right");
		this.eye_left = this.eyes.getChild("eye_left");
		this.highlight_left = this.eye_left.getChild("highlight_left");
		this.eyelid_left_cute = this.eye_left.getChild("eyelid_left_cute");
		this.eyelid_left = this.eye_left.getChild("eyelid_left");
		this.mouth_open = this.head.getChild("mouth_open");
		this.mouth_open_happy = this.head.getChild("mouth_open_happy");
		this.mouth_closed = this.head.getChild("mouth_closed");
		this.ear_right = this.head.getChild("ear_right");
		this.ear_left = this.head.getChild("ear_left");
		this.arm_right = this.torso.getChild("arm_right");
		this.scalchop_hand = this.arm_right.getChild("scalchop_hand");
		this.arm_left = this.torso.getChild("arm_left");
		this.scalchop_torso = this.torso.getChild("scalchop_torso");
		this.ruff_front_right = this.torso.getChild("ruff_front_right");
		this.ruff_front_left = this.torso.getChild("ruff_front_left");
		this.ruff_middle_right = this.torso.getChild("ruff_middle_right");
		this.ruff_back_right = this.torso.getChild("ruff_back_right");
		this.ruff_middle_left = this.torso.getChild("ruff_middle_left");
		this.ruff_back_left = this.torso.getChild("ruff_back_left");
		this.tail = this.torso.getChild("tail");
		this.tail_bend = this.tail.getChild("tail_bend");
		this.leg_right = this.body.getChild("leg_right");
		this.foot_right = this.leg_right.getChild("foot_right");
		this.toes_right = this.foot_right.getChild("toes_right");
		this.leg_left = this.body.getChild("leg_left");
		this.foot_left = this.leg_left.getChild("foot_left");
		this.toes_left = this.foot_left.getChild("toes_left");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition oshawott = partdefinition.addOrReplaceChild("oshawott", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition body = oshawott.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition torso = body.addOrReplaceChild("torso", CubeListBuilder.create().texOffs(0, 20).addBox(-4.5F, -6.0F, -4.5F, 9.0F, 6.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(27, 30).addBox(-3.5F, -9.0F, -4.0F, 7.0F, 3.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(0, 34).addBox(-3.0F, -11.0F, -3.5F, 6.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -1.75F, 0.25F));

		PartDefinition head = torso.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-6.0F, -10.0F, -5.25F, 12.0F, 10.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(46, 22).addBox(-2.0F, -5.75F, -6.25F, 4.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -8.75F, -0.5F));

		PartDefinition eyes = head.addOrReplaceChild("eyes", CubeListBuilder.create(), PartPose.offset(0.0F, 10.25F, 0.0F));

		PartDefinition eye_right = eyes.addOrReplaceChild("eye_right", CubeListBuilder.create().texOffs(0, 47).addBox(-1.0F, -0.9F, 0.24F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.25F)), PartPose.offset(-4.0F, -15.1F, -5.25F));

		PartDefinition highlight_right = eye_right.addOrReplaceChild("highlight_right", CubeListBuilder.create().texOffs(4, 47).addBox(-4.45F, -17.2F, -5.17F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.1F)), PartPose.offset(4.25F, 16.5F, 5.25F));

		PartDefinition eyelid_right_cute = eye_right.addOrReplaceChild("eyelid_right_cute", CubeListBuilder.create().texOffs(0, 50).addBox(-1.0F, -0.9F, -0.28F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.25F)), PartPose.offset(0.0F, 0.0F, 0.6F));

		PartDefinition eyelid_right = eye_right.addOrReplaceChild("eyelid_right", CubeListBuilder.create().texOffs(4, 53).addBox(-0.5F, -0.9F, -0.28F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.25F)), PartPose.offset(-0.5F, 0.0F, 0.6F));

		PartDefinition eye_left = eyes.addOrReplaceChild("eye_left", CubeListBuilder.create().texOffs(6, 47).mirror().addBox(-1.0F, -0.9F, 0.24F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.25F)).mirror(false), PartPose.offset(4.0F, -15.1F, -5.25F));

		PartDefinition highlight_left = eye_left.addOrReplaceChild("highlight_left", CubeListBuilder.create().texOffs(10, 47).mirror().addBox(3.45F, -17.2F, -5.17F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.1F)).mirror(false), PartPose.offset(-4.25F, 16.5F, 5.25F));

		PartDefinition eyelid_left_cute = eye_left.addOrReplaceChild("eyelid_left_cute", CubeListBuilder.create().texOffs(0, 53).mirror().addBox(-1.0F, -0.9F, -0.28F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.25F)).mirror(false), PartPose.offset(0.0F, 0.0F, 0.6F));

		PartDefinition eyelid_left = eye_left.addOrReplaceChild("eyelid_left", CubeListBuilder.create().texOffs(4, 50).mirror().addBox(-1.5F, -0.9F, -0.28F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.25F)).mirror(false), PartPose.offset(0.5F, 0.0F, 0.6F));

		PartDefinition mouth_open = head.addOrReplaceChild("mouth_open", CubeListBuilder.create().texOffs(28, 45).mirror().addBox(-2.0F, -1.0F, 0.0F, 4.0F, 2.0F, 0.0F, new CubeDeformation(0.02F)).mirror(false), PartPose.offset(0.0F, -1.25F, -5.15F));

		PartDefinition mouth_open_happy = head.addOrReplaceChild("mouth_open_happy", CubeListBuilder.create().texOffs(0, 61).mirror().addBox(-2.0F, -1.0F, 0.0F, 4.0F, 2.0F, 0.0F, new CubeDeformation(0.02F)).mirror(false)
		.texOffs(0, 59).mirror().addBox(-2.0F, -2.0F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.04F)).mirror(false), PartPose.offset(0.0F, -1.25F, -5.15F));

		PartDefinition mouth_open_happy_r1 = mouth_open_happy.addOrReplaceChild("mouth_open_happy_r1", CubeListBuilder.create().texOffs(0, 60).mirror().addBox(-1.0F, -1.0F, -5.25F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.03F)).mirror(false), PartPose.offsetAndRotation(2.0F, -1.0F, 5.25F, 0.0F, 0.0F, -0.7854F));

		PartDefinition mouth_open_happy_r2 = mouth_open_happy.addOrReplaceChild("mouth_open_happy_r2", CubeListBuilder.create().texOffs(2, 60).addBox(0.0F, -1.0F, -5.25F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.03F)), PartPose.offsetAndRotation(-2.0F, -1.0F, 5.25F, 0.0F, 0.0F, 0.7854F));

		PartDefinition mouth_closed = head.addOrReplaceChild("mouth_closed", CubeListBuilder.create().texOffs(38, 45).mirror().addBox(-1.5F, -1.0F, 0.0F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.01F)).mirror(false), PartPose.offset(0.0F, -1.25F, -5.25F));

		PartDefinition ear_right = head.addOrReplaceChild("ear_right", CubeListBuilder.create().texOffs(46, 17).addBox(-2.0F, -2.0F, -1.0F, 4.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.15F, -9.25F, -0.25F, 0.0F, -0.0873F, -0.7854F));

		PartDefinition ear_left = head.addOrReplaceChild("ear_left", CubeListBuilder.create().texOffs(46, 12).addBox(-2.0F, -2.0F, -1.0F, 4.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.15F, -9.25F, -0.25F, 0.0F, 0.0873F, 0.7854F));

		PartDefinition arm_right = torso.addOrReplaceChild("arm_right", CubeListBuilder.create().texOffs(0, 42).addBox(-5.0F, 0.0F, -1.5F, 5.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(-3.5F, -7.9F, -0.75F));

		PartDefinition scalchop_hand = arm_right.addOrReplaceChild("scalchop_hand", CubeListBuilder.create().texOffs(13, 42).addBox(-0.5F, -0.5F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(15, 46).addBox(-3.5F, -0.5F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(-6.5F, 1.0F, 0.0F));

		PartDefinition arm_left = torso.addOrReplaceChild("arm_left", CubeListBuilder.create().texOffs(32, 40).addBox(0.0F, 0.0F, -1.5F, 5.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(3.5F, -7.9F, -0.75F));

		PartDefinition scalchop_torso = torso.addOrReplaceChild("scalchop_torso", CubeListBuilder.create().texOffs(34, 6).addBox(-2.5F, -3.5F, -0.5F, 5.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 8).addBox(-1.0F, -0.5F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -1.75F, -4.75F));

		PartDefinition ruff_front_right = torso.addOrReplaceChild("ruff_front_right", CubeListBuilder.create().texOffs(46, 26).addBox(-1.5F, -1.0F, -1.0F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.35F, -8.0F, -3.75F, 0.0F, 0.1745F, 0.0F));

		PartDefinition ruff_front_left = torso.addOrReplaceChild("ruff_front_left", CubeListBuilder.create().texOffs(45, 0).addBox(-1.5F, -1.0F, -1.0F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.35F, -8.0F, -3.75F, 0.0F, -0.1745F, 0.0F));

		PartDefinition ruff_middle_right = torso.addOrReplaceChild("ruff_middle_right", CubeListBuilder.create().texOffs(46, 6).addBox(-1.5F, -1.0F, -1.5F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.25F, -8.0F, -0.9F, 0.0F, 0.0F, 0.0873F));

		PartDefinition ruff_back_right = torso.addOrReplaceChild("ruff_back_right", CubeListBuilder.create().texOffs(0, 4).addBox(-1.5F, -1.0F, -1.0F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.35F, -8.0F, 3.0F, 0.0F, -0.1745F, 0.0F));

		PartDefinition ruff_middle_left = torso.addOrReplaceChild("ruff_middle_left", CubeListBuilder.create().texOffs(44, 41).addBox(-0.5F, -1.0F, -1.5F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.25F, -8.0F, -0.9F, 0.0F, 0.0F, -0.0873F));

		PartDefinition ruff_back_left = torso.addOrReplaceChild("ruff_back_left", CubeListBuilder.create().texOffs(0, 0).addBox(-1.5F, -1.0F, -1.0F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.35F, -8.0F, 3.0F, 0.0F, 0.1745F, 0.0F));

		PartDefinition tail = torso.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(29, 25).addBox(-3.0F, 0.0F, 0.0F, 6.0F, 0.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -1.25F, 3.5F));

		PartDefinition tail_bend = tail.addOrReplaceChild("tail_bend", CubeListBuilder.create().texOffs(29, 20).addBox(-3.0F, 0.0F, 0.0F, 6.0F, 0.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 5.0F));

		PartDefinition leg_right = body.addOrReplaceChild("leg_right", CubeListBuilder.create().texOffs(0, 24).addBox(-1.0F, -0.75F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.25F, -1.75F, 0.25F));

		PartDefinition foot_right = leg_right.addOrReplaceChild("foot_right", CubeListBuilder.create().texOffs(16, 42).addBox(-1.5F, 0.0F, -1.75F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.75F, 0.0F));

		PartDefinition toes_right = foot_right.addOrReplaceChild("toes_right", CubeListBuilder.create().texOffs(48, 30).addBox(-1.5F, -1.0F, -2.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 1.0F, -1.75F));

		PartDefinition leg_left = body.addOrReplaceChild("leg_left", CubeListBuilder.create().texOffs(0, 20).addBox(-1.0F, -0.75F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(2.25F, -1.75F, 0.25F));

		PartDefinition foot_left = leg_left.addOrReplaceChild("foot_left", CubeListBuilder.create().texOffs(34, 1).addBox(-1.5F, 0.0F, -1.75F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.75F, 0.0F));

		PartDefinition toes_left = foot_left.addOrReplaceChild("toes_left", CubeListBuilder.create().texOffs(18, 34).addBox(-1.5F, -1.0F, -2.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 1.0F, -1.75F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.root().getAllParts().forEach(ModelPart::resetPose);
		this.applyHeadRotation(netHeadYaw, headPitch);

		this.animateWalk(OshawottAnimation.walk, limbSwing, limbSwingAmount, 2.0F, 2.5F);
		this.animate(((Oshawott)entity).idleAnimationState, OshawottAnimation.ground, ageInTicks, 1.0F);
		this.animate(((Oshawott)entity).attackAnimationState, OshawottAnimation.hit, ageInTicks, 1.0F);

	}

	private void applyHeadRotation(float pNetHeadYaw, float pHeadPitch) {
		pNetHeadYaw = Mth.clamp(pNetHeadYaw, -30.0F, 30.0F);
		pHeadPitch = Mth.clamp(pHeadPitch, -25.0F, 45.0F);


		this.head.yRot = pNetHeadYaw * ((float)Math.PI / 180F);
		this.head.xRot = pHeadPitch * ((float)Math.PI / 180F);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		oshawott.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	@Override
	public ModelPart root() {
		return oshawott;
	}
}