package com.mapbox.common.location;

import defpackage.unh;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
public final class GoogleDeviceLocationProvider$getLastLocation$1$1$1$1 extends unh implements Function0<Unit> {
    final /* synthetic */ GetLocationCallback $callback;
    final /* synthetic */ android.location.Location $location;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleDeviceLocationProvider$getLastLocation$1$1$1$1(GetLocationCallback getLocationCallback, android.location.Location location) {
        super(0);
        this.$callback = getLocationCallback;
        this.$location = location;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m328invoke() {
        GetLocationCallback getLocationCallback = this.$callback;
        android.location.Location location = this.$location;
        location.getClass();
        getLocationCallback.run(LocationServiceUtils.toCommonLocation(location));
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m328invoke();
        return Unit.a;
    }
}
