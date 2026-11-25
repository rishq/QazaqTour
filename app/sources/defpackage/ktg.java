package defpackage;

import android.location.Location;
import ch.qos.logback.core.CoreConstants;
import com.qazaqtour.qazaqtour.ui.map.util.MapDisplayFragment;
import com.mapbox.bindgen.Expected;
import com.mapbox.common.FlushOperationResultCallback;
import com.mapbox.common.TelemetryUtilsResponseCallback;
import com.mapbox.common.module.cronet.LazyEngine;
import com.mapbox.maps.MapProvider;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.SourceDataLoaded;
import com.mapbox.maps.SourceDataLoadedCallback;
import com.mapbox.maps.module.telemetry.MapTelemetryImpl;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ktg implements ygc, Expected.Action, g8w, b5o, x3e, q96, nyq, SourceDataLoadedCallback, FlushOperationResultCallback, TelemetryUtilsResponseCallback {
    public final /* synthetic */ byte b;

    public /* synthetic */ ktg(nb4 nb4Var) {
        this.b = (byte) 25;
    }

    public static /* synthetic */ void c(int i, int i2, Object obj, Object obj2, Object obj3) {
        throw new IllegalStateException(("No parameter with index " + i + '+' + i2 + ((Object) " (name=") + obj + ((Object) " type=") + obj2 + ((Object) ") in ") + obj3).toString());
    }

    public static /* synthetic */ void i(Object obj, String str) {
        throw new zo6(str + obj);
    }

    public static /* synthetic */ void j(String str, float f) {
        throw new IllegalArgumentException(str + f);
    }

    public static /* synthetic */ void k(String str, Object obj, Object obj2) {
        throw new IllegalStateException((str + obj + obj2).toString());
    }

    public static /* synthetic */ void l(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalStateException((str + obj + obj2 + obj3 + obj4).toString());
    }

    public static /* synthetic */ void m(StringBuilder sb, Object obj, Object obj2) {
        sb.append('/');
        sb.append(obj);
        sb.append(' ');
        sb.append(obj2);
        throw new IllegalArgumentException(sb.toString().toString());
    }

    public static /* synthetic */ void o(Object obj, String str) {
        throw new zo6(str + obj);
    }

    public static /* synthetic */ void q(String str, Object obj, Object obj2) {
        throw new AssertionError(str + obj + obj2);
    }

    @Override // defpackage.q96
    public void accept(Object obj) {
        ((ExecutorService) obj).shutdown();
    }

    @Override // defpackage.x3e
    public Object apply(Object obj) {
        Throwable th = (Throwable) obj;
        switch (this.b) {
            case 14:
                th.getClass();
                break;
            default:
                th.getClass();
                break;
        }
        return y9a.b;
    }

    @Override // defpackage.ygc
    public void e(boolean z) {
        if (z) {
            AtomicBoolean atomicBoolean = r.a;
            synchronized (r.class) {
                Set set = qp6.a;
                if (set.contains(r.class)) {
                    return;
                }
                try {
                    if (r.a.getAndSet(true)) {
                        return;
                    }
                    y8c y8cVar = y8c.a;
                    if (s620.b()) {
                        r.a();
                    }
                    int i = o.a;
                    if (!set.contains(o.class)) {
                        try {
                            o.b.scheduleAtFixedRate(o.d, 0L, 500L, TimeUnit.MILLISECONDS);
                        } catch (Throwable th) {
                            qp6.a(o.class, th);
                        }
                    }
                } catch (Throwable th2) {
                    qp6.a(r.class, th2);
                }
            }
        }
    }

    @Override // defpackage.g8w
    public boolean g() {
        return false;
    }

    @Override // defpackage.b5o
    public void p(Exception exc) {
        LazyEngine.tryInstallFromGooglePlay$lambda$2(exc);
    }

    @Override // com.mapbox.bindgen.Expected.Action
    public void run(Object obj) {
        String str = (String) obj;
        switch (this.b) {
            case 10:
                str.getClass();
                MapboxLogger.logW("LayerNode", "Failed to add persistent layer: ".concat(str));
                break;
            default:
                str.getClass();
                MapboxLogger.logW("LayerNode", "Failed to add layer: ".concat(str));
                break;
        }
    }

    @Override // defpackage.nyq
    public boolean test(Object obj) {
        Location location = (Location) obj;
        location.getClass();
        if (location.getTime() - System.currentTimeMillis() <= CoreConstants.MILLIS_IN_ONE_DAY) {
            return true;
        }
        y.a("LocationSmoothingFilter", "Skipping location too far in the future: " + location.getTime());
        return false;
    }

    public /* synthetic */ ktg(byte b) {
        this.b = b;
    }

    @Override // com.mapbox.maps.SourceDataLoadedCallback
    public void run(SourceDataLoaded sourceDataLoaded) {
        MapDisplayFragment.setMapDebugging$lambda$0(sourceDataLoaded);
    }

    @Override // com.mapbox.common.FlushOperationResultCallback
    public void run(Expected expected) {
        switch (this.b) {
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                MapProvider.flushPendingEvents$lambda$1(expected);
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                MapProvider.flushPendingEvents$lambda$3(expected);
                break;
            default:
                MapTelemetryImpl.enableTelemetryCollection$lambda$3(expected);
                break;
        }
    }
}
