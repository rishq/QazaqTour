package defpackage;

import android.media.AudioDescriptor;
import android.os.Handler;
import android.os.SystemClock;
import com.mapbox.bindgen.Expected;
import com.mapbox.common.geofencing.GeofencingError;
import com.mapbox.common.geofencing.GeofencingUtilsUserConsentResponseCallback;
import com.mapbox.maps.MapboxLogger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class r82 implements Expected.Action, GeofencingUtilsUserConsentResponseCallback, vpi, t3e {
    public final /* synthetic */ byte b;

    public /* synthetic */ r82(byte b) {
        this.b = b;
    }

    public static /* bridge */ /* synthetic */ AudioDescriptor e(Object obj) {
        return (AudioDescriptor) obj;
    }

    public static /* synthetic */ void g(int i) {
        throw new AssertionError(i);
    }

    public static /* synthetic */ void h(int i, int i2) {
        throw new IllegalArgumentException("Callable expects " + i + ((Object) " arguments, but ") + i2 + ((Object) " were provided."));
    }

    @Override // defpackage.t3e
    public Object apply(Object obj) {
        return ((c7c) obj).d().getClass().getSimpleName();
    }

    @Override // defpackage.vpi
    public void invoke(Object obj) {
        long jV;
        hpk hpkVar;
        q2b q2bVar;
        ds8 ds8Var;
        switch (this.b) {
            case 11:
                hl8 hl8Var = (hl8) obj;
                hpk hpkVar2 = hl8Var.b.n;
                if (hpkVar2 != null) {
                    id2 id2Var = hl8Var.a;
                    xd2 xd2Var = new xd2(id2Var.a, id2Var.b, id2Var.c, id2Var.d, id2Var.e, id2Var.f);
                    vd2 vd2Var = ((ipk) hpkVar2.c).g2;
                    Handler handler = vd2Var.a;
                    if (handler != null) {
                        handler.post(new od2(vd2Var, xd2Var, (byte) 0));
                        return;
                    }
                    return;
                }
                return;
            case 12:
                hl8 hl8Var2 = (hl8) obj;
                ll8 ll8Var = hl8Var2.b;
                if (hl8Var2 == ll8Var.j && ll8Var.n != null) {
                    il8 il8Var = ll8Var.p;
                    int i = il8Var.b;
                    if (i != -1) {
                        long j = ((id2) il8Var.e).f / i;
                        ge2 ge2Var = ll8Var.t;
                        ge2Var.getClass();
                        jV = va20.V(ge2Var.a.getSampleRate(), j);
                    } else {
                        jV = -9223372036854775807L;
                    }
                    long jElapsedRealtime = SystemClock.elapsedRealtime() - ll8Var.Z;
                    hpk hpkVar3 = ll8Var.n;
                    int i2 = ((id2) ll8Var.p.e).f;
                    long jC0 = va20.c0(jV);
                    vd2 vd2Var2 = ((ipk) hpkVar3.c).g2;
                    Handler handler2 = vd2Var2.a;
                    if (handler2 != null) {
                        handler2.post(new qd2(vd2Var2, i2, jC0, jElapsedRealtime, (byte) 0));
                        return;
                    }
                    return;
                }
                return;
            case 13:
            case 14:
            default:
                hpk hpkVar4 = ((fl8) obj).a.n;
                if (hpkVar4 != null) {
                    ipk ipkVar = (ipk) hpkVar4.c;
                    synchronized (ipkVar.b) {
                        ds8Var = ipkVar.t;
                        break;
                    }
                    if (ds8Var != null) {
                        ds8Var.f.getClass();
                        return;
                    }
                    return;
                }
                return;
            case 15:
                hl8 hl8Var3 = (hl8) obj;
                ll8 ll8Var2 = hl8Var3.b;
                if (hl8Var3 == ll8Var2.j && (hpkVar = ll8Var2.n) != null && ll8Var2.R && (q2bVar = ((ipk) hpkVar.c).I) != null) {
                    q2bVar.a();
                    return;
                }
                return;
            case 16:
                hl8 hl8Var4 = (hl8) obj;
                ll8 ll8Var3 = hl8Var4.b;
                if (hl8Var4 == ll8Var3.j && ll8Var3.P) {
                    ll8Var3.Q = true;
                    return;
                }
                return;
        }
    }

    @Override // com.mapbox.common.geofencing.GeofencingUtilsUserConsentResponseCallback
    public void run(Expected expected) {
        expected.getClass();
        GeofencingError geofencingError = (GeofencingError) expected.getError();
        if (geofencingError != null) {
            MapboxLogger.logW("GeofencingConsent", "Unable to set user consent: " + geofencingError.getType());
        }
    }

    @Override // com.mapbox.bindgen.Expected.Action
    public void run(Object obj) {
        String str = (String) obj;
        str.getClass();
        MapboxLogger.logE("AtmosphereStateApplier", "Failed to add atmosphere: ".concat(str));
    }
}
