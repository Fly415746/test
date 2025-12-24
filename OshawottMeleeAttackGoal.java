package com.ltf.snowmammoth.entities.ai.goal;

import com.ltf.snowmammoth.world.entity.animal.oshawott.Oshawott;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;

public class OshawottMeleeAttackGoal extends MeleeAttackGoal {

    private  final Oshawott oshawott;

    private int ticksBeforeDamage = 16;
    private int ticksUnitiNextDamage = 20;
    private boolean isCountingDownToNextDamage = false;

    public OshawottMeleeAttackGoal(PathfinderMob pMob, double pSpeedModifier, boolean pFollowingTargetEvenIfNotSeen) {
        super(pMob, pSpeedModifier, pFollowingTargetEvenIfNotSeen);
        oshawott = ((Oshawott) pMob);
    }


    @Override
    public void start() {
        super.start();
        ticksBeforeDamage = 15;
        ticksUnitiNextDamage = 20;
        oshawott.attackAnimationTimeout = 20;
    }


    @Override
    public void stop() {
        oshawott.setAttacking(false);
        super.stop();
    }


    @Override
    public void tick() {
        super.tick();
        if(isCountingDownToNextDamage){
            this.ticksUnitiNextDamage = Math.max(this.ticksUnitiNextDamage - 1, 0);
            oshawott.attackAnimationTimeout = Math.max(this.ticksUnitiNextDamage - 1, 0);
        }
    }

    protected void resetAttackCooldown(){
        oshawott.attackAnimationTimeout = 20;
        this.ticksUnitiNextDamage = 20;
        oshawott.attackAnimationState.stop();

    }
//判断是否到了扣血帧
    protected boolean shouldDealDamageNow(){
        return this.ticksUnitiNextDamage <= 0;
    }
//开始播放攻击动画判断
    protected boolean isTimeToStartAttackAnimation(){
        return this.ticksUnitiNextDamage <= ticksBeforeDamage;
    }
//基础距离判断
    private boolean isEnemtWithinAttackDistance(LivingEntity pEnemy, double pDishtToEnemySqr){
        return pDishtToEnemySqr <= this.getAttackReachSqr(pEnemy);
    }

    protected void performAttack(LivingEntity pEnemy){
        this.mob.doHurtTarget(pEnemy);//产生伤害
        this.resetAttackCooldown();//重置CD
    }

    protected void checkAndPerformAttack(LivingEntity pEnemy, double pDistToEnemySqr) {
        // 1. 判断敌人是否在攻击距离内
        if (isEnemtWithinAttackDistance(pEnemy, pDistToEnemySqr)) {
            // 1.1 伤害判定 —— 是否已到可造成伤害的时机
            if (shouldDealDamageNow()) {
                // 确保攻击时头部朝向敌人
                this.mob.getLookControl().setLookAt(pEnemy.getX(), pEnemy.getEyeY(), pEnemy.getZ());
                // 执行实际的攻击动作
                performAttack(pEnemy);
            }

            // 1.2 动画判定 —— 是否已到可开始播放攻击动画的时机
            isCountingDownToNextDamage = true; // 开启倒计时开关
            if (isTimeToStartAttackAnimation()) {
                oshawott.setAttacking(true); // 通知模型层：开始播放“正在攻击”动画
            }
        } else {
            // 2. 如果敌人跑远了，重置所有攻击相关状态
            resetAttackCooldown(); // 重置攻击冷却时间（下次攻击前需等待）
            isCountingDownToNextDamage = false;
            oshawott.setAttacking(false); // 停止播放攻击动画
            oshawott.attackAnimationTimeout = 0; // 清空动画超时计数器
        }
    }
}
