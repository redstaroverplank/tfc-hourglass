package com.plank.tfchourglass.mixin;

import net.dries007.tfc.util.calendar.*;
import net.minecraft.server.level.ServerLevel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import static net.dries007.tfc.util.calendar.ServerCalendar.TIME_DESYNC_THRESHOLD;

@Mixin(ServerCalendar.class)
public abstract class ServerCalendarMixin extends Calendar implements ICalendar {

    @Inject(
            method = "onOverworldTick",
            at = @At("HEAD"),
            remap = false
    )
    private void onOverworldTick(ServerLevel level, CallbackInfo ci)
    {
        final long deltaWorldTime = (level.getDayTime() % ICalendar.TICKS_IN_DAY) - getCalendarDayTime();
        if (deltaWorldTime > TIME_DESYNC_THRESHOLD || deltaWorldTime < -TIME_DESYNC_THRESHOLD)
        {
            if (deltaWorldTime < 0) playerTicks -= deltaWorldTime;
            else playerTicks += deltaWorldTime;
        }
    }
}
