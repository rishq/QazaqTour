package defpackage;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import androidx.media3.common.ParserException;
import com.alltrails.feature.trip.assistant.ui.TripAssistantActivity;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.util.zzbb;
import com.google.android.gms.internal.ads.zzbtn;
import com.google.android.gms.location.ActivityTransitionRequest;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import io.ktor.http.ContentType;
import io.ktor.sse.ServerSentEventKt;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class f000 implements kox, OnCompleteListener, iys, rr30, v040, i33, wx50, zu40, c660, a350, ka50, or50, s750, w570 {
    public static f000 e;
    public final /* synthetic */ byte b;
    public Object c;
    public Object d;

    public f000(Context context, xo60 xo60Var) {
        this.b = (byte) 14;
        gj gjVar = new gj();
        try {
            br00.b(context);
            gjVar.c = br00.a().c(hs3.e).a("PLAY_BILLING_LIBRARY", new zaa("proto"), new kdw((byte) 17));
        } catch (Throwable unused) {
            gjVar.b = true;
        }
        this.d = gjVar;
        this.c = xo60Var;
    }

    public Enum A(Object obj) throws GeneralSecurityException {
        Enum r1 = (Enum) ((Map) this.d).get(obj);
        if (r1 != null) {
            return r1;
        }
        throw new GeneralSecurityException("Unable to convert object enum: ".concat(String.valueOf(obj)));
    }

    public void B(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        ((ConcurrentHashMap) this.c).put(str, str2);
    }

    public void C(wl60 wl60Var) {
        ((List) this.c).add(wl60Var);
    }

    public void D(hn60 hn60Var, int i) {
        try {
            wo60 wo60Var = (wo60) ((xo60) this.c).i();
            wo60Var.b();
            xo60.v((xo60) wo60Var.c, i);
            this.c = (xo60) wo60Var.a();
            z(hn60Var);
        } catch (Throwable th) {
            tq40.i("BillingLogger", "Unable to log.", th);
        }
    }

    public Object F(Enum r2) throws GeneralSecurityException {
        Object obj = ((Map) this.c).get(r2);
        if (obj != null) {
            return obj;
        }
        throw new GeneralSecurityException("Unable to convert proto enum: ".concat(String.valueOf(r2)));
    }

    public xl60 G() {
        return new xl60((List) this.c, (List) this.d);
    }

    public void H(fp50 fp50Var) {
        B("aai", fp50Var.w);
        B("request_id", fp50Var.n0);
        B("ad_format", fp50.a(fp50Var.b));
    }

    public void I(hn60 hn60Var, int i, long j) {
        try {
            wo60 wo60Var = (wo60) ((xo60) this.c).i();
            wo60Var.b();
            xo60.v((xo60) wo60Var.c, i);
            xo60 xo60Var = (xo60) wo60Var.a();
            this.c = xo60Var;
            if (j != 0) {
                wo60 wo60Var2 = (wo60) xo60Var.i();
                wo60Var2.b();
                xo60.x((xo60) wo60Var2.c, j);
                xo60Var = (xo60) wo60Var2.a();
            }
            W(hn60Var, xo60Var);
        } catch (Throwable th) {
            tq40.i("BillingLogger", "Unable to log.", th);
        }
    }

    public void J(Object obj, String str) throws IOException {
        boolean zCommit;
        String str2 = (String) this.c;
        SharedPreferences sharedPreferences = (SharedPreferences) this.d;
        if (obj instanceof String) {
            zCommit = sharedPreferences.edit().putString(str, (String) obj).commit();
        } else if (obj instanceof Long) {
            zCommit = sharedPreferences.edit().putLong(str, ((Long) obj).longValue()).commit();
        } else {
            if (!(obj instanceof Boolean)) {
                if (obj instanceof Integer) {
                    zCommit = sharedPreferences.edit().putInt(str, ((Integer) obj).intValue()).commit();
                } else {
                    Log.e("GpidLifecycleSPHandler", "Unexpected object class " + String.valueOf(obj.getClass()) + " for app " + str2);
                }
                k530.n(u.j("Failed to store ", str, " for app ", str2));
            }
            zCommit = sharedPreferences.edit().putBoolean(str, ((Boolean) obj).booleanValue()).commit();
        }
        if (zCommit) {
            return;
        }
        k530.n(u.j("Failed to store ", str, " for app ", str2));
    }

    public void K(hn60 hn60Var, long j, boolean z) {
        try {
            cn60 cn60Var = (cn60) hn60Var.i();
            qp60 qp60Var = (qp60) hn60Var.u().i();
            qp60Var.b();
            bq60.t((bq60) qp60Var.c, z);
            cn60Var.b();
            hn60.y((hn60) cn60Var.c, (bq60) qp60Var.a());
            hn60 hn60Var2 = (hn60) cn60Var.a();
            xo60 xo60Var = (xo60) this.c;
            if (j != 0) {
                wo60 wo60Var = (wo60) xo60Var.i();
                wo60Var.b();
                xo60.x((xo60) wo60Var.c, j);
                xo60Var = (xo60) wo60Var.a();
            }
            W(hn60Var2, xo60Var);
        } catch (Throwable th) {
            tq40.i("BillingLogger", "Unable to log.", th);
        }
    }

    public void L(String str) throws IOException {
        if (((SharedPreferences) this.d).edit().remove(str).commit()) {
            return;
        }
        k530.n(u.j("Failed to remove ", str, " for app ", (String) this.c));
    }

    public void M(hn60 hn60Var, int i, long j, boolean z) {
        try {
            wo60 wo60Var = (wo60) ((xo60) this.c).i();
            wo60Var.b();
            xo60.v((xo60) wo60Var.c, i);
            this.c = (xo60) wo60Var.a();
            cn60 cn60Var = (cn60) hn60Var.i();
            qp60 qp60Var = (qp60) hn60Var.u().i();
            qp60Var.b();
            bq60.t((bq60) qp60Var.c, z);
            cn60Var.b();
            hn60.y((hn60) cn60Var.c, (bq60) qp60Var.a());
            hn60 hn60Var2 = (hn60) cn60Var.a();
            xo60 xo60Var = (xo60) this.c;
            if (j != 0) {
                wo60 wo60Var2 = (wo60) xo60Var.i();
                wo60Var2.b();
                xo60.x((xo60) wo60Var2.c, j);
                xo60Var = (xo60) wo60Var2.a();
            }
            W(hn60Var2, xo60Var);
        } catch (Throwable th) {
            tq40.i("BillingLogger", "Unable to log.", th);
        }
    }

    public void N(wn60 wn60Var, int i) {
        try {
            wo60 wo60Var = (wo60) ((xo60) this.c).i();
            wo60Var.b();
            xo60.v((xo60) wo60Var.c, i);
            xo60 xo60Var = (xo60) wo60Var.a();
            this.c = xo60Var;
            try {
                X(wn60Var, xo60Var);
            } catch (Throwable th) {
                tq40.i("BillingLogger", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            tq40.i("BillingLogger", "Unable to log.", th2);
        }
    }

    public void O(String str) {
        try {
            ((gt40) this.c).b("onError", new JSONObject().put(ContentType.Message.TYPE, str).put("action", (String) this.d));
        } catch (JSONException e2) {
            zvz.U("Error occurred while dispatching error event.", e2);
        }
    }

    public void P(oo60 oo60Var) {
        try {
            dq60 dq60VarZ = hq60.z();
            dq60VarZ.c((xo60) this.c);
            dq60VarZ.b();
            hq60.v((hq60) dq60VarZ.c, oo60Var);
            ((gj) this.d).g((hq60) dq60VarZ.a());
        } catch (Throwable th) {
            tq40.i("BillingLogger", "Unable to log.", th);
        }
    }

    public void Q() {
        ((pa50) this.d).b.execute(new oa50(this, (byte) 0));
    }

    public void R(int i, int i2, int i3, int i4, float f, int i5) {
        try {
            ((gt40) this.c).b("onScreenInfoChanged", new JSONObject().put("width", i).put("height", i2).put("maxSizeWidth", i3).put("maxSizeHeight", i4).put("density", f).put("rotation", i5));
        } catch (JSONException e2) {
            zvz.U("Error occurred while obtaining screen information.", e2);
        }
    }

    public void S(qq60 qq60Var) {
        try {
            gj gjVar = (gj) this.d;
            dq60 dq60VarZ = hq60.z();
            dq60VarZ.c((xo60) this.c);
            dq60VarZ.b();
            hq60.x((hq60) dq60VarZ.c, qq60Var);
            gjVar.g((hq60) dq60VarZ.a());
        } catch (Throwable th) {
            tq40.i("BillingLogger", "Unable to log.", th);
        }
    }

    public void T(int i, int i2, int i3, int i4) {
        try {
            ((gt40) this.c).b("onSizeChanged", new JSONObject().put("x", i).put("y", i2).put("width", i3).put("height", i4));
        } catch (JSONException e2) {
            zvz.U("Error occurred while dispatching size change.", e2);
        }
    }

    public void U(ar60 ar60Var) {
        if (ar60Var == null) {
            return;
        }
        try {
            dq60 dq60VarZ = hq60.z();
            dq60VarZ.c((xo60) this.c);
            dq60VarZ.b();
            hq60.y((hq60) dq60VarZ.c, ar60Var);
            ((gj) this.d).g((hq60) dq60VarZ.a());
        } catch (Throwable th) {
            tq40.i("BillingLogger", "Unable to log.", th);
        }
    }

    public void V(String str) {
        try {
            ((gt40) this.c).b("onStateChanged", new JSONObject().put("state", str));
        } catch (JSONException e2) {
            zvz.U("Error occurred while dispatching state change.", e2);
        }
    }

    public void W(hn60 hn60Var, xo60 xo60Var) {
        if (hn60Var == null) {
            return;
        }
        try {
            dq60 dq60VarZ = hq60.z();
            dq60VarZ.c(xo60Var);
            dq60VarZ.b();
            hq60.t((hq60) dq60VarZ.c, hn60Var);
            ((gj) this.d).g((hq60) dq60VarZ.a());
        } catch (Throwable th) {
            tq40.i("BillingLogger", "Unable to log.", th);
        }
    }

    public void X(wn60 wn60Var, xo60 xo60Var) {
        if (wn60Var == null) {
            return;
        }
        try {
            dq60 dq60VarZ = hq60.z();
            dq60VarZ.c(xo60Var);
            dq60VarZ.b();
            hq60.u((hq60) dq60VarZ.c, wn60Var);
            ((gj) this.d).g((hq60) dq60VarZ.a());
        } catch (Throwable th) {
            tq40.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // defpackage.or50
    public Object a(Object obj) {
        cf50 cf50Var = (cf50) this.c;
        w040 w040Var = (w040) this.d;
        ContentValues contentValues = new ContentValues();
        contentValues.put("timestamp", Long.valueOf(w040Var.a));
        contentValues.put("gws_query_id", (String) w040Var.c);
        contentValues.put(RtspHeaders.Values.URL, (String) w040Var.d);
        contentValues.put("event_state", Integer.valueOf(w040Var.b - 1));
        ((SQLiteDatabase) obj).insert("offline_buffered_pings", null, contentValues);
        m170 m170Var = g470.A.c;
        lk40 lk40VarA = m170.a(cf50Var.b);
        if (lk40VarA != null) {
            try {
                lk40VarA.zze(new ngn(cf50Var.b));
                return null;
            } catch (RemoteException e2) {
                zvz.O("Failed to schedule offline ping sender.", e2);
            }
        }
        return null;
    }

    @Override // defpackage.wx50
    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public uy50 mo406b() {
        ts40 ts40Var = (ts40) this.c;
        uy50 uy50VarMo406b = ((wx50) this.d).mo406b();
        gfz gfzVar = new gfz(ts40Var, HttpConstants.CR);
        return new qs40(ts40Var.b, uy50VarMo406b, ts40Var.o, ts40Var.p, ts40Var, gfzVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.c660
    public void c(Object obj) {
        byte b = 1;
        switch (this.b) {
            case 15:
                List list = ((gz40) obj).a;
                f2w f2wVar = (f2w) this.c;
                kz40 kz40Var = (kz40) this.d;
                pp40 pp40Var = kz40Var.a;
                boolean z = false;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                if (list == null || list.isEmpty()) {
                    pp40Var.execute(new hz40(f2wVar, objArr == true ? 1 : 0));
                    return;
                }
                lpi lpiVarH = f660.c;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    lpiVarH = ha50.h(ha50.c(lpiVarH, Throwable.class, new jg40((Object) f2wVar, (byte) 4), pp40Var), new zt30(kz40Var, f2wVar, (lpi) it.next(), b), pp40Var);
                }
                lpiVarH.k(new d660(lpiVarH, new m330(kz40Var, f2wVar, z, (byte) 12), objArr2 == true ? 1 : 0), pp40Var);
                return;
            case 20:
                String str = (String) obj;
                try {
                    gm40 gm40Var = (gm40) this.d;
                    zzbtn zzbtnVar = (zzbtn) this.c;
                    Parcel parcelL0 = gm40Var.l0();
                    parcelL0.writeString(str);
                    m540.c(parcelL0, zzbtnVar);
                    gm40Var.E1(1, parcelL0);
                    return;
                } catch (RemoteException e2) {
                    zvz.O("Service can't call client", e2);
                    return;
                }
            case 22:
                di50 di50Var = (di50) obj;
                synchronized (((dl) this.d)) {
                    try {
                        ((vh50) ((dl) this.d).j).c(di50Var, (fp50) this.c);
                        fp50 fp50VarA = ((vh50) ((dl) this.d).j).a();
                        if (fp50VarA != null) {
                            ((dl) this.d).I(fp50VarA);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
            default:
                return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00e6  */
    @Override // defpackage.rr30
    public ib3 d(ds30 ds30Var, long j) {
        int iG;
        long jD = ds30Var.d();
        int iMin = (int) Math.min(20000L, ds30Var.k() - jD);
        rd50 rd50Var = (rd50) this.d;
        rd50Var.g(iMin);
        ds30Var.F(rd50Var.a, 0, iMin);
        int i = -1;
        int i2 = -1;
        long j2 = -9223372036854775807L;
        while (rd50Var.n() >= 4) {
            if (rt30.g(rd50Var.b, rd50Var.a) != 442) {
                rd50Var.k(1);
            } else {
                rd50Var.k(4);
                long jA = kz30.a(rd50Var);
                if (jA != -9223372036854775807L) {
                    long jB = ((uh50) this.c).b(jA);
                    if (jB > j) {
                        return j2 == -9223372036854775807L ? new ib3(jB, -1, jD) : new ib3(-9223372036854775807L, 0, jD + ((long) i2));
                    }
                    long j3 = 100000 + jB;
                    i2 = rd50Var.b;
                    if (j3 > j) {
                        return new ib3(-9223372036854775807L, 0, jD + ((long) i2));
                    }
                    j2 = jB;
                }
                int i3 = rd50Var.c;
                if (rd50Var.n() >= 10) {
                    rd50Var.k(9);
                    int iT = rd50Var.t() & 7;
                    if (rd50Var.n() >= iT) {
                        rd50Var.k(iT);
                        if (rd50Var.n() >= 4) {
                            if (rt30.g(rd50Var.b, rd50Var.a) == 443) {
                                rd50Var.k(4);
                                int iX = rd50Var.x();
                                if (rd50Var.n() >= iX) {
                                    rd50Var.k(iX);
                                    while (rd50Var.n() >= 4) {
                                        iG = rt30.g(rd50Var.b, rd50Var.a);
                                        if (iG == 442) {
                                            break;
                                        }
                                        break;
                                    }
                                }
                                rd50Var.j(i3);
                            } else {
                                while (rd50Var.n() >= 4) {
                                    iG = rt30.g(rd50Var.b, rd50Var.a);
                                    if (iG == 442 || iG == 441 || (iG >>> 8) != 1) {
                                        break;
                                    }
                                    rd50Var.k(4);
                                    if (rd50Var.n() < 2) {
                                        rd50Var.j(i3);
                                        break;
                                    }
                                    rd50Var.j(Math.min(rd50Var.c, rd50Var.b + rd50Var.x()));
                                }
                            }
                        } else {
                            rd50Var.j(i3);
                        }
                    } else {
                        rd50Var.j(i3);
                    }
                } else {
                    rd50Var.j(i3);
                }
                i = rd50Var.b;
            }
        }
        return j2 != -9223372036854775807L ? new ib3(j2, -2, jD + ((long) i)) : ib3.e;
    }

    @Override // defpackage.w570
    public g260 e(int i, ri40 ri40Var, int[] iArr) {
        m160 m160Var = o160.c;
        v060.a(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int i2 = 0;
        int i3 = 0;
        while (i2 < ri40Var.a) {
            int i4 = i;
            ri40 ri40Var2 = ri40Var;
            v570 v570Var = new v570(i4, ri40Var2, i2, (t570) this.c, iArr[i2], (String) this.d);
            int length = objArrCopyOf.length;
            int i5 = i3 + 1;
            int iD = i160.d(length, i5);
            if (iD > length) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iD);
            }
            objArrCopyOf[i3] = v570Var;
            i2++;
            i3 = i5;
            i = i4;
            ri40Var = ri40Var2;
        }
        return o160.s(i3, objArrCopyOf);
    }

    @Override // defpackage.rr30
    public void g() {
        byte[] bArr = vi50.f;
        int length = bArr.length;
        ((rd50) this.d).h(0, bArr);
    }

    @Override // defpackage.i33
    public void g0(int i) {
        ((sp40) this.c).b(new RuntimeException(fbu.f(i, "onConnectionSuspended: ")));
    }

    @Override // defpackage.s750
    public void h(Object obj, d470 d470Var) {
        ku60 ku60Var = (ku60) obj;
        ku60Var.j((x0) this.d, new ne20(d470Var, ((ow60) this.c).e));
    }

    @Override // defpackage.i33
    public void h0(Bundle bundle) {
        try {
            ((sp40) this.c).a((hg40) ((z640) ((yna) this.d).c).getService());
        } catch (DeadObjectException e2) {
            ((sp40) this.c).b(e2);
        }
    }

    @Override // defpackage.ka50
    public void i() {
        ((hey) this.d).d(null);
    }

    @Override // defpackage.ka50
    public void j(tpi tpiVar) {
        throw new IllegalStateException();
    }

    public Object k() {
        Object objRemoveLast;
        synchronized (this.d) {
            objRemoveLast = ((ArrayDeque) this.c).removeLast();
        }
        return objRemoveLast;
    }

    public void l(icg icgVar) throws Exception {
        Object objK;
        sbg sbgVarS0 = icgVar.S0();
        b24 b24Var = sbgVarS0 instanceof c24 ? ((c24) sbgVarS0).a : null;
        if (b24Var == null || ((b24Var.m() != w14.LOCKED_FOCUSED && b24Var.m() != w14.PASSIVE_FOCUSED) || b24Var.w() != u14.CONVERGED || b24Var.r() != y14.CONVERGED)) {
            icgVar.close();
            return;
        }
        synchronized (this.d) {
            try {
                objK = ((ArrayDeque) this.c).size() >= 3 ? k() : null;
                ((ArrayDeque) this.c).addFirst(icgVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (objK != null) {
            ((icg) objK).close();
        }
    }

    public eqv m() {
        eqv eqvVar = new eqv();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : ((LinkedHashMap) this.d).entrySet()) {
            jq10 jq10Var = (jq10) entry.getValue();
            if (jq10Var.f && jq10Var.e) {
                String str = (String) entry.getKey();
                eqvVar.a(jq10Var.a);
                arrayList.add(str);
            }
        }
        chj.D("UseCaseAttachState", "Active and attached use case: " + arrayList + " for camera: " + ((String) this.c));
        return eqvVar;
    }

    @Override // defpackage.iys
    public void n(mh1 mh1Var, hey heyVar) {
        hpk hpkVar = new hpk(heyVar, (byte) 27);
        ActivityTransitionRequest activityTransitionRequest = (ActivityTransitionRequest) this.c;
        PendingIntent pendingIntent = (PendingIntent) this.d;
        cn1.y(pendingIntent, "PendingIntent must be specified.");
        z8x z8xVar = new z8x(hpkVar);
        d270 d270Var = (d270) ((mp50) mh1Var).getService();
        Parcel parcelE1 = d270Var.E1();
        rq40.b(parcelE1, activityTransitionRequest);
        rq40.b(parcelE1, pendingIntent);
        parcelE1.writeStrongBinder(z8xVar);
        d270Var.n3(72, parcelE1);
    }

    /* JADX WARN: Code duplicated, block: B:130:0x024d  */
    /* JADX WARN: Code duplicated, block: B:131:0x0258  */
    /* JADX WARN: Code duplicated, block: B:133:0x0261  */
    /* JADX WARN: Code duplicated, block: B:134:0x026b  */
    /* JADX WARN: Code duplicated, block: B:136:0x0273  */
    /* JADX WARN: Code duplicated, block: B:138:0x027b  */
    /* JADX WARN: Code duplicated, block: B:139:0x027f  */
    /* JADX WARN: Code duplicated, block: B:141:0x0287  */
    /* JADX WARN: Code duplicated, block: B:142:0x028c  */
    /* JADX WARN: Code duplicated, block: B:144:0x0294  */
    /* JADX WARN: Code duplicated, block: B:150:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:152:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:154:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:156:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:157:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:159:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:160:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:162:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:164:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:165:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:167:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:169:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:170:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:172:0x0303  */
    /* JADX WARN: Code duplicated, block: B:174:0x0313  */
    /* JADX WARN: Code duplicated, block: B:175:0x032c  */
    /* JADX WARN: Code duplicated, block: B:178:0x033d  */
    /* JADX WARN: Code duplicated, block: B:181:0x0346  */
    /* JADX WARN: Code duplicated, block: B:182:0x0348  */
    /* JADX WARN: Code duplicated, block: B:185:0x0351  */
    /* JADX WARN: Code duplicated, block: B:186:0x0353  */
    /* JADX WARN: Code duplicated, block: B:189:0x035c  */
    /* JADX WARN: Code duplicated, block: B:193:0x0364  */
    /* JADX WARN: Code duplicated, block: B:194:0x0368  */
    /* JADX WARN: Code duplicated, block: B:195:0x036d  */
    /* JADX WARN: Code duplicated, block: B:240:0x0360 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:269:0x037e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:272:0x037e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:275:0x037e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:277:0x037e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:279:0x037e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x00ae  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Instruction removed from duplicated block: B:174:0x0313, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r4v46 */
    /* JADX WARN: Type inference failed for: r4v47 */
    /* JADX WARN: Type inference failed for: r4v48 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v25 */
    @Override // defpackage.kox
    public void o(byte[] bArr, int i, int i2, jox joxVar, q96 q96Var) {
        v130 v130VarD;
        String strTrim;
        String string;
        Matcher matcher;
        String strGroup;
        byte b;
        int i3;
        boolean z;
        f000 f000Var = this;
        lop lopVar = (lop) f000Var.c;
        lopVar.K(i + i2, bArr);
        lopVar.M(i);
        ArrayList arrayList = new ArrayList();
        try {
            c230.d(lopVar);
            while (!TextUtils.isEmpty(lopVar.n(StandardCharsets.UTF_8))) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                boolean z2 = false;
                int i4 = -1;
                int i5 = 0;
                byte b2 = -1;
                while (true) {
                    int i6 = 1;
                    if (b2 == -1) {
                        i5 = lopVar.b;
                        String strN = lopVar.n(StandardCharsets.UTF_8);
                        if (strN == null) {
                            b2 = 0;
                        } else if ("STYLE".equals(strN)) {
                            b2 = 2;
                        } else {
                            b2 = strN.startsWith("NOTE") ? (byte) 1 : (byte) 3;
                        }
                    } else {
                        lopVar.M(i5);
                        if (b2 == 0) {
                            mxt mxtVar = new mxt();
                            mxtVar.b = Collections.unmodifiableList(new ArrayList(arrayList2));
                            mxtVar.c = new long[arrayList2.size() * 2];
                            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                                v130 v130Var = (v130) arrayList2.get(i7);
                                int i8 = i7 * 2;
                                long[] jArr = (long[]) mxtVar.c;
                                jArr[i8] = v130Var.b;
                                jArr[i8 + 1] = v130Var.c;
                            }
                            long[] jArr2 = (long[]) mxtVar.c;
                            long[] jArrCopyOf = Arrays.copyOf(jArr2, jArr2.length);
                            mxtVar.d = jArrCopyOf;
                            Arrays.sort(jArrCopyOf);
                            nie.K(mxtVar, joxVar, q96Var);
                            return;
                        }
                        if (b2 == 1) {
                            while (!TextUtils.isEmpty(lopVar.n(StandardCharsets.UTF_8))) {
                            }
                        } else {
                            String str = null;
                            if (b2 == 2) {
                                if (!arrayList2.isEmpty()) {
                                    k530.l("A style block was found after the first cue.");
                                    return;
                                }
                                lopVar.n(StandardCharsets.UTF_8);
                                t130 t130Var = (t130) f000Var.d;
                                lop lopVar2 = t130Var.a;
                                StringBuilder sb = t130Var.b;
                                sb.setLength(0);
                                int i9 = lopVar.b;
                                while (!TextUtils.isEmpty(lopVar.n(StandardCharsets.UTF_8))) {
                                }
                                lopVar2.K(lopVar.b, lopVar.a);
                                lopVar2.M(i9);
                                ArrayList arrayList3 = new ArrayList();
                                while (true) {
                                    t130.c(lopVar2);
                                    if (lopVar2.a() >= 5 && "::cue".equals(lopVar2.x(5, StandardCharsets.UTF_8))) {
                                        int i10 = lopVar2.b;
                                        String strB = t130.b(lopVar2, sb);
                                        if (strB == null) {
                                            strTrim = str;
                                        } else if ("{".equals(strB)) {
                                            lopVar2.M(i10);
                                            strTrim = "";
                                        } else {
                                            if ("(".equals(strB)) {
                                                int i11 = lopVar2.b;
                                                int i12 = lopVar2.c;
                                                int i13 = z2 ? 1 : 0;
                                                while (i11 < i12 && i13 == 0) {
                                                    int i14 = i11 + 1;
                                                    i13 = ((char) lopVar2.a[i11]) == ')' ? i6 : z2 ? 1 : 0;
                                                    i11 = i14;
                                                }
                                                strTrim = lopVar2.x((i11 - 1) - lopVar2.b, StandardCharsets.UTF_8).trim();
                                            } else {
                                                strTrim = str;
                                            }
                                            if (!")".equals(t130.b(lopVar2, sb))) {
                                                strTrim = str;
                                            }
                                        }
                                    } else {
                                        strTrim = str;
                                    }
                                    if (strTrim != null && "{".equals(t130.b(lopVar2, sb))) {
                                        u130 u130Var = new u130();
                                        u130Var.a = "";
                                        u130Var.b = "";
                                        u130Var.c = Collections.EMPTY_SET;
                                        u130Var.d = "";
                                        u130Var.e = str;
                                        u130Var.g = z2;
                                        u130Var.i = z2;
                                        u130Var.j = i4;
                                        u130Var.k = i4;
                                        u130Var.l = i4;
                                        u130Var.m = i4;
                                        u130Var.n = i4;
                                        u130Var.p = i4;
                                        u130Var.q = z2;
                                        if (!strTrim.isEmpty()) {
                                            int iIndexOf = strTrim.indexOf(91);
                                            if (iIndexOf != i4) {
                                                Matcher matcher2 = t130.c.matcher(strTrim.substring(iIndexOf));
                                                if (matcher2.matches()) {
                                                    String strGroup2 = matcher2.group(i6);
                                                    strGroup2.getClass();
                                                    u130Var.d = strGroup2;
                                                }
                                                strTrim = strTrim.substring(z2 ? 1 : 0, iIndexOf);
                                            }
                                            String str2 = va20.a;
                                            String[] strArrSplit = strTrim.split("\\.", i4);
                                            String str3 = strArrSplit[z2 ? 1 : 0];
                                            int iIndexOf2 = str3.indexOf(35);
                                            if (iIndexOf2 != i4) {
                                                u130Var.b = str3.substring(z2 ? 1 : 0, iIndexOf2);
                                                u130Var.a = str3.substring(iIndexOf2 + 1);
                                            } else {
                                                u130Var.b = str3;
                                            }
                                            if (strArrSplit.length > i6) {
                                                int length = strArrSplit.length;
                                                ln1.w(length <= strArrSplit.length ? i6 : z2 ? 1 : 0);
                                                u130Var.c = new HashSet(Arrays.asList((String[]) Arrays.copyOfRange(strArrSplit, i6, length)));
                                            }
                                        }
                                        ?? r8 = z2 ? 1 : 0;
                                        String strB2 = str;
                                        while (r8 == 0) {
                                            int i15 = lopVar2.b;
                                            strB2 = t130.b(lopVar2, sb);
                                            ?? r15 = (strB2 == null || "}".equals(strB2)) ? i6 : z2;
                                            if (r15 == 0) {
                                                lopVar2.M(i15);
                                                t130.c(lopVar2);
                                                String strA = t130.a(lopVar2, sb);
                                                if (!strA.isEmpty() && ServerSentEventKt.COLON.equals(t130.b(lopVar2, sb))) {
                                                    t130.c(lopVar2);
                                                    StringBuilder sb2 = new StringBuilder();
                                                    boolean z3 = false;
                                                    while (true) {
                                                        if (z3) {
                                                            string = sb2.toString();
                                                        } else {
                                                            int i16 = lopVar2.b;
                                                            String strB3 = t130.b(lopVar2, sb);
                                                            if (strB3 == null) {
                                                                string = null;
                                                            } else if ("}".equals(strB3) || ";".equals(strB3)) {
                                                                lopVar2.M(i16);
                                                                z3 = true;
                                                            } else {
                                                                sb2.append(strB3);
                                                            }
                                                        }
                                                    }
                                                    if (string != null && !string.isEmpty()) {
                                                        int i17 = lopVar2.b;
                                                        String strB4 = t130.b(lopVar2, sb);
                                                        if (";".equals(strB4)) {
                                                            if ("color".equals(strA)) {
                                                                u130Var.f = c05.a(string, true);
                                                                u130Var.g = true;
                                                            } else if ("background-color".equals(strA)) {
                                                                u130Var.h = c05.a(string, true);
                                                                u130Var.i = true;
                                                            } else if ("ruby-position".equals(strA)) {
                                                                if ("over".equals(string)) {
                                                                    u130Var.p = 1;
                                                                } else if ("under".equals(string)) {
                                                                    u130Var.p = 2;
                                                                }
                                                            } else if ("text-combine-upright".equals(strA)) {
                                                                if ("all".equals(string)) {
                                                                    z = true;
                                                                } else {
                                                                    z = true;
                                                                }
                                                                u130Var.q = z;
                                                            } else if ("text-decoration".equals(strA)) {
                                                                if ("underline".equals(string)) {
                                                                    u130Var.k = 1;
                                                                }
                                                            } else if ("font-family".equals(strA)) {
                                                                u130Var.e = yqk.G(string);
                                                            } else if ("font-weight".equals(strA)) {
                                                                if ("bold".equals(string)) {
                                                                    u130Var.l = 1;
                                                                }
                                                            } else if ("font-style".equals(strA)) {
                                                                if ("italic".equals(string)) {
                                                                    u130Var.m = 1;
                                                                }
                                                            } else if ("font-size".equals(strA)) {
                                                                matcher = t130.d.matcher(yqk.G(string));
                                                                if (matcher.matches()) {
                                                                    strGroup = matcher.group(2);
                                                                    strGroup.getClass();
                                                                    switch (strGroup.hashCode()) {
                                                                        case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                                                                            if (!strGroup.equals("%")) {
                                                                                b = 0;
                                                                            }
                                                                            switch (b) {
                                                                                case 0:
                                                                                    i3 = 1;
                                                                                    u130Var.n = 3;
                                                                                    break;
                                                                                case 1:
                                                                                    i3 = 1;
                                                                                    u130Var.n = 2;
                                                                                    break;
                                                                                case 2:
                                                                                    i3 = 1;
                                                                                    u130Var.n = 1;
                                                                                    break;
                                                                                default:
                                                                                    ea20.q();
                                                                                    return;
                                                                            }
                                                                            String strGroup3 = matcher.group(i3);
                                                                            strGroup3.getClass();
                                                                            u130Var.o = Float.parseFloat(strGroup3);
                                                                            break;
                                                                        case 3240:
                                                                            if (!strGroup.equals("em")) {
                                                                                b = 1;
                                                                            }
                                                                            switch (b) {
                                                                                case 0:
                                                                                    i3 = 1;
                                                                                    u130Var.n = 3;
                                                                                    break;
                                                                                case 1:
                                                                                    i3 = 1;
                                                                                    u130Var.n = 2;
                                                                                    break;
                                                                                case 2:
                                                                                    i3 = 1;
                                                                                    u130Var.n = 1;
                                                                                    break;
                                                                                default:
                                                                                    ea20.q();
                                                                                    return;
                                                                            }
                                                                            String strGroup4 = matcher.group(i3);
                                                                            strGroup4.getClass();
                                                                            u130Var.o = Float.parseFloat(strGroup4);
                                                                            break;
                                                                        case 3592:
                                                                            if (!strGroup.equals("px")) {
                                                                                b = 2;
                                                                            }
                                                                            switch (b) {
                                                                                case 0:
                                                                                    i3 = 1;
                                                                                    u130Var.n = 3;
                                                                                    break;
                                                                                case 1:
                                                                                    i3 = 1;
                                                                                    u130Var.n = 2;
                                                                                    break;
                                                                                case 2:
                                                                                    i3 = 1;
                                                                                    u130Var.n = 1;
                                                                                    break;
                                                                                default:
                                                                                    ea20.q();
                                                                                    return;
                                                                            }
                                                                            String strGroup5 = matcher.group(i3);
                                                                            strGroup5.getClass();
                                                                            u130Var.o = Float.parseFloat(strGroup5);
                                                                            break;
                                                                    }
                                                                    b = -1;
                                                                    switch (b) {
                                                                        case 0:
                                                                            i3 = 1;
                                                                            u130Var.n = 3;
                                                                            break;
                                                                        case 1:
                                                                            i3 = 1;
                                                                            u130Var.n = 2;
                                                                            break;
                                                                        case 2:
                                                                            i3 = 1;
                                                                            u130Var.n = 1;
                                                                            break;
                                                                        default:
                                                                            ea20.q();
                                                                            return;
                                                                    }
                                                                    String strGroup6 = matcher.group(i3);
                                                                    strGroup6.getClass();
                                                                    u130Var.o = Float.parseFloat(strGroup6);
                                                                } else {
                                                                    sm30.I("WebvttCssParser", "Invalid font-size: '" + string + "'.");
                                                                }
                                                            } else {
                                                                continue;
                                                            }
                                                        } else if ("}".equals(strB4)) {
                                                            lopVar2.M(i17);
                                                            if ("color".equals(strA)) {
                                                                u130Var.f = c05.a(string, true);
                                                                u130Var.g = true;
                                                            } else if ("background-color".equals(strA)) {
                                                                u130Var.h = c05.a(string, true);
                                                                u130Var.i = true;
                                                            } else if ("ruby-position".equals(strA)) {
                                                                if ("over".equals(string)) {
                                                                    u130Var.p = 1;
                                                                } else if ("under".equals(string)) {
                                                                    u130Var.p = 2;
                                                                }
                                                            } else if ("text-combine-upright".equals(strA)) {
                                                                if ("all".equals(string) || string.startsWith("digits")) {
                                                                    z = true;
                                                                } else {
                                                                    z = false;
                                                                }
                                                                u130Var.q = z;
                                                            } else if ("text-decoration".equals(strA)) {
                                                                if ("underline".equals(string)) {
                                                                    u130Var.k = 1;
                                                                }
                                                            } else if ("font-family".equals(strA)) {
                                                                u130Var.e = yqk.G(string);
                                                            } else if ("font-weight".equals(strA)) {
                                                                if ("bold".equals(string)) {
                                                                    u130Var.l = 1;
                                                                }
                                                            } else if ("font-style".equals(strA)) {
                                                                if ("italic".equals(string)) {
                                                                    u130Var.m = 1;
                                                                }
                                                            } else if ("font-size".equals(strA)) {
                                                                matcher = t130.d.matcher(yqk.G(string));
                                                                if (matcher.matches()) {
                                                                    sm30.I("WebvttCssParser", "Invalid font-size: '" + string + "'.");
                                                                } else {
                                                                    strGroup = matcher.group(2);
                                                                    strGroup.getClass();
                                                                    switch (strGroup.hashCode()) {
                                                                        case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                                                                            if (!strGroup.equals("%")) {
                                                                                b = 0;
                                                                            }
                                                                            switch (b) {
                                                                                case 0:
                                                                                    i3 = 1;
                                                                                    u130Var.n = 3;
                                                                                    break;
                                                                                case 1:
                                                                                    i3 = 1;
                                                                                    u130Var.n = 2;
                                                                                    break;
                                                                                case 2:
                                                                                    i3 = 1;
                                                                                    u130Var.n = 1;
                                                                                    break;
                                                                                default:
                                                                                    ea20.q();
                                                                                    return;
                                                                            }
                                                                            String strGroup7 = matcher.group(i3);
                                                                            strGroup7.getClass();
                                                                            u130Var.o = Float.parseFloat(strGroup7);
                                                                            break;
                                                                        case 3240:
                                                                            if (!strGroup.equals("em")) {
                                                                                b = 1;
                                                                            }
                                                                            switch (b) {
                                                                                case 0:
                                                                                    i3 = 1;
                                                                                    u130Var.n = 3;
                                                                                    break;
                                                                                case 1:
                                                                                    i3 = 1;
                                                                                    u130Var.n = 2;
                                                                                    break;
                                                                                case 2:
                                                                                    i3 = 1;
                                                                                    u130Var.n = 1;
                                                                                    break;
                                                                                default:
                                                                                    ea20.q();
                                                                                    return;
                                                                            }
                                                                            String strGroup8 = matcher.group(i3);
                                                                            strGroup8.getClass();
                                                                            u130Var.o = Float.parseFloat(strGroup8);
                                                                            break;
                                                                        case 3592:
                                                                            if (!strGroup.equals("px")) {
                                                                                b = 2;
                                                                            }
                                                                            switch (b) {
                                                                                case 0:
                                                                                    i3 = 1;
                                                                                    u130Var.n = 3;
                                                                                    break;
                                                                                case 1:
                                                                                    i3 = 1;
                                                                                    u130Var.n = 2;
                                                                                    break;
                                                                                case 2:
                                                                                    i3 = 1;
                                                                                    u130Var.n = 1;
                                                                                    break;
                                                                                default:
                                                                                    ea20.q();
                                                                                    return;
                                                                            }
                                                                            String strGroup9 = matcher.group(i3);
                                                                            strGroup9.getClass();
                                                                            u130Var.o = Float.parseFloat(strGroup9);
                                                                            break;
                                                                    }
                                                                    b = -1;
                                                                    switch (b) {
                                                                        case 0:
                                                                            i3 = 1;
                                                                            u130Var.n = 3;
                                                                            break;
                                                                        case 1:
                                                                            i3 = 1;
                                                                            u130Var.n = 2;
                                                                            break;
                                                                        case 2:
                                                                            i3 = 1;
                                                                            u130Var.n = 1;
                                                                            break;
                                                                        default:
                                                                            ea20.q();
                                                                            return;
                                                                    }
                                                                    String strGroup10 = matcher.group(i3);
                                                                    strGroup10.getClass();
                                                                    u130Var.o = Float.parseFloat(strGroup10);
                                                                }
                                                            } else {
                                                                continue;
                                                            }
                                                        } else {
                                                            continue;
                                                        }
                                                    }
                                                }
                                            }
                                            r8 = r15;
                                            z2 = false;
                                            i6 = 1;
                                        }
                                        if ("}".equals(strB2)) {
                                            arrayList3.add(u130Var);
                                        }
                                        z2 = false;
                                        i4 = -1;
                                        str = null;
                                        i6 = 1;
                                    }
                                }
                                arrayList.addAll(arrayList3);
                            } else if (b2 == 3) {
                                Pattern pattern = a230.a;
                                Charset charset = StandardCharsets.UTF_8;
                                String strN2 = lopVar.n(charset);
                                if (strN2 == null) {
                                    v130VarD = null;
                                } else {
                                    Pattern pattern2 = a230.a;
                                    Matcher matcher3 = pattern2.matcher(strN2);
                                    if (matcher3.matches()) {
                                        v130VarD = a230.d(null, matcher3, lopVar, arrayList);
                                    } else {
                                        v130VarD = null;
                                        String strN3 = lopVar.n(charset);
                                        if (strN3 != null) {
                                            Matcher matcher4 = pattern2.matcher(strN3);
                                            if (matcher4.matches()) {
                                                v130VarD = a230.d(strN2.trim(), matcher4, lopVar, arrayList);
                                            }
                                        }
                                    }
                                }
                                if (v130VarD != null) {
                                    arrayList2.add(v130VarD);
                                }
                            }
                            f000Var = this;
                        }
                    }
                }
            }
        } catch (ParserException e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        ((ym30) this.d).b.remove((hey) this.c);
    }

    public eqv p() {
        eqv eqvVar = new eqv();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : ((LinkedHashMap) this.d).entrySet()) {
            jq10 jq10Var = (jq10) entry.getValue();
            if (jq10Var.e) {
                eqvVar.a(jq10Var.a);
                arrayList.add((String) entry.getKey());
            }
        }
        chj.D("UseCaseAttachState", "All use case: " + arrayList + " for camera: " + ((String) this.c));
        return eqvVar;
    }

    public Collection q() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : ((LinkedHashMap) this.d).entrySet()) {
            if (((jq10) entry.getValue()).e) {
                arrayList.add(((jq10) entry.getValue()).a);
            }
        }
        return Collections.unmodifiableCollection(arrayList);
    }

    @Override // defpackage.c660
    public void s(Throwable th) {
        switch (this.b) {
            case 15:
                ((f2w) this.c).s(th);
                qp40.f.execute(new o340((kz40) this.d, (byte) 20));
                return;
            case 20:
                try {
                    gm40 gm40Var = (gm40) this.d;
                    Parcelable.Creator<zzbb> creator = zzbb.CREATOR;
                    zze zzeVarA = qq50.a(th);
                    zzbb zzbbVar = new zzbb(nz50.c(th.getMessage()) ? zzeVarA.c : th.getMessage(), zzeVarA.b);
                    Parcel parcelL0 = gm40Var.l0();
                    m540.c(parcelL0, zzbbVar);
                    gm40Var.E1(2, parcelL0);
                    return;
                } catch (RemoteException e2) {
                    zvz.O("Service can't call client", e2);
                    return;
                }
            case 22:
                synchronized (((dl) this.d)) {
                    try {
                        ((vh50) ((dl) this.d).j).b((fp50) this.c);
                        fp50 fp50VarA = ((vh50) ((dl) this.d).j).a();
                        if (((fp50) this.c).v0) {
                            while (fp50VarA != null) {
                                ((dl) this.d).I(fp50VarA);
                                fp50VarA = ((vh50) ((dl) this.d).j).a();
                            }
                        } else if (fp50VarA != null) {
                            ((dl) this.d).I(fp50VarA);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
            default:
                ds50 ds50Var = (ds50) this.d;
                ds50Var.g(th);
                ds50Var.d(false);
                ((hs50) this.c).a(ds50Var);
                return;
        }
    }

    public Collection t() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : ((LinkedHashMap) this.d).entrySet()) {
            if (((jq10) entry.getValue()).e) {
                arrayList.add(((jq10) entry.getValue()).b);
            }
        }
        return Collections.unmodifiableCollection(arrayList);
    }

    public ycd u() {
        return ((hgc) this.c).a(ggc.TripAssistant);
    }

    public boolean v(String str) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.d;
        if (linkedHashMap.containsKey(str)) {
            return ((jq10) linkedHashMap.get(str)).e;
        }
        return false;
    }

    public void w(Activity activity, ft00 ft00Var) {
        activity.getClass();
        ((vi) this.d).a.b(new ax00(ft00Var.a.getAnalyticsEnum(), ft00Var.c, ft00Var.b));
        int i = TripAssistantActivity.k;
        activity.startActivity(kdw.j(activity, ft00Var, null));
    }

    public void x(String str, gqv gqvVar, mq10 mq10Var, ev2 ev2Var, List list) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.d;
        if (linkedHashMap.containsKey(str)) {
            jq10 jq10Var = new jq10(gqvVar, mq10Var, ev2Var, list);
            jq10 jq10Var2 = (jq10) linkedHashMap.get(str);
            jq10Var.e = jq10Var2.e;
            jq10Var.f = jq10Var2.f;
            linkedHashMap.put(str, jq10Var);
        }
    }

    public void y(wl60 wl60Var) {
        ((List) this.d).add(wl60Var);
    }

    public void z(hn60 hn60Var) {
        try {
            W(hn60Var, (xo60) this.c);
        } catch (Throwable th) {
            tq40.i("BillingLogger", "Unable to log.", th);
        }
    }

    private final void E(Object obj) {
    }

    @Override // defpackage.v040
    public File b() {
        File file = (File) this.c;
        if (file != null) {
            return file;
        }
        File file2 = new File(((Context) this.d).getCacheDir(), "volley");
        this.c = file2;
        return file2;
    }

    @Override // defpackage.ka50
    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public tpi mo405b() {
        return (tpi) this.c;
    }

    public /* synthetic */ f000(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    public /* synthetic */ f000(Object obj, Object obj2, boolean z, byte b) {
        this.b = b;
        this.c = obj2;
        this.d = obj;
    }

    public f000(int i, int i2) {
        List arrayList;
        Object arrayList2;
        this.b = (byte) 26;
        if (i == 0) {
            arrayList = Collections.EMPTY_LIST;
        } else {
            arrayList = new ArrayList(i);
        }
        this.c = arrayList;
        if (i2 == 0) {
            arrayList2 = Collections.EMPTY_LIST;
        } else {
            arrayList2 = new ArrayList(i2);
        }
        this.d = arrayList2;
    }

    public f000(mng mngVar) {
        this.b = (byte) 5;
        this.c = mngVar;
        this.d = new LinkedHashMap();
    }

    public f000(Context context, byte b) {
        this.b = b;
        switch (b) {
            case 24:
                this.c = context.getPackageName();
                this.d = context.getSharedPreferences("paid_storage_sp", 0);
                break;
            default:
                this.d = context;
                this.c = null;
                break;
        }
    }

    public f000(cb40 cb40Var) {
        this.b = (byte) 10;
        this.d = cb40Var;
        this.c = new HashMap();
    }

    public f000(pa50 pa50Var) {
        this.b = (byte) 19;
        this.d = pa50Var;
        this.c = new ConcurrentHashMap();
    }

    public f000(zg50 zg50Var, tpi tpiVar, hey heyVar) {
        this.b = (byte) 17;
        this.c = tpiVar;
        this.d = heyVar;
        Objects.requireNonNull(zg50Var);
    }

    public /* synthetic */ f000(uh50 uh50Var) {
        this.b = (byte) 8;
        this.c = uh50Var;
        this.d = new rd50();
    }

    public f000(hgc hgcVar, vi viVar) {
        this.b = (byte) 1;
        hgcVar.getClass();
        this.c = hgcVar;
        this.d = viVar;
    }

    public f000(sh20 sh20Var) {
        this.b = (byte) 4;
        this.d = new Object();
        this.c = new ArrayDeque(3);
    }

    public f000(String str) {
        this.b = (byte) 2;
        this.d = new LinkedHashMap();
        this.c = str;
    }

    public f000(byte b) {
        this.b = b;
        switch (b) {
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                break;
            default:
                this.c = new lop();
                this.d = new t130();
                break;
        }
    }

    @Override // defpackage.a350
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void mo404a(Object obj) {
        ((b450) obj).a((String) this.c, (String) this.d);
    }
}
