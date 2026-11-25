package com.mapbox.maps;

import com.mapbox.common.Cancelable;
import defpackage.unh;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/mapbox/common/Cancelable;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
public final class NativeObserver$subscribeStyleLoaded$resubscriber$1 extends unh implements Function0<Cancelable> {
    final /* synthetic */ StyleLoadedCallback $styleLoadedCallback;
    final /* synthetic */ NativeObserver this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeObserver$subscribeStyleLoaded$resubscriber$1(NativeObserver nativeObserver, StyleLoadedCallback styleLoadedCallback) {
        super(0);
        this.this$0 = nativeObserver;
        this.$styleLoadedCallback = styleLoadedCallback;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Cancelable invoke() {
        return this.this$0.observable.subscribe(this.$styleLoadedCallback);
    }
}
