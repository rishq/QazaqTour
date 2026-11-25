package com.mapbox.maps.coroutine;

import com.mapbox.maps.CameraOptions;
import defpackage.al6;
import defpackage.ect;
import defpackage.gct;
import defpackage.v4e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
public /* synthetic */ class MapCameraManagerDelegateExtKt$awaitCameraForCoordinates$2$1 extends v4e implements Function1<CameraOptions, Unit> {
    public MapCameraManagerDelegateExtKt$awaitCameraForCoordinates$2$1(Object obj) {
        super(1, obj, al6.class, "resume", "resume(Lkotlin/coroutines/Continuation;Ljava/lang/Object;)V", 1);
    }

    public final void invoke(CameraOptions cameraOptions) {
        cameraOptions.getClass();
        Continuation continuation = (Continuation) this.receiver;
        ect ectVar = gct.c;
        continuation.resumeWith(cameraOptions);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((CameraOptions) obj);
        return Unit.a;
    }
}
