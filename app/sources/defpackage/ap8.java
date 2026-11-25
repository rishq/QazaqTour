package defpackage;

import android.content.Context;
import com.mapbox.bindgen.Expected;
import com.mapbox.common.location.AccuracyLevel;
import com.mapbox.common.location.DeviceLocationProvider;
import com.mapbox.common.location.IntervalSettings;
import com.mapbox.common.location.LocationError;
import com.mapbox.common.location.LocationErrorCode;
import com.mapbox.common.location.LocationProviderRequest;
import com.mapbox.common.location.LocationService;
import com.mapbox.common.location.LocationServiceFactory;
import com.mapbox.maps.MapboxLogger;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.f;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ap8 implements paj {
    public final w8j a;
    public final zhf b;
    public final LocationError c;
    public final e6x d;
    public final e1s e;
    public final ycd f;
    public final ConcurrentHashMap g;

    public ap8(Context context) {
        ycd ycdVarT;
        context.getClass();
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        w8j w8jVar = new w8j(applicationContext);
        LocationService orCreate = LocationServiceFactory.getOrCreate();
        orCreate.getClass();
        pi9 pi9Var = pi9.a;
        zhf zhfVar = boj.a.e;
        zhfVar.getClass();
        this.a = w8jVar;
        this.b = zhfVar;
        mj6 mj6VarJ = al6.J(f.d(ln1.f(), zhfVar));
        this.d = al6.O(opr.COURSE);
        this.e = oo3.T(a930.p(new ym7(this, null, (byte) 17)), mj6VarJ, new t4x(0L, 0L));
        this.g = new ConcurrentHashMap();
        Expected<LocationError, DeviceLocationProvider> deviceLocationProvider = orCreate.getDeviceLocationProvider(new LocationProviderRequest.Builder().accuracy(AccuracyLevel.HIGH).interval(new IntervalSettings.Builder().minimumInterval(1000L).interval(1000L).build()).displacement(Float.valueOf(0.1f)).build());
        if (deviceLocationProvider.isValue()) {
            Context applicationContext2 = context.getApplicationContext();
            DeviceLocationProvider value = deviceLocationProvider.getValue();
            value.getClass();
            ycdVarT = oo3.T(a930.p(new so8(applicationContext2, value, this, (Continuation) null)), mj6VarJ, new t4x(0L, 0L));
        } else {
            LocationError error = deviceLocationProvider.getError();
            error.getClass();
            MapboxLogger.logE("MapboxLocationProvider", "LocationService error: " + error);
            this.c = new LocationError(LocationErrorCode.NOT_AVAILABLE, "LiveTrackingClient not available");
            ycdVarT = w9a.b;
        }
        this.f = ycdVarT;
    }

    @Override // defpackage.paj
    public final void a(b9j b9jVar) {
        m7h m7hVar = (m7h) this.g.remove(b9jVar);
        if (m7hVar != null) {
            m7hVar.a(null);
        }
    }

    @Override // defpackage.paj
    public final void b(b9j b9jVar) {
        LocationError locationError = this.c;
        if (locationError != null) {
            if (b9jVar.d != null) {
                MapboxLogger.logW("LocationPuckManager", "Location error: " + locationError);
                return;
            }
            return;
        }
        m7h m7hVar = (m7h) this.g.put(b9jVar, ln1.f0(al6.J(f.d(cn3.h(), this.b)), null, null, new qs((Object) this, (Object) b9jVar, (Continuation) null, (byte) 17), 3));
        if (m7hVar != null) {
            m7hVar.a(null);
        }
    }
}
