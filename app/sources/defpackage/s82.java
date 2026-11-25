package defpackage;

import android.graphics.Point;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.core.impl.DeferrableSurface$SurfaceClosedException;
import androidx.media3.common.a;
import com.qazaqtour.qazaqtour.ui.map.util.MapDisplayFragment;
import com.qazaqtour.model.rpc.response.MapCollectionResponse;
import com.facebook.AccessToken;
import com.facebook.FacebookException;
import com.facebook.Profile;
import com.facebook.login.c;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.Value;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.QuerySourceFeaturesCallback;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class s82 implements Expected.Action, as8, rfq, QuerySourceFeaturesCallback, ink, uw3, d72 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ s82(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
    }

    @Override // defpackage.rfq
    public void a(Bundle bundle) {
        String str = (String) this.c;
        vhj vhjVar = (vhj) this.d;
        xi50 xi50Var = (xi50) this.e;
        String str2 = (String) this.f;
        un8 un8Var = vhjVar.b;
        q7c q7cVar = (q7c) xi50Var.c;
        if (bundle == null) {
            vhjVar.a(str);
            q7cVar.c();
            return;
        }
        String string = bundle.getString("com.facebook.platform.status.ERROR_TYPE");
        String string2 = bundle.getString("com.facebook.platform.status.ERROR_DESCRIPTION");
        if (string != null) {
            FacebookException facebookException = new FacebookException(string + ": " + ((Object) string2));
            if (!qp6.a.contains(vhjVar)) {
                try {
                    ScheduledExecutorService scheduledExecutorService = vhj.d;
                    Bundle bundleD = uhj.D(str);
                    bundleD.putString("2_result", c.ERROR.getLoggingValue());
                    bundleD.putString("5_error_message", facebookException.toString());
                    un8Var.C(bundleD, "fb_mobile_login_status_complete");
                } catch (Throwable th) {
                    qp6.a(vhjVar, th);
                }
            }
            q7cVar.c();
            return;
        }
        String string3 = bundle.getString("com.facebook.platform.extra.ACCESS_TOKEN");
        Date dateM = bb20.M(bundle, "com.facebook.platform.extra.EXPIRES_SECONDS_SINCE_EPOCH", new Date(0L));
        ArrayList<String> stringArrayList = bundle.getStringArrayList("com.facebook.platform.extra.PERMISSIONS");
        String string4 = bundle.getString("signed request");
        String string5 = bundle.getString("graph_domain");
        Date dateM2 = bb20.M(bundle, "com.facebook.platform.extra.EXTRA_DATA_ACCESS_EXPIRATION_TIME", new Date(0L));
        String strE = (string4 == null || string4.length() == 0) ? null : aij.E(string4);
        if (string3 == null || string3.length() == 0 || stringArrayList == null || stringArrayList.isEmpty() || strE == null || strE.length() == 0) {
            vhjVar.a(str);
            q7cVar.c();
            return;
        }
        AccessToken accessToken = new AccessToken(string3, str2, strE, stringArrayList, null, null, null, dateM, null, dateM2, string5);
        g7.g.I().u(accessToken, true);
        Parcelable.Creator<Profile> creator = Profile.CREATOR;
        rzi.I();
        if (!qp6.a.contains(vhjVar)) {
            try {
                ScheduledExecutorService scheduledExecutorService2 = vhj.d;
                Bundle bundleD2 = uhj.D(str);
                bundleD2.putString("2_result", c.SUCCESS.getLoggingValue());
                un8Var.C(bundleD2, "fb_mobile_login_status_complete");
            } catch (Throwable th2) {
                qp6.a(vhjVar, th2);
            }
        }
        if (accessToken.c.containsAll((Set) q7cVar.e)) {
            ((t8c) q7cVar.d).k2(accessToken, (Boolean) q7cVar.f);
        } else {
            q7cVar.c();
        }
    }

    @Override // defpackage.d72
    /* JADX INFO: renamed from: apply */
    public lpi mo567apply(Object obj) {
        u2y u2yVar = (u2y) this.d;
        CameraDevice cameraDevice = (CameraDevice) this.e;
        jqv jqvVar = (jqv) this.c;
        List list = (List) this.f;
        if (u2yVar.u.c) {
            Iterator it = u2yVar.b.k().iterator();
            while (it.hasNext()) {
                ((u2y) it.next()).i();
            }
        }
        u2yVar.k("start openCaptureSession");
        synchronized (u2yVar.a) {
            try {
                if (u2yVar.l) {
                    return new dfg(new CancellationException("Opener is disabled"), (byte) 1);
                }
                ftg ftgVar = u2yVar.b;
                synchronized (ftgVar.d) {
                    ((LinkedHashSet) ftgVar.g).add(u2yVar);
                }
                pxm pxmVar = new pxm();
                cameraDevice.getClass();
                n030 n030Var = new n030();
                cameraDevice.getClass();
                n030Var.b = cameraDevice;
                pxmVar.b = n030Var;
                ww3 ww3VarG = dl5.G(new s82((Object) u2yVar, (Object) list, (Object) pxmVar, (Object) jqvVar, (byte) 7));
                u2yVar.g = ww3VarG;
                j3h j3hVar = new j3h((Object) u2yVar, (byte) 18);
                ww3VarG.k(new b6e(ww3VarG, j3hVar, (byte) 0), pg9.b());
                return k4q.U(u2yVar.g);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0054  */
    @Override // defpackage.as8
    public cqs b(int i, gbz gbzVar, int[] iArr) {
        int i2;
        int i3;
        int i4;
        int i5;
        gbz gbzVar2 = gbzVar;
        yr8 yr8Var = (yr8) this.d;
        String str = (String) this.c;
        int[] iArr2 = (int[]) this.e;
        Point point = (Point) this.f;
        int i6 = iArr2[i];
        int i7 = point != null ? point.x : yr8Var.e;
        int i8 = point != null ? point.y : yr8Var.f;
        boolean z = yr8Var.h;
        if (i7 == Integer.MAX_VALUE || i8 == Integer.MAX_VALUE) {
            i2 = Integer.MAX_VALUE;
        } else {
            int i9 = Integer.MAX_VALUE;
            for (int i10 = 0; i10 < gbzVar2.a; i10++) {
                a aVar = gbzVar2.d[i10];
                int i11 = aVar.w;
                int i12 = aVar.x;
                if (i11 > 0 && i12 > 0) {
                    if (!z) {
                        i4 = i8;
                        i5 = i7;
                    } else if ((i11 > i12) != (i7 > i8)) {
                        i5 = i8;
                        i4 = i7;
                    } else {
                        i4 = i8;
                        i5 = i7;
                    }
                    int i13 = i11 * i4;
                    int i14 = i12 * i5;
                    Point point2 = i13 >= i14 ? new Point(i5, va20.g(i14, i11)) : new Point(va20.g(i13, i12), i4);
                    int i15 = aVar.w;
                    int i16 = i15 * i12;
                    if (i15 >= ((int) (point2.x * 0.98f)) && i12 >= ((int) (point2.y * 0.98f)) && i16 < i9) {
                        i9 = i16;
                    }
                }
            }
            i2 = i9;
        }
        nfg nfgVarS = sfg.s();
        int i17 = 0;
        while (i17 < gbzVar2.a) {
            a aVar2 = gbzVar2.d[i17];
            int i18 = aVar2.w;
            int i19 = (i18 == -1 || (i3 = aVar2.x) == -1) ? -1 : i18 * i3;
            nfgVarS.b(new cs8(i, gbzVar2, i17, yr8Var, iArr[i17], str, i6, i2 == Integer.MAX_VALUE || (i19 != -1 && i19 <= i2)));
            i17++;
            gbzVar2 = gbzVar;
        }
        return nfgVarS.g();
    }

    @Override // defpackage.ink
    public void e(smk smkVar) {
        sfk sfkVar = (sfk) this.d;
        String str = (String) this.c;
        cn1.h0(sfkVar.u.getMapBySlug(str, ((Boolean) this.e).booleanValue()).E(tvu.b).w(tvu.c).r(MapCollectionResponse.NONE), new aaj(1, smkVar, wmk.class, "onError", "onError(Ljava/lang/Throwable;)V", 0, (byte) 28), new ai((Object) sfkVar, this.f, (Object) smkVar, (Object) str, (byte) 27));
    }

    @Override // com.mapbox.bindgen.Expected.Action
    public void run(Object obj) {
        byte b = this.b;
        Object obj2 = this.f;
        Object obj3 = this.c;
        Object obj4 = this.e;
        Object obj5 = this.d;
        switch (b) {
            case 0:
                w82 w82Var = (w82) obj5;
                MapboxMap mapboxMap = (MapboxMap) obj4;
                String str = (String) obj3;
                Value value = (Value) obj2;
                String str2 = (String) obj;
                w82Var.getClass();
                mapboxMap.getClass();
                str.getClass();
                value.getClass();
                str2.getClass();
                if (!w82Var.c) {
                    Value valueValueOf = Value.valueOf((HashMap<String, Value>) new HashMap());
                    valueValueOf.getClass();
                    mapboxMap.setStyleAtmosphere(valueValueOf).onValue(new u82((Object) w82Var, mapboxMap, str, value, str2, (byte) 0)).onError(new t82(str, value, (byte) 1));
                } else {
                    MapboxLogger.logW("AtmosphereStateApplier", "Failed to set atmosphere property " + str + " as " + value + ": " + str2);
                }
                break;
            case 5:
                zwr zwrVar = (zwr) obj5;
                MapboxMap mapboxMap2 = (MapboxMap) obj4;
                String str3 = (String) obj3;
                Value value2 = (Value) obj2;
                String str4 = (String) obj;
                zwrVar.getClass();
                mapboxMap2.getClass();
                str3.getClass();
                value2.getClass();
                str4.getClass();
                if (!zwrVar.d) {
                    Value valueValueOf2 = Value.valueOf((HashMap<String, Value>) new HashMap());
                    valueValueOf2.getClass();
                    mapboxMap2.setStyleRain(valueValueOf2).onValue(new u82((Object) zwrVar, mapboxMap2, str3, value2, str4, (byte) 6)).onError(new t82(str3, value2, (byte) 4));
                } else {
                    MapboxLogger.logW("RainStateApplier", "Failed to set rain property " + str3 + " as " + value2 + ": " + str4);
                }
                break;
            default:
                brw brwVar = (brw) obj5;
                MapboxMap mapboxMap3 = (MapboxMap) obj4;
                String str5 = (String) obj3;
                Value value3 = (Value) obj2;
                String str6 = (String) obj;
                brwVar.getClass();
                mapboxMap3.getClass();
                str5.getClass();
                value3.getClass();
                str6.getClass();
                if (!brwVar.d) {
                    Value valueValueOf3 = Value.valueOf((HashMap<String, Value>) new HashMap());
                    valueValueOf3.getClass();
                    mapboxMap3.setStyleSnow(valueValueOf3).onValue(new u82((Object) brwVar, mapboxMap3, str5, value3, str6, (byte) 7)).onError(new t82(str5, value3, (byte) 7));
                } else {
                    MapboxLogger.logW("SnowStateApplier", "Failed to set snow property " + str5 + " as " + value3 + ": " + str6);
                }
                break;
        }
    }

    @Override // defpackage.uw3
    public Object u(tw3 tw3Var) {
        String str;
        u2y u2yVar = (u2y) this.d;
        List list = (List) this.e;
        pxm pxmVar = (pxm) this.c;
        jqv jqvVar = (jqv) this.f;
        synchronized (u2yVar.a) {
            try {
                synchronized (u2yVar.a) {
                    synchronized (u2yVar.a) {
                        try {
                            List list2 = u2yVar.j;
                            if (list2 != null) {
                                Iterator it = list2.iterator();
                                while (it.hasNext()) {
                                    ((bt8) it.next()).b();
                                }
                                u2yVar.j = null;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (!list.isEmpty()) {
                        int i = 0;
                        do {
                            try {
                                ((bt8) list.get(i)).d();
                                i++;
                            } catch (DeferrableSurface$SurfaceClosedException e) {
                                for (int i2 = i - 1; i2 >= 0; i2--) {
                                    ((bt8) list.get(i2)).b();
                                }
                                throw e;
                            }
                        } while (i < list.size());
                    }
                    u2yVar.j = list;
                }
                oo3.D("The openCaptureSessionCompleter can only set once!", u2yVar.h == null);
                u2yVar.h = tw3Var;
                try {
                    ((CameraDevice) ((n030) pxmVar.b).b).createCaptureSession(jqvVar.a.a);
                    str = "openCaptureSession[session=" + u2yVar + "]";
                } catch (CameraAccessException e2) {
                    throw new CameraAccessExceptionCompat(e2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return str;
    }

    public /* synthetic */ s82(Object obj, String str, Serializable serializable, Object obj2, byte b) {
        this.b = b;
        this.d = obj;
        this.c = str;
        this.e = serializable;
        this.f = obj2;
    }

    public /* synthetic */ s82(String str, Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.c = str;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
    }

    @Override // com.mapbox.maps.QuerySourceFeaturesCallback
    public void run(Expected expected) {
        MapDisplayFragment.querySelectFeature$lambda$0$0((String) this.c, (String) this.d, (MapDisplayFragment) this.e, (k9d) this.f, expected);
    }
}
