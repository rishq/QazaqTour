package com.mapbox.common;

import defpackage.jz4;
import defpackage.unh;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "hasForegroundService", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
public final class LifecycleService$getLifecycleState$3$1 extends unh implements Function1<Boolean, Unit> {
    final /* synthetic */ Function1<LifecycleState, Unit> $callback;
    final /* synthetic */ LifecycleService $this_runCatching;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LifecycleService$getLifecycleState$3$1(LifecycleService lifecycleService, Function1<? super LifecycleState, Unit> function1) {
        super(1);
        this.$this_runCatching = lifecycleService;
        this.$callback = function1;
    }

    public final void invoke(boolean z) {
        LifecycleService lifecycleService = this.$this_runCatching;
        if (z) {
            LifecycleState lifecycleState = LifecycleState.FOREGROUND;
            lifecycleService.updateLifecycleState(lifecycleState);
            this.$callback.invoke(lifecycleState);
            return;
        }
        Collection collectionValues = lifecycleService.registeredActivities.values();
        collectionValues.getClass();
        Collection<LifecycleService.ActivityState> collection = collectionValues;
        LifecycleService lifecycleService2 = this.$this_runCatching;
        ArrayList arrayList = new ArrayList(jz4.q(10, collection));
        for (LifecycleService.ActivityState activityState : collection) {
            activityState.getClass();
            arrayList.add(lifecycleService2.toLifecycleState(activityState));
        }
        LifecycleState[] lifecycleStateArr = {LifecycleState.FOREGROUND, LifecycleState.MOVING_FOREGROUND, LifecycleState.INACTIVE, LifecycleState.MOVING_BACKGROUND};
        for (int i = 0; i < 4; i++) {
            LifecycleState lifecycleState2 = lifecycleStateArr[i];
            if (arrayList.contains(lifecycleState2)) {
                this.$this_runCatching.updateLifecycleState(lifecycleState2);
                this.$callback.invoke(lifecycleState2);
                return;
            }
        }
        LifecycleService lifecycleService3 = this.$this_runCatching;
        LifecycleState lifecycleState3 = LifecycleState.BACKGROUND;
        lifecycleService3.updateLifecycleState(lifecycleState3);
        this.$callback.invoke(lifecycleState3);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Boolean) obj).booleanValue());
        return Unit.a;
    }
}
