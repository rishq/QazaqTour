package com.mapbox.common.location;

import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import com.mapbox.common.MapboxCommonLogger;
import defpackage.unh;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
public final class GoogleDeviceLocationProvider$getLastLocation$1$1 extends unh implements Function0<Unit> {
    final /* synthetic */ GetLocationCallback $callback;
    final /* synthetic */ BaseDeviceLocationProvider.LocationCancelable $cancelable;
    final /* synthetic */ Task<android.location.Location> $it;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleDeviceLocationProvider$getLastLocation$1$1(Task<android.location.Location> task, BaseDeviceLocationProvider.LocationCancelable locationCancelable, GetLocationCallback getLocationCallback) {
        super(0);
        this.$it = task;
        this.$cancelable = locationCancelable;
        this.$callback = getLocationCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(BaseDeviceLocationProvider.LocationCancelable locationCancelable, GetLocationCallback getLocationCallback, android.location.Location location) {
        locationCancelable.getClass();
        getLocationCallback.getClass();
        locationCancelable.invokeIfNotCanceled(new GoogleDeviceLocationProvider$getLastLocation$1$1$1$1(getLocationCallback, location));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$1(BaseDeviceLocationProvider.LocationCancelable locationCancelable, GetLocationCallback getLocationCallback) {
        locationCancelable.getClass();
        getLocationCallback.getClass();
        locationCancelable.invokeIfNotCanceled(new GoogleDeviceLocationProvider$getLastLocation$1$1$2$1(getLocationCallback));
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m327invoke() {
        final android.location.Location result;
        if (this.$it.isCanceled()) {
            MapboxCommonLogger.INSTANCE.logW$common_release("GoogleDeviceLocationProvider", "The operation to get last location from GoogleFusedLocationProvider was cancelled.");
            return;
        }
        if (!this.$it.isSuccessful() || (result = this.$it.getResult()) == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            final BaseDeviceLocationProvider.LocationCancelable locationCancelable = this.$cancelable;
            final GetLocationCallback getLocationCallback = this.$callback;
            handler.post(new Runnable() { // from class: com.mapbox.common.location.b
                @Override // java.lang.Runnable
                public final void run() {
                    GoogleDeviceLocationProvider$getLastLocation$1$1.invoke$lambda$1(locationCancelable, getLocationCallback);
                }
            });
            return;
        }
        Handler handler2 = new Handler(Looper.getMainLooper());
        final BaseDeviceLocationProvider.LocationCancelable locationCancelable2 = this.$cancelable;
        final GetLocationCallback getLocationCallback2 = this.$callback;
        handler2.post(new Runnable() { // from class: com.mapbox.common.location.a
            @Override // java.lang.Runnable
            public final void run() {
                GoogleDeviceLocationProvider$getLastLocation$1$1.invoke$lambda$0(locationCancelable2, getLocationCallback2, result);
            }
        });
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m327invoke();
        return Unit.a;
    }
}
