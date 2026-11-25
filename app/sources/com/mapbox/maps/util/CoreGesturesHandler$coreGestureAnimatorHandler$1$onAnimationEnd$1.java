package com.mapbox.maps.util;

import defpackage.unh;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
public final class CoreGesturesHandler$coreGestureAnimatorHandler$1$onAnimationEnd$1 extends unh implements Function0<Unit> {
    final /* synthetic */ CoreGesturesHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoreGesturesHandler$coreGestureAnimatorHandler$1$onAnimationEnd$1(CoreGesturesHandler coreGesturesHandler) {
        super(0);
        this.this$0 = coreGesturesHandler;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m385invoke() {
        this.this$0.gestureAnimationStarted = false;
        if (this.this$0.isSetCenterAltitudeModeNeeded()) {
            this.this$0.mapCameraManagerDelegate.setCenterAltitudeMode(this.this$0.cachedCenterAltitudeMode);
        }
        this.this$0.mapTransformDelegate.setGestureInProgress(false);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m385invoke();
        return Unit.a;
    }
}
