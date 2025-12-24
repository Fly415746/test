package com.ltf.snowmammoth.world.entity.animal.oshawott;

import com.ltf.snowmammoth.entities.ai.goal.OshawottMeleeAttackGoal;
import com.ltf.snowmammoth.sounds.OshawottSoundEvents;
import com.ltf.snowmammoth.world.entity.EntityTypeRegister;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.TimeUtil;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.goal.target.ResetUniversalAngerTargetGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.Bee;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import org.jetbrains.annotations.Nullable;


import java.util.UUID;
import java.util.function.Predicate;

public class Oshawott extends Animal implements NeutralMob {

    private static final EntityDataAccessor<Boolean> ATTACKING = SynchedEntityData.defineId(Oshawott.class, EntityDataSerializers.BOOLEAN);

    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState attackAnimationState = new AnimationState();
    private int idleAnimationTimeout = 0;
    public int attackAnimationTimeout = 0;

    private static final UniformInt PERSISTENT_ANGER_TIME = TimeUtil.rangeOfSeconds(20, 39);
    private int remainingPersistentAngerTime;
    @javax.annotation.Nullable
    private UUID persistentAngerTarget;




    public Oshawott(EntityType<? extends Animal> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Animal.createLivingAttributes()
                // ===== 生存能力 =====
                .add(Attributes.MAX_HEALTH, 20.0D) // 生命值：20 (10颗心)，
                .add(Attributes.ARMOR, 5.0D)      // 盔甲值：5 (2.5颗心)
                .add(Attributes.ARMOR_TOUGHNESS, 2.0D) // 盔甲韧性

                // ===== 战斗属性 =====
                .add(Attributes.ATTACK_DAMAGE, 5.0D)   // 攻击伤害：5 (2.5颗心)
                .add(Attributes.ATTACK_KNOCKBACK, 0.5D) // 攻击击退：0.5 (打飞一点点)
                .add(Attributes.ATTACK_SPEED, 2.0D)    // 攻击速度：2.0 (每秒2次)

                // ===== 机动性 =====
                .add(Attributes.MOVEMENT_SPEED, 0.3F)  // 移动速度：0.3 (比玩家稍快)
                .add(Attributes.FOLLOW_RANGE, 32.0D)   // 追踪距离：32格

                // ===== 控制抗性 =====

                .add(Attributes.KNOCKBACK_RESISTANCE, 0.0D);
    }

    @Override
    public void baseTick() {
        super.tick();

        //仅在客户端处理动画
        if (this.level().isClientSide){
            setupAnimationState();
        }
        if (!this.level().isClientSide) {
            this.updatePersistentAnger((ServerLevel)this.level(), true);
        }
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this)); // 游泳能力
        this.goalSelector.addGoal(1, new OshawottMeleeAttackGoal(this, 2.0D, true));
        this.goalSelector.addGoal(1, new OshawottPanicGoal());
        this.goalSelector.addGoal(2, new AvoidEntityGoal<>(this, Bee.class, 8.0F, 2.5D, 2.5D));
        this.goalSelector.addGoal(4, new BreedGoal(this, 1.15D));
        this.goalSelector.addGoal(5, new TemptGoal(this, 1.5D, Ingredient.of(Items.COD), false));
        this.goalSelector.addGoal(6, new FollowParentGoal(this, 1.1D));
        this.goalSelector.addGoal(7, new MoveToBlockGoal(this, 1.0D, 12) {
            @Override
            protected boolean isValidTarget(LevelReader pLevel, BlockPos pPos) {
                return pLevel.getBlockState(pPos.above()).isAir() &&
                        pLevel.getFluidState(pPos).is(FluidTags.WATER);
            }

            @Override
            public boolean canUse(){
                return !Oshawott.this.isAngry() && super.canUse();
            }
        });
        this.goalSelector.addGoal(8, new WaterAvoidingRandomStrollGoal(this, 1.0D));
        this.goalSelector.addGoal(9, new LookAtPlayerGoal(this, Player.class, 6.0F));
        this.goalSelector.addGoal(10, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(0, new OshawottHurtByTargetGoal());
        this.targetSelector.addGoal(1, new OshawottAttackPlayersGoal());
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, 10, true, false, this::isAngryAt));
        this.targetSelector.addGoal(3, new ResetUniversalAngerTargetGoal<>(this, false));
    }

    @Override
    public boolean isFood(ItemStack pStack) {
        return pStack.is(Items.COD) ||        // 鳕鱼
                pStack.is(Items.SALMON) ||     // 鲑鱼
                pStack.is(Items.PUFFERFISH) || // 河豚
                pStack.is(Items.TROPICAL_FISH); // 热带鱼
    }


    @Override
    protected @Nullable SoundEvent getAmbientSound() {
        return OshawottSoundEvents.Oshawott_AMBIENT.get();
    }

    @Override
    protected @Nullable SoundEvent getHurtSound(DamageSource pDamageSource) {
        return OshawottSoundEvents.Oshawott_HURT.get();
    }

    @Override
    protected @Nullable SoundEvent getDeathSound() {
        return OshawottSoundEvents.Oshawott_DEATH.get();
    }

    @Override
    public boolean doHurtTarget(Entity pEntity) {
        this.playSound(OshawottSoundEvents.Oshawott_ATTACK.get(),1.0F,1.0F);
        return super.doHurtTarget(pEntity);
    }

    @Override
    public @Nullable AgeableMob getBreedOffspring(ServerLevel pLevel, AgeableMob pOtherParent) {
        return EntityTypeRegister.OSHAWOTT.get().create(pLevel);
    }

    @Override
    public int getRemainingPersistentAngerTime() {
        return this.remainingPersistentAngerTime;
    }

    @Override
    public void setRemainingPersistentAngerTime(int pRemainingPersistentAngerTime) {
        this.remainingPersistentAngerTime = pRemainingPersistentAngerTime;

    }

    @Override
    public @Nullable UUID getPersistentAngerTarget() {
        return this.persistentAngerTarget;
    }

    @Override
    public void setPersistentAngerTarget(@Nullable UUID pPersistentAngerTarget) {
        this.persistentAngerTarget = pPersistentAngerTarget;
    }

    @Override
    public void startPersistentAngerTimer() {
        this.setRemainingPersistentAngerTime(PERSISTENT_ANGER_TIME.sample(this.random));

    }

    public void readAdditionalSaveData(CompoundTag pCompound) {
        super.readAdditionalSaveData(pCompound);
        this.readPersistentAngerSaveData(this.level(), pCompound);
    }

    public void addAdditionalSaveData(CompoundTag pCompound) {
        super.addAdditionalSaveData(pCompound);
        this.addPersistentAngerSaveData(pCompound);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(ATTACKING, false); // 默认不攻击
    }

    public void setAttacking(boolean attacking) {
        this.entityData.set(ATTACKING, attacking);
    }

    public boolean isAttacking() {
        return this.entityData.get(ATTACKING);
    }

    private void setupAnimationState() {
        // --- 闲逛动画逻辑 ---
        if (this.idleAnimationTimeout <= 0) {
            // 随机决定下一次闲逛的时间（例如4-6秒后）
            this.idleAnimationTimeout = 0;
            this.idleAnimationState.start(this.tickCount);
        } else {
            --this.idleAnimationTimeout;
        }

        // --- 攻击动画逻辑 ---
        // 如果服务端告诉我们"正在攻击" 且 计时器归零
        if (this.isAttacking() && attackAnimationTimeout <= 0) {
            attackAnimationState.stop(); // 防抖：先停再开
            attackAnimationTimeout = 20; // 这里的20必须和Blockbench动画长度一致
            attackAnimationState.start(this.tickCount);
        }

        if (this.isAttacking() && attackAnimationTimeout > 0) {
            --this.attackAnimationTimeout;
        }

        // 如果服务端说"停止攻击"，强制打断动画
        if (!this.isAttacking()) {
            attackAnimationState.stop();
            attackAnimationTimeout = 0;
        }
    }

    protected void updateWalkAnimation(float pPartialTick) {
        float f;
        if (this.getPose() == Pose.STANDING) {
            f = Math.min(pPartialTick * 6.0F, 1.0F);
        } else {
            f = 0.0F;
        }

        this.walkAnimation.update(f, 0.2F);
    }

    class OshawottAttackPlayersGoal extends NearestAttackableTargetGoal<Player> {
        public OshawottAttackPlayersGoal() {
            super(Oshawott.this, Player.class, 20, true, true, (Predicate<LivingEntity>)null);
        }

        /**
         * Returns whether execution should begin. You can also read and cache any state necessary for execution in this
         * method as well.
         */
        public boolean canUse() {
            if (Oshawott.this.isBaby()) {
                return false;
            } else {
                if (super.canUse()) {
                    for(Oshawott Oshawott : Oshawott.this.level().getEntitiesOfClass(Oshawott.class, Oshawott.this.getBoundingBox().inflate(8.0D, 4.0D, 8.0D))) {
                        if (Oshawott.isBaby()) {
                            return true;
                        }
                    }
                }

                return false;
            }
        }

        protected double getFollowDistance() {
            return super.getFollowDistance() * 0.5D;
        }
    }
    class OshawottHurtByTargetGoal extends HurtByTargetGoal {
        public OshawottHurtByTargetGoal() {
            super(Oshawott.this);
        }

        /**
         * Execute a one shot task or start executing a continuous task
         */
        public void start() {
            super.start();
            if (Oshawott.this.isBaby()) {
                this.alertOthers();
                this.stop();
            }

        }

        protected void alertOther(Mob pMob, LivingEntity pTarget) {
            if (pMob instanceof Oshawott && !pMob.isBaby()) {
                super.alertOther(pMob, pTarget);
            }

        }
    }
    class OshawottPanicGoal extends PanicGoal {
        public OshawottPanicGoal() {
            super(Oshawott.this, 2.0D);
        }

        protected boolean shouldPanic() {
            return this.mob.getLastHurtByMob() != null && this.mob.isBaby() || this.mob.isOnFire();
        }
    }
}
