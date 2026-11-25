package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.location.Location;
import android.os.Looper;
import android.os.WorkSource;
import com.google.android.gms.common.Feature;
import com.google.android.gms.location.CurrentLocationRequest;
import com.google.android.gms.location.DeviceOrientationRequest;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LastLocationRequest;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class lu40 extends k1f implements FusedLocationProviderClient {
    public static final fi1 b = new fi1("LocationServices.API", new qc40((byte) 0), new rh1());
    public static final Object c = new Object();
    public static Object d;

    public lu40(Context context) {
        super(context, null, b, oh1.a0, j1f.c);
    }

    public final Task c(LocationRequest locationRequest, tpi tpiVar) {
        rc2 rc2Var = new rc2(this, tpiVar, iyu.e);
        s39 s39Var = new s39((Object) rc2Var, (Object) locationRequest, (byte) 27);
        zps zpsVarA = aqs.a();
        zpsVarA.a = s39Var;
        zpsVarA.b = rc2Var;
        zpsVarA.c = tpiVar;
        zpsVarA.d = (short) 2435;
        return doRegisterEventListener(zpsVarA.a());
    }

    public final Task d(LocationRequest locationRequest, tpi tpiVar) {
        rc2 rc2Var = new rc2(this, tpiVar, s7x.b);
        ne20 ne20Var = new ne20(rc2Var, locationRequest, (byte) 12);
        zps zpsVarA = aqs.a();
        zpsVarA.a = ne20Var;
        zpsVarA.b = rc2Var;
        zpsVarA.c = tpiVar;
        zpsVarA.d = (short) 2436;
        return doRegisterEventListener(zpsVarA.a());
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task flushLocations() {
        fey feyVarBuilder = gey.builder();
        feyVarBuilder.a = dbu.c;
        feyVarBuilder.d = (short) 2422;
        return doWrite(feyVarBuilder.a());
    }

    @Override // defpackage.k1f
    public final String getApiFallbackAttributionTag(Context context) {
        return null;
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task getCurrentLocation(int i, h74 h74Var) {
        d8j.X(i);
        CurrentLocationRequest currentLocationRequest = new CurrentLocationRequest(10000L, 0, i, Long.MAX_VALUE, false, 0, new WorkSource(null), null);
        if (h74Var != null) {
            cn1.o("cancellationToken may not be already canceled", !((s740) h74Var).a.isComplete());
        }
        fey feyVarBuilder = gey.builder();
        feyVarBuilder.a = new k930((Object) currentLocationRequest, (Object) h74Var, (byte) 26);
        feyVarBuilder.d = (short) 2415;
        Task taskDoRead = doRead(feyVarBuilder.a());
        if (h74Var == null) {
            return taskDoRead;
        }
        hey heyVar = new hey(h74Var);
        taskDoRead.continueWith(new fe20(heyVar, (byte) 7));
        return heyVar.a;
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task getLastLocation(LastLocationRequest lastLocationRequest) {
        fey feyVarBuilder = gey.builder();
        feyVarBuilder.a = new fe20(lastLocationRequest, (byte) 6);
        feyVarBuilder.d = (short) 2414;
        feyVarBuilder.c = new Feature[]{ov60.c};
        return doRead(feyVarBuilder.a());
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task getLocationAvailability() {
        fey feyVarBuilder = gey.builder();
        feyVarBuilder.a = qyx.c;
        feyVarBuilder.d = (short) 2416;
        return doRead(feyVarBuilder.a());
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task removeDeviceOrientationUpdates(fb9 fb9Var) {
        o41.s(null, fb9.class.getSimpleName());
        throw null;
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task removeLocationUpdates(PendingIntent pendingIntent) {
        fey feyVarBuilder = gey.builder();
        feyVarBuilder.a = new w030(pendingIntent, (byte) 8);
        feyVarBuilder.d = (short) 2418;
        return doWrite(feyVarBuilder.a());
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task requestDeviceOrientationUpdates(DeviceOrientationRequest deviceOrientationRequest, fb9 fb9Var, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            cn1.y(looper, "invalid null looper");
        }
        o41.q(looper, null, fb9.class.getSimpleName());
        throw null;
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task requestLocationUpdates(LocationRequest locationRequest, PendingIntent pendingIntent) {
        fey feyVarBuilder = gey.builder();
        feyVarBuilder.a = new z930(pendingIntent, locationRequest, (byte) 26);
        feyVarBuilder.d = (short) 2417;
        return doWrite(feyVarBuilder.a());
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task setMockLocation(Location location) {
        cn1.p(location != null);
        fey feyVarBuilder = gey.builder();
        feyVarBuilder.a = new ug10(location, (byte) 6);
        feyVarBuilder.d = (short) 2421;
        return doWrite(feyVarBuilder.a());
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task setMockMode(boolean z) {
        synchronized (c) {
            try {
                if (!z) {
                    Object obj = d;
                    if (obj != null) {
                        d = null;
                        return doUnregisterEventListener(o41.s(obj, "Object"), 2420).continueWith(pg9.g, iyu.d);
                    }
                } else if (d == null) {
                    Object obj2 = new Object();
                    d = obj2;
                    zps zpsVarA = aqs.a();
                    zpsVarA.a = wku.c;
                    zpsVarA.b = xpu.c;
                    zpsVarA.c = o41.q(Looper.getMainLooper(), obj2, "Object");
                    zpsVarA.d = (short) 2420;
                    return doRegisterEventListener(zpsVarA.a());
                }
                return Tasks.d(null);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task requestDeviceOrientationUpdates(DeviceOrientationRequest deviceOrientationRequest, Executor executor, fb9 fb9Var) {
        o41.r(null, fb9.class.getSimpleName(), executor);
        throw null;
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task removeLocationUpdates(v8j v8jVar) {
        return doUnregisterEventListener(o41.s(v8jVar, v8j.class.getSimpleName()), 2418).continueWith(pg9.f, kmu.c);
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task requestLocationUpdates(LocationRequest locationRequest, v8j v8jVar, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            cn1.y(looper, "invalid null looper");
        }
        return d(locationRequest, o41.q(looper, v8jVar, v8j.class.getSimpleName()));
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task removeLocationUpdates(u9j u9jVar) {
        return doUnregisterEventListener(o41.s(u9jVar, u9j.class.getSimpleName()), 2418).continueWith(og9.e, sju.c);
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task requestLocationUpdates(LocationRequest locationRequest, u9j u9jVar, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            cn1.y(looper, "invalid null looper");
        }
        return c(locationRequest, o41.q(looper, u9jVar, u9j.class.getSimpleName()));
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task getLastLocation() {
        fey feyVarBuilder = gey.builder();
        feyVarBuilder.a = usu.d;
        feyVarBuilder.d = (short) 2414;
        return doRead(feyVarBuilder.a());
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task requestLocationUpdates(LocationRequest locationRequest, Executor executor, v8j v8jVar) {
        return d(locationRequest, o41.r(v8jVar, v8j.class.getSimpleName(), executor));
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task requestLocationUpdates(LocationRequest locationRequest, Executor executor, u9j u9jVar) {
        return c(locationRequest, o41.r(u9jVar, u9j.class.getSimpleName(), executor));
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task getCurrentLocation(CurrentLocationRequest currentLocationRequest, h74 h74Var) {
        if (h74Var != null) {
            cn1.o("cancellationToken may not be already canceled", !((s740) h74Var).a.isComplete());
        }
        fey feyVarBuilder = gey.builder();
        feyVarBuilder.a = new k930((Object) currentLocationRequest, (Object) h74Var, (byte) 26);
        feyVarBuilder.d = (short) 2415;
        Task taskDoRead = doRead(feyVarBuilder.a());
        if (h74Var == null) {
            return taskDoRead;
        }
        hey heyVar = new hey(h74Var);
        taskDoRead.continueWith(new fe20(heyVar, (byte) 7));
        return heyVar.a;
    }
}
