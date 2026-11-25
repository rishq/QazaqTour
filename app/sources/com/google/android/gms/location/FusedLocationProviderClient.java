package com.google.android.gms.location;

import android.app.PendingIntent;
import android.location.Location;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import defpackage.fb9;
import defpackage.gjf;
import defpackage.h74;
import defpackage.ti1;
import defpackage.u9j;
import defpackage.v8j;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public interface FusedLocationProviderClient extends gjf {

    @Deprecated
    public static final String KEY_MOCK_LOCATION = "mockLocation";

    @Deprecated
    public static final String KEY_VERTICAL_ACCURACY = "verticalAccuracy";

    Task<Void> flushLocations();

    @Override // defpackage.gjf
    /* synthetic */ ti1 getApiKey();

    Task<Location> getCurrentLocation(int i, h74 h74Var);

    Task<Location> getCurrentLocation(CurrentLocationRequest currentLocationRequest, h74 h74Var);

    Task<Location> getLastLocation();

    Task<Location> getLastLocation(LastLocationRequest lastLocationRequest);

    Task<LocationAvailability> getLocationAvailability();

    @Deprecated
    Task<Void> removeDeviceOrientationUpdates(fb9 fb9Var);

    Task<Void> removeLocationUpdates(PendingIntent pendingIntent);

    Task<Void> removeLocationUpdates(u9j u9jVar);

    Task<Void> removeLocationUpdates(v8j v8jVar);

    @Deprecated
    Task<Void> requestDeviceOrientationUpdates(DeviceOrientationRequest deviceOrientationRequest, fb9 fb9Var, Looper looper);

    @Deprecated
    Task<Void> requestDeviceOrientationUpdates(DeviceOrientationRequest deviceOrientationRequest, Executor executor, fb9 fb9Var);

    Task<Void> requestLocationUpdates(LocationRequest locationRequest, PendingIntent pendingIntent);

    Task<Void> requestLocationUpdates(LocationRequest locationRequest, Executor executor, u9j u9jVar);

    Task<Void> requestLocationUpdates(LocationRequest locationRequest, Executor executor, v8j v8jVar);

    Task<Void> requestLocationUpdates(LocationRequest locationRequest, u9j u9jVar, Looper looper);

    Task<Void> requestLocationUpdates(LocationRequest locationRequest, v8j v8jVar, Looper looper);

    Task<Void> setMockLocation(Location location);

    Task<Void> setMockMode(boolean z);
}
