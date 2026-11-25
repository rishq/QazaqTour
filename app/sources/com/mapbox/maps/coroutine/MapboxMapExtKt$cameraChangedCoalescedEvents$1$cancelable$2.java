package com.mapbox.maps.coroutine;

import defpackage.xp;
import defpackage.yiv;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
public /* synthetic */ class MapboxMapExtKt$cameraChangedCoalescedEvents$1$cancelable$2 extends xp implements Function0<Unit> {
    public MapboxMapExtKt$cameraChangedCoalescedEvents$1$cancelable$2(Object obj) {
        super(0, obj, yiv.class, "close", "close(Ljava/lang/Throwable;)Z", 8);
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m350invoke() {
        ((yiv) this.receiver).close(null);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m350invoke();
        return Unit.a;
    }
}
