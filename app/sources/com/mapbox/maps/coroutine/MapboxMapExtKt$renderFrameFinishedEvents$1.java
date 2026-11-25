package com.mapbox.maps.coroutine;

import com.mapbox.common.Cancelable;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.NativeObserver;
import defpackage.acr;
import defpackage.hzg;
import defpackage.k530;
import defpackage.lwx;
import defpackage.pf8;
import defpackage.v4e;
import defpackage.vo6;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lacr;", "Lcom/mapbox/maps/RenderFrameFinished;", "", "<anonymous>", "(Lacr;)V"}, k = 3, mv = {1, 7, 1})
@pf8(c = "com.mapbox.maps.coroutine.MapboxMapExtKt$renderFrameFinishedEvents$1", f = "MapboxMapExt.kt", l = {402}, m = "invokeSuspend")
public final class MapboxMapExtKt$renderFrameFinishedEvents$1 extends lwx implements Function2<acr, Continuation<? super Unit>, Object> {
    final /* synthetic */ MapboxMap $this_renderFrameFinishedEvents;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapboxMapExtKt$renderFrameFinishedEvents$1(MapboxMap mapboxMap, Continuation<? super MapboxMapExtKt$renderFrameFinishedEvents$1> continuation) {
        super(2, continuation);
        this.$this_renderFrameFinishedEvents = mapboxMap;
    }

    @Override // defpackage.x23
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MapboxMapExtKt$renderFrameFinishedEvents$1 mapboxMapExtKt$renderFrameFinishedEvents$1 = new MapboxMapExtKt$renderFrameFinishedEvents$1(this.$this_renderFrameFinishedEvents, continuation);
        mapboxMapExtKt$renderFrameFinishedEvents$1.L$0 = obj;
        return mapboxMapExtKt$renderFrameFinishedEvents$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(acr acrVar, Continuation<? super Unit> continuation) {
        return ((MapboxMapExtKt$renderFrameFinishedEvents$1) create(acrVar, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            hzg.W(obj);
            acr acrVar = (acr) this.L$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(NativeObserver.subscribeRenderFrameFinished$default(this.$this_renderFrameFinishedEvents.getNativeObserver(), new a(acrVar), new MapboxMapExtKt$renderFrameFinishedEvents$1$cancelable$2(acrVar.getChannel()), null, 4, null));
            this.label = 1;
            if (hzg.f(acrVar, anonymousClass1, this) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
    }

    /* JADX INFO: renamed from: com.mapbox.maps.coroutine.MapboxMapExtKt$renderFrameFinishedEvents$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class AnonymousClass1 extends v4e implements Function0<Unit> {
        public AnonymousClass1(Object obj) {
            super(0, obj, Cancelable.class, "cancel", "cancel()V", 0);
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m361invoke() {
            ((Cancelable) this.receiver).cancel();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m361invoke();
            return Unit.a;
        }
    }
}
