package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import com.google.android.gms.measurement.internal.zzbe;
import com.google.android.gms.measurement.internal.zzbf;
import com.google.android.gms.measurement.internal.zzno;
import com.google.android.gms.measurement.internal.zzo;
import com.google.android.gms.measurement.internal.zzon;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class uq60 extends mj60 {
    public ji e;
    public lng f;
    public final CopyOnWriteArraySet g;
    public boolean h;
    public final AtomicReference i;
    public final Object j;
    public boolean k;
    public int l;
    public is60 m;
    public PriorityQueue n;
    public boolean o;
    public zp60 p;
    public final AtomicLong q;
    public long r;
    public final vp40 s;
    public boolean t;
    public is60 u;
    public or60 v;
    public is60 w;
    public final vp40 x;

    public uq60(ln60 ln60Var) {
        super(ln60Var);
        this.g = new CopyOnWriteArraySet();
        this.j = new Object();
        this.k = false;
        this.l = 1;
        this.t = true;
        this.x = new vp40((Object) this, (byte) 16);
        this.i = new AtomicReference();
        this.p = zp60.c;
        this.r = -1L;
        this.q = new AtomicLong(0L);
        this.s = new vp40((Object) ln60Var, (byte) 18);
    }

    public static void o2(uq60 uq60Var, zp60 zp60Var, long j, boolean z, boolean z2) {
        int i = zp60Var.b;
        uq60Var.S1();
        ln60 ln60Var = (ln60) uq60Var.c;
        uq60Var.Y1();
        zp60 zp60VarE2 = uq60Var.K1().e2();
        if (j <= uq60Var.r && zp60.h(zp60VarE2.b, i)) {
            uq60Var.j().n.a(zp60Var, "Dropped out-of-date consent setting, proposed settings");
            return;
        }
        uj60 uj60VarK1 = uq60Var.K1();
        uj60VarK1.S1();
        if (!zp60.h(i, uj60VarK1.c2().getInt("consent_source", 100))) {
            uq60Var.j().n.a(Integer.valueOf(i), "Lower precedence consent source ignored, proposed source");
            return;
        }
        SharedPreferences.Editor editorEdit = uj60VarK1.c2().edit();
        editorEdit.putString("consent_settings", zp60Var.m());
        editorEdit.putInt("consent_source", i);
        editorEdit.apply();
        uq60Var.j().p.a(zp60Var, "Setting storage consent(FE)");
        uq60Var.r = j;
        ou60 ou60VarQ = ln60Var.q();
        ou60VarQ.S1();
        ou60VarQ.Y1();
        if (ou60VarQ.k2() && ou60VarQ.Q1().f() < 241200) {
            ln60Var.q().f2(z);
        } else {
            ou60 ou60VarQ2 = ln60Var.q();
            ou60VarQ2.S1();
            ou60VarQ2.Y1();
            iw60.a();
            ln60 ln60Var2 = (ln60) ou60VarQ2.c;
            if (!ln60Var2.h.e2(null, se40.W0) && z) {
                ln60Var2.p().k0();
            }
            mu60 mu60Var = new mu60((byte) 0);
            mu60Var.c = ou60VarQ2;
            ou60VarQ2.c2(mu60Var);
        }
        if (z2) {
            ln60Var.q().d2(new AtomicReference());
        }
    }

    public static void p2(uq60 uq60Var, zp60 zp60Var, zp60 zp60Var2) {
        iw60.a();
        ln60 ln60Var = (ln60) uq60Var.c;
        if (ln60Var.h.e2(null, se40.W0)) {
            return;
        }
        xp60[] xp60VarArr = {xp60.ANALYTICS_STORAGE, xp60.AD_STORAGE};
        boolean z = false;
        for (int i = 0; i < 2; i++) {
            xp60 xp60Var = xp60VarArr[i];
            if (!zp60Var2.i(xp60Var) && zp60Var.i(xp60Var)) {
                z = true;
                break;
            }
        }
        boolean zK = zp60Var.k(zp60Var2, xp60.ANALYTICS_STORAGE, xp60.AD_STORAGE);
        if (z || zK) {
            ln60Var.o().d2();
        }
    }

    public final void S() {
        uq60 uq60Var;
        ln60 ln60Var = (ln60) this.c;
        S1();
        String strP = K1().p.p();
        if (strP == null) {
            uq60Var = this;
        } else if ("unset".equals(strP)) {
            ln60Var.o.getClass();
            uq60Var = this;
            uq60Var.c2(System.currentTimeMillis(), null, "app", "_npa");
        } else {
            uq60Var = this;
            Long lValueOf = Long.valueOf("true".equals(strP) ? 1L : 0L);
            ln60Var.o.getClass();
            uq60Var.c2(System.currentTimeMillis(), lValueOf, "app", "_npa");
        }
        if (ln60Var.f() && uq60Var.t) {
            uq60Var.j().o.b("Recording app launch after enabling measurement for the first time (FE)");
            uq60Var.r2();
            uq60Var.X1().g.j();
            uq60Var.m().d2(new xn60(uq60Var));
            return;
        }
        uq60Var.j().o.b("Updating Scion state (FE)");
        ou60 ou60VarQ = ln60Var.q();
        ou60VarQ.S1();
        ou60VarQ.Y1();
        ou60VarQ.c2(new bv60(ou60VarQ, ou60VarQ.n2(true), (byte) 1));
    }

    @Override // defpackage.mj60
    public final boolean a2() {
        return false;
    }

    public final void b2(long j, Bundle bundle, String str, String str2) {
        S1();
        g2(str, str2, j, bundle, true, this.f == null || qy60.a3(str2), true);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0050 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0052  */
    public final void c2(long j, Object obj, String str, String str2) {
        ln60 ln60Var = (ln60) this.c;
        cn1.u(str);
        cn1.u(str2);
        S1();
        Y1();
        if ("allow_personalized_ads".equals(str2)) {
            if (obj instanceof String) {
                String str3 = (String) obj;
                if (!TextUtils.isEmpty(str3)) {
                    long j2 = "false".equals(str3.toLowerCase(Locale.ENGLISH)) ? 1L : 0L;
                    obj = Long.valueOf(j2);
                    K1().p.t(j2 == 1 ? "true" : "false");
                } else if (obj == null) {
                    K1().p.t("unset");
                }
                str2 = "_npa";
            } else if (obj == null) {
                K1().p.t("unset");
                str2 = "_npa";
            }
            j().p.c("Setting user property(FE)", "non_personalized_ads(_npa)", obj);
        }
        Object obj2 = obj;
        String str4 = str2;
        if (!ln60Var.f()) {
            j().p.b("User property not set since app measurement is disabled");
            return;
        }
        if (ln60Var.h()) {
            zzon zzonVar = new zzon(j, obj2, str4, str);
            ou60 ou60VarQ = ln60Var.q();
            ou60VarQ.S1();
            ou60VarQ.Y1();
            q860 q860VarP = ((ln60) ou60VarQ.c).p();
            q860VarP.getClass();
            Parcel parcelObtain = Parcel.obtain();
            boolean zC2 = false;
            zzonVar.writeToParcel(parcelObtain, 0);
            byte[] bArrMarshall = parcelObtain.marshall();
            parcelObtain.recycle();
            if (bArrMarshall.length > 131072) {
                q860VarP.j().i.b("User property too long for local database. Sending directly to service");
            } else {
                zC2 = q860VarP.c2(1, bArrMarshall);
            }
            ou60VarQ.c2(new sj60(ou60VarQ, ou60VarQ.n2(true), zC2, (AbstractSafeParcelable) zzonVar, (byte) 1));
        }
    }

    public final void d2(long j, boolean z) {
        long jElapsedRealtime;
        ln60 ln60Var = (ln60) this.c;
        S1();
        Y1();
        j().o.b("Resetting analytics data (FE)");
        vv60 vv60VarX1 = X1();
        vv60VarX1.S1();
        kl8 kl8Var = vv60VarX1.h;
        ((gw60) kl8Var.d).a();
        ln60 ln60Var2 = (ln60) ((vv60) kl8Var.e).c;
        if (ln60Var2.h.e2(null, se40.a1)) {
            ln60Var2.o.getClass();
            jElapsedRealtime = SystemClock.elapsedRealtime();
            kl8Var.b = jElapsedRealtime;
        } else {
            kl8Var.b = 0L;
            jElapsedRealtime = 0;
        }
        kl8Var.c = jElapsedRealtime;
        ln60Var.o().d2();
        boolean zF = ln60Var.f();
        uj60 uj60VarK1 = K1();
        uj60VarK1.i.b(j);
        if (!TextUtils.isEmpty(uj60VarK1.K1().y.p())) {
            uj60VarK1.y.t(null);
        }
        uj60VarK1.s.b(0L);
        uj60VarK1.t.b(0L);
        Boolean boolD2 = ((ln60) uj60VarK1.c).h.d2("firebase_analytics_collection_deactivated");
        if (boolD2 == null || !boolD2.booleanValue()) {
            uj60VarK1.a2(!zF);
        }
        uj60VarK1.z.t(null);
        uj60VarK1.A.b(0L);
        uj60VarK1.B.n(null);
        if (z) {
            ou60 ou60VarQ = ln60Var.q();
            ou60VarQ.S1();
            ou60VarQ.Y1();
            zzo zzoVarN2 = ou60VarQ.n2(false);
            ((ln60) ou60VarQ.c).p().k0();
            ou60VarQ.c2(new av60(ou60VarQ, zzoVarN2, (byte) 0));
        }
        X1().g.j();
        this.t = !zF;
    }

    public final void e2(Bundle bundle, int i, long j) {
        String string;
        Boolean bool;
        Y1();
        zp60 zp60Var = zp60.c;
        xp60[] xp60VarArr = eq60.STORAGE.b;
        int length = xp60VarArr.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                string = null;
                break;
            }
            xp60 xp60Var = xp60VarArr[i2];
            if (bundle.containsKey(xp60Var.zze) && (string = bundle.getString(xp60Var.zze)) != null) {
                if (string.equals("granted")) {
                    bool = Boolean.TRUE;
                } else {
                    bool = string.equals("denied") ? Boolean.FALSE : null;
                }
                if (bool == null) {
                    break;
                }
            }
            i2++;
        }
        if (string != null) {
            j().m.a(string, "Ignoring invalid consent setting");
            j().m.b("Valid consent values are 'granted', 'denied'");
        }
        boolean zF2 = m().f2();
        zp60 zp60VarC = zp60.c(i, bundle);
        Iterator it = zp60VarC.a.values().iterator();
        while (it.hasNext()) {
            if (((gq60) it.next()) != gq60.UNINITIALIZED) {
                n2(zp60VarC, j, zF2);
                break;
            }
        }
        i540 i540VarB = i540.b(i, bundle);
        Iterator it2 = i540VarB.e.values().iterator();
        while (it2.hasNext()) {
            if (((gq60) it2.next()) != gq60.UNINITIALIZED) {
                l2(i540VarB, zF2);
                break;
            }
        }
        Boolean boolA = i540.a(bundle);
        if (boolA != null) {
            String str = i == -30 ? "tcf" : "app";
            if (((ln60) this.c).h.e2(null, se40.R0) && zF2) {
                c2(j, boolA.toString(), str, "allow_personalized_ads");
            } else {
                j2(str, "allow_personalized_ads", boolA.toString(), false, j);
            }
        }
    }

    public final void f2(Boolean bool, boolean z) {
        S1();
        Y1();
        j().o.a(bool, "Setting app measurement enabled (FE)");
        uj60 uj60VarK1 = K1();
        uj60VarK1.S1();
        SharedPreferences.Editor editorEdit = uj60VarK1.c2().edit();
        if (bool != null) {
            editorEdit.putBoolean("measurement_enabled", bool.booleanValue());
        } else {
            editorEdit.remove("measurement_enabled");
        }
        editorEdit.apply();
        if (z) {
            uj60 uj60VarK2 = K1();
            uj60VarK2.S1();
            SharedPreferences.Editor editorEdit2 = uj60VarK2.c2().edit();
            if (bool != null) {
                editorEdit2.putBoolean("measurement_enabled_from_api", bool.booleanValue());
            } else {
                editorEdit2.remove("measurement_enabled_from_api");
            }
            editorEdit2.apply();
        }
        ln60 ln60Var = (ln60) this.c;
        dn60 dn60Var = ln60Var.k;
        ln60.e(dn60Var);
        dn60Var.S1();
        if (ln60Var.E || !(bool == null || bool.booleanValue())) {
            S();
        }
    }

    public final void g2(String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3) {
        boolean zD;
        uq60 uq60Var;
        long j2;
        Bundle[] bundleArr;
        vl8 vl8Var;
        long j3;
        boolean zC2;
        Bundle[] bundleArr2;
        int length;
        cn1.u(str);
        cn1.x(bundle);
        S1();
        Y1();
        ln60 ln60Var = (ln60) this.c;
        boolean zF = ln60Var.f();
        Context context = ln60Var.b;
        o960 o960Var = ln60Var.n;
        vl8 vl8Var2 = ln60Var.o;
        if (!zF) {
            j().o.b("Event not sent since app measurement is disabled");
            return;
        }
        List list = ln60Var.o().k;
        if (list != null && !list.contains(str2)) {
            j().o.c("Dropping non-safelisted event. event name, origin", str2, str);
            return;
        }
        if (!this.h) {
            this.h = true;
            try {
                try {
                    (!ln60Var.f ? Class.forName("com.google.android.gms.tagmanager.TagManagerService", true, context.getClassLoader()) : Class.forName("com.google.android.gms.tagmanager.TagManagerService")).getDeclaredMethod("initialize", Context.class).invoke(null, context);
                } catch (Exception e) {
                    j().k.a(e, "Failed to invoke Tag Manager's initialize() method");
                }
            } catch (ClassNotFoundException unused) {
                j().n.b("Tag Manager is not found and thus will not be used");
            }
        }
        if ("_cmp".equals(str2) && bundle.containsKey("gclid")) {
            String string = bundle.getString("gclid");
            vl8Var2.getClass();
            c2(System.currentTimeMillis(), string, "auto", "_lgclid");
        }
        if (z && !qy60.l[0].equals(str2)) {
            Q1().n2(bundle, K1().B.d());
        }
        vp40 vp40Var = this.x;
        if (!z3 && !"_iap".equals(str2)) {
            qy60 qy60Var = ln60Var.m;
            ln60.c(qy60Var);
            int i = 2;
            if (qy60Var.W2("event", str2)) {
                if (!qy60Var.K2("event", si3.k, si3.l, str2)) {
                    i = 13;
                } else if (qy60Var.B2(40, "event", str2)) {
                    i = 0;
                }
            }
            if (i != 0) {
                j().j.a(o960Var.c(str2), "Invalid public event name. Event will not be logged (FE)");
                ln60Var.r();
                String strJ2 = qy60.j2(40, str2, true);
                length = str2 != null ? str2.length() : 0;
                ln60Var.r();
                qy60.y2(vp40Var, null, i, "_ev", strJ2, length);
                return;
            }
        }
        du60 du60VarC2 = W1().c2(false);
        if (du60VarC2 != null && !bundle.containsKey("_sc")) {
            du60VarC2.d = true;
        }
        qy60.x2(du60VarC2, bundle, z && !z3);
        boolean zEquals = "am".equals(str);
        boolean zA3 = qy60.a3(str2);
        if (z && this.f != null && !zA3 && !zEquals) {
            j().o.c("Passing event to registered event handler (FE)", o960Var.c(str2), o960Var.a(bundle));
            cn1.x(this.f);
            lng lngVar = this.f;
            lngVar.getClass();
            try {
                ((w950) lngVar.c).K1(j, bundle, str, str2);
                return;
            } catch (RemoteException e2) {
                ln60 ln60Var2 = ((AppMeasurementDynamiteService) lngVar.d).b;
                if (ln60Var2 != null) {
                    qc60 qc60Var = ln60Var2.j;
                    ln60.e(qc60Var);
                    qc60Var.k.a(e2, "Event interceptor threw exception");
                    return;
                }
                return;
            }
        }
        if (ln60Var.h()) {
            int iZ1 = Q1().Z1(str2);
            if (iZ1 != 0) {
                j().j.a(o960Var.c(str2), "Invalid event name. Event will not be logged (FE)");
                Q1();
                String strJ3 = qy60.j2(40, str2, true);
                length = str2 != null ? str2.length() : 0;
                ln60Var.r();
                qy60.y2(vp40Var, null, iZ1, "_ev", strJ3, length);
                return;
            }
            Bundle bundleE2 = Q1().e2(str2, bundle, Collections.unmodifiableList(Arrays.asList("_o", "_sn", "_sc", "_si")), z3);
            cn1.x(bundleE2);
            if (W1().c2(false) != null && "_ae".equals(str2)) {
                kl8 kl8Var = X1().h;
                ((ln60) ((vv60) kl8Var.e).c).o.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j4 = jElapsedRealtime - kl8Var.c;
                kl8Var.c = jElapsedRealtime;
                if (j4 > 0) {
                    Q1().m2(bundleE2, j4);
                }
            }
            if (!"auto".equals(str) && "_ssr".equals(str2)) {
                qy60 qy60VarQ1 = Q1();
                String string2 = bundleE2.getString("_ffr");
                if (ldx.a(string2)) {
                    string2 = null;
                } else if (string2 != null) {
                    string2 = string2.trim();
                }
                if (Objects.equals(string2, qy60VarQ1.K1().y.p())) {
                    qy60VarQ1.j().o.b("Not logging duplicate session_start_with_rollout event");
                    return;
                }
                qy60VarQ1.K1().y.t(string2);
            } else if ("_ae".equals(str2)) {
                String strP = Q1().K1().y.p();
                if (!TextUtils.isEmpty(strP)) {
                    bundleE2.putString("_ffr", strP);
                }
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(bundleE2);
            if (ln60Var.h.e2(null, se40.N0)) {
                vv60 vv60VarX1 = X1();
                vv60VarX1.S1();
                zD = vv60VarX1.f;
            } else {
                zD = K1().v.d();
            }
            if (K1().s.a() <= 0) {
                uq60Var = this;
                j2 = 0;
                bundleArr = null;
                vl8Var = vl8Var2;
                j3 = j;
            } else if (K1().Z1(j) && zD) {
                j().p.b("Current session is expired, remove the session number, ID, and engagement time");
                vl8Var2.getClass();
                vl8Var = vl8Var2;
                j2 = 0;
                bundleArr = null;
                j3 = j;
                c2(System.currentTimeMillis(), null, "auto", "_sid");
                vl8Var.getClass();
                c2(System.currentTimeMillis(), null, "auto", "_sno");
                vl8Var.getClass();
                c2(System.currentTimeMillis(), null, "auto", "_se");
                uq60Var = this;
                uq60Var.K1().t.b(0L);
            } else {
                uq60Var = this;
                vl8Var = vl8Var2;
                j2 = 0;
                bundleArr = null;
                j3 = j;
            }
            if (bundleE2.getLong("extend_session", j2) == 1) {
                uq60Var.j().p.b("EXTEND_SESSION param attached: initiate a new session or extend the current active session");
                vv60 vv60Var = ln60Var.l;
                ln60.d(vv60Var);
                vv60Var.g.k(j3);
            }
            ArrayList arrayList2 = new ArrayList(bundleE2.keySet());
            Collections.sort(arrayList2);
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                String str3 = (String) obj;
                if (str3 != null) {
                    uq60Var.Q1();
                    Object obj2 = bundleE2.get(str3);
                    if (obj2 instanceof Bundle) {
                        bundleArr2 = new Bundle[]{(Bundle) obj2};
                    } else if (obj2 instanceof Parcelable[]) {
                        Parcelable[] parcelableArr = (Parcelable[]) obj2;
                        bundleArr2 = (Bundle[]) Arrays.copyOf(parcelableArr, parcelableArr.length, Bundle[].class);
                    } else if (obj2 instanceof ArrayList) {
                        ArrayList arrayList3 = (ArrayList) obj2;
                        bundleArr2 = (Bundle[]) arrayList3.toArray(new Bundle[arrayList3.size()]);
                    } else {
                        bundleArr2 = bundleArr;
                    }
                    if (bundleArr2 != null) {
                        bundleE2.putParcelableArray(str3, bundleArr2);
                    }
                }
            }
            int i3 = 0;
            while (i3 < arrayList.size()) {
                Bundle bundleD2 = (Bundle) arrayList.get(i3);
                String str4 = i3 != 0 ? "_ep" : str2;
                bundleD2.putString("_o", str);
                if (z2) {
                    bundleD2 = uq60Var.Q1().d2(bundleD2);
                }
                Bundle bundle2 = bundleD2;
                long j5 = j3;
                ArrayList arrayList4 = arrayList;
                zzbf zzbfVar = new zzbf(str4, new zzbe(bundle2), str, j5);
                ou60 ou60VarQ = ln60Var.q();
                ou60VarQ.getClass();
                ou60VarQ.S1();
                ou60VarQ.Y1();
                q860 q860VarP = ((ln60) ou60VarQ.c).p();
                q860VarP.getClass();
                Parcel parcelObtain = Parcel.obtain();
                zzbfVar.writeToParcel(parcelObtain, 0);
                byte[] bArrMarshall = parcelObtain.marshall();
                parcelObtain.recycle();
                if (bArrMarshall.length > 131072) {
                    q860VarP.j().i.b("Event is too long for local database. Sending event directly to service");
                    zC2 = false;
                } else {
                    zC2 = q860VarP.c2(0, bArrMarshall);
                }
                ou60VarQ.c2(new sj60(ou60VarQ, ou60VarQ.n2(true), zC2, (AbstractSafeParcelable) zzbfVar, (byte) 2));
                if (!zEquals) {
                    Iterator it = uq60Var.g.iterator();
                    while (it.hasNext()) {
                        ((lq60) it.next()).a(j, new Bundle(bundle2), str, str2);
                    }
                }
                i3++;
                arrayList = arrayList4;
                j3 = j;
            }
            if (uq60Var.W1().c2(false) == null || !"_ae".equals(str2)) {
                return;
            }
            vv60 vv60VarX2 = uq60Var.X1();
            vl8Var.getClass();
            vv60VarX2.h.m(SystemClock.elapsedRealtime(), true, true);
        }
    }

    public final void h2(String str, String str2, Bundle bundle) {
        ((ln60) this.c).o.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        cn1.u(str);
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str);
        bundle2.putLong("creation_timestamp", jCurrentTimeMillis);
        if (str2 != null) {
            bundle2.putString("expired_event_name", str2);
            bundle2.putBundle("expired_event_params", bundle);
        }
        m().d2(new fr60(this, bundle2));
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
    
        if (r1 > 500) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0086, code lost:
    
        if (r2 > 500) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i2(java.lang.String r15, java.lang.String r16, android.os.Bundle r17, boolean r18, boolean r19, long r20) {
        /*
            Method dump skipped, instruction units count: 440
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uq60.i2(java.lang.String, java.lang.String, android.os.Bundle, boolean, boolean, long):void");
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0025  */
    public final void j2(String str, String str2, Object obj, boolean z, long j) {
        int iO2;
        int length;
        ln60 ln60Var = (ln60) this.c;
        String str3 = str == null ? "app" : str;
        if (z) {
            iO2 = Q1().O2(str2);
        } else {
            qy60 qy60VarQ1 = Q1();
            if (!qy60VarQ1.W2("user property", str2)) {
                iO2 = 6;
            } else if (!qy60VarQ1.K2("user property", u84.r, null, str2)) {
                iO2 = 15;
            } else if (qy60VarQ1.B2(24, "user property", str2)) {
                iO2 = 0;
            } else {
                iO2 = 6;
            }
        }
        vp40 vp40Var = this.x;
        if (iO2 != 0) {
            Q1();
            String strJ2 = qy60.j2(24, str2, true);
            length = str2 != null ? str2.length() : 0;
            ln60Var.r();
            qy60.y2(vp40Var, null, iO2, "_ev", strJ2, length);
            return;
        }
        if (obj == null) {
            m().d2(new g7z(this, str3, str2, null, j, (byte) 2));
            return;
        }
        int iY1 = Q1().Y1(obj, str2);
        if (iY1 == 0) {
            Object objV2 = Q1().V2(obj, str2);
            if (objV2 != null) {
                m().d2(new g7z(this, str3, str2, objV2, j, (byte) 2));
                return;
            }
            return;
        }
        Q1();
        String strJ3 = qy60.j2(24, str2, true);
        length = ((obj instanceof String) || (obj instanceof CharSequence)) ? String.valueOf(obj).length() : 0;
        ln60Var.r();
        qy60.y2(vp40Var, null, iY1, "_ev", strJ3, length);
    }

    public final /* synthetic */ void k2(List list) {
        S1();
        if (Build.VERSION.SDK_INT >= 30) {
            SparseArray sparseArrayD2 = K1().d2();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                zzno zznoVar = (zzno) it.next();
                if (!sparseArrayD2.contains(zznoVar.d) || ((Long) sparseArrayD2.get(zznoVar.d)).longValue() < zznoVar.c) {
                    q2().add(zznoVar);
                }
            }
            v2();
        }
    }

    public final void l2(i540 i540Var, boolean z) {
        z250 z250Var = new z250(this, i540Var, false, (byte) 17);
        if (!z) {
            m().d2(z250Var);
        } else {
            S1();
            z250Var.run();
        }
    }

    public final void m2(zp60 zp60Var) {
        S1();
        boolean z = (zp60Var.i(xp60.ANALYTICS_STORAGE) && zp60Var.i(xp60.AD_STORAGE)) || ((ln60) this.c).q().j2();
        ln60 ln60Var = (ln60) this.c;
        dn60 dn60Var = ln60Var.k;
        ln60.e(dn60Var);
        dn60Var.S1();
        if (z != ln60Var.E) {
            ln60 ln60Var2 = (ln60) this.c;
            dn60 dn60Var2 = ln60Var2.k;
            ln60.e(dn60Var2);
            dn60Var2.S1();
            ln60Var2.E = z;
            uj60 uj60VarK1 = K1();
            uj60VarK1.S1();
            Boolean boolValueOf = uj60VarK1.c2().contains("measurement_enabled_from_api") ? Boolean.valueOf(uj60VarK1.c2().getBoolean("measurement_enabled_from_api", true)) : null;
            if (!z || boolValueOf == null || boolValueOf.booleanValue()) {
                f2(Boolean.valueOf(z), false);
            }
        }
    }

    public final void n2(zp60 zp60Var, long j, boolean z) {
        zp60 zp60Var2;
        boolean z2;
        zp60 zp60VarJ;
        boolean zK;
        boolean z3;
        Y1();
        int i = zp60Var.b;
        if (i != -10) {
            gq60 gq60Var = (gq60) zp60Var.a.get(xp60.AD_STORAGE);
            if (gq60Var == null) {
                gq60Var = gq60.UNINITIALIZED;
            }
            gq60 gq60Var2 = gq60.UNINITIALIZED;
            if (gq60Var == gq60Var2) {
                gq60 gq60Var3 = (gq60) zp60Var.a.get(xp60.ANALYTICS_STORAGE);
                if (gq60Var3 == null) {
                    gq60Var3 = gq60Var2;
                }
                if (gq60Var3 == gq60Var2) {
                    j().m.b("Ignoring empty consent settings");
                    return;
                }
            }
        }
        synchronized (this.j) {
            try {
                zp60Var2 = this.p;
                z2 = false;
                if (zp60.h(i, zp60Var2.b)) {
                    zK = zp60Var.k(this.p, (xp60[]) zp60Var.a.keySet().toArray(new xp60[0]));
                    xp60 xp60Var = xp60.ANALYTICS_STORAGE;
                    if (zp60Var.i(xp60Var) && !this.p.i(xp60Var)) {
                        z2 = true;
                    }
                    zp60VarJ = zp60Var.j(this.p);
                    this.p = zp60VarJ;
                    z3 = z2;
                    z2 = true;
                } else {
                    zp60VarJ = zp60Var;
                    zK = false;
                    z3 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z2) {
            j().n.a(zp60VarJ, "Ignoring lower-priority consent settings, proposed settings");
            return;
        }
        long andIncrement = this.q.getAndIncrement();
        if (zK) {
            t(null);
            ft60 ft60Var = new ft60(this, zp60VarJ, j, andIncrement, z3, zp60Var2);
            if (!z) {
                m().e2(ft60Var);
                return;
            } else {
                S1();
                ft60Var.run();
                return;
            }
        }
        tt60 tt60Var = new tt60(this, zp60VarJ, andIncrement, z3, zp60Var2);
        if (z) {
            S1();
            tt60Var.run();
        } else if (i == 30 || i == -10) {
            m().e2(tt60Var);
        } else {
            m().d2(tt60Var);
        }
    }

    public final PriorityQueue q2() {
        PriorityQueue priorityQueue = this.n;
        if (priorityQueue != null) {
            return priorityQueue;
        }
        PriorityQueue priorityQueue2 = new PriorityQueue(Comparator.comparing(new rq60(), new yj30((byte) 14)));
        this.n = priorityQueue2;
        return priorityQueue2;
    }

    public final void r2() {
        S1();
        Y1();
        ln60 ln60Var = (ln60) this.c;
        if (ln60Var.h()) {
            Boolean boolD2 = ln60Var.h.d2("google_analytics_deferred_deep_link_enabled");
            byte b = 1;
            if (boolD2 != null && boolD2.booleanValue()) {
                j().o.b("Deferred Deep Link feature enabled.");
                dn60 dn60VarM = m();
                xn60 xn60Var = new xn60(b);
                xn60Var.c = this;
                dn60VarM.d2(xn60Var);
            }
            ou60 ou60VarQ = ln60Var.q();
            ou60VarQ.S1();
            ou60VarQ.Y1();
            zzo zzoVarN2 = ou60VarQ.n2(true);
            ((ln60) ou60VarQ.c).p().c2(3, new byte[0]);
            ou60VarQ.c2(new bv60(ou60VarQ, zzoVarN2, (byte) 0));
            this.t = false;
            uj60 uj60VarK1 = K1();
            uj60VarK1.S1();
            String string = uj60VarK1.c2().getString("previous_os_version", null);
            ((ln60) uj60VarK1.c).n().V1();
            String str = Build.VERSION.RELEASE;
            if (!TextUtils.isEmpty(str) && !str.equals(string)) {
                SharedPreferences.Editor editorEdit = uj60VarK1.c2().edit();
                editorEdit.putString("previous_os_version", str);
                editorEdit.apply();
            }
            if (TextUtils.isEmpty(string)) {
                return;
            }
            ln60Var.n().V1();
            if (string.equals(str)) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_po", string);
            x2("auto", "_ou", bundle);
        }
    }

    public final void s2() {
        ln60 ln60Var = (ln60) this.c;
        if (!(ln60Var.b.getApplicationContext() instanceof Application) || this.e == null) {
            return;
        }
        ((Application) ln60Var.b.getApplicationContext()).unregisterActivityLifecycleCallbacks(this.e);
    }

    public final void t(String str) {
        this.i.set(str);
    }

    public final void t2() {
        pz60.a();
        if (((ln60) this.c).h.e2(null, se40.H0)) {
            if (m().f2()) {
                j().h.b("Cannot get trigger URIs from analytics worker thread");
                return;
            }
            if (sju.k()) {
                j().h.b("Cannot get trigger URIs from main thread");
                return;
            }
            Y1();
            j().p.b("Getting trigger URIs (FE)");
            AtomicReference atomicReference = new AtomicReference();
            dn60 dn60VarM = m();
            xq60 xq60Var = new xq60();
            xq60Var.d = this;
            xq60Var.c = atomicReference;
            dn60VarM.Y1(atomicReference, 5000L, "get trigger URIs", xq60Var);
            List list = (List) atomicReference.get();
            if (list == null) {
                j().h.b("Timed out waiting for get trigger URIs");
                return;
            }
            dn60 dn60VarM2 = m();
            z250 z250Var = new z250();
            z250Var.c = this;
            z250Var.d = list;
            dn60VarM2.d2(z250Var);
        }
    }

    public final void u2() {
        String string;
        int i;
        int i2;
        int i3;
        String string2;
        int i4;
        int i5;
        int i6;
        Bundle bundle;
        int i7;
        Bundle bundle2;
        S1();
        j().o.b("Handle tcf update.");
        SharedPreferences sharedPreferencesB2 = K1().b2();
        HashMap map = new HashMap();
        try {
            string = sharedPreferencesB2.getString("IABTCF_VendorConsents", WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR);
        } catch (ClassCastException unused) {
            string = WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR;
        }
        if (!WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR.equals(string) && string.length() > 754) {
            map.put("GoogleConsent", String.valueOf(string.charAt(754)));
        }
        try {
            i = sharedPreferencesB2.getInt("IABTCF_gdprApplies", -1);
        } catch (ClassCastException unused2) {
            i = -1;
        }
        if (i != -1) {
            map.put("gdprApplies", String.valueOf(i));
        }
        try {
            i2 = sharedPreferencesB2.getInt("IABTCF_EnableAdvertiserConsentMode", -1);
        } catch (ClassCastException unused3) {
            i2 = -1;
        }
        if (i2 != -1) {
            map.put("EnableAdvertiserConsentMode", String.valueOf(i2));
        }
        try {
            i3 = sharedPreferencesB2.getInt("IABTCF_PolicyVersion", -1);
        } catch (ClassCastException unused4) {
            i3 = -1;
        }
        if (i3 != -1) {
            map.put("PolicyVersion", String.valueOf(i3));
        }
        try {
            string2 = sharedPreferencesB2.getString("IABTCF_PurposeConsents", WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR);
        } catch (ClassCastException unused5) {
            string2 = WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR;
        }
        if (!WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR.equals(string2)) {
            map.put("PurposeConsents", string2);
        }
        try {
            i4 = sharedPreferencesB2.getInt("IABTCF_CmpSdkID", -1);
        } catch (ClassCastException unused6) {
            i4 = -1;
        }
        if (i4 != -1) {
            map.put("CmpSdkID", String.valueOf(i4));
        }
        jw60 jw60Var = new jw60(map);
        j().p.a(jw60Var, "Tcf preferences read");
        uj60 uj60VarK1 = K1();
        uj60VarK1.S1();
        String string3 = uj60VarK1.c2().getString("stored_tcf_param", "");
        String strA = jw60Var.a();
        if (strA.equals(string3)) {
            return;
        }
        SharedPreferences.Editor editorEdit = uj60VarK1.c2().edit();
        editorEdit.putString("stored_tcf_param", strA);
        editorEdit.apply();
        HashMap map2 = jw60Var.a;
        if ("1".equals(map2.get("GoogleConsent")) && "1".equals(map2.get("gdprApplies")) && "1".equals(map2.get("EnableAdvertiserConsentMode"))) {
            int iB = jw60Var.b();
            if (iB < 0) {
                bundle2 = Bundle.EMPTY;
            } else {
                String str = (String) map2.get("PurposeConsents");
                if (TextUtils.isEmpty(str)) {
                    bundle2 = Bundle.EMPTY;
                } else {
                    bundle = new Bundle();
                    String str2 = "denied";
                    if (str.length() > 0) {
                        bundle.putString(xp60.AD_STORAGE.zze, str.charAt(0) == '1' ? "granted" : "denied");
                    }
                    if (str.length() > 3) {
                        i6 = 2;
                        bundle.putString(xp60.AD_PERSONALIZATION.zze, (str.charAt(2) == '1' && str.charAt(3) == '1') ? "granted" : "denied");
                    } else {
                        i6 = 2;
                    }
                    if (str.length() <= 6 || iB < 4) {
                        i5 = 0;
                    } else {
                        String str3 = xp60.AD_USER_DATA.zze;
                        i5 = 0;
                        if (str.charAt(0) == '1' && str.charAt(6) == '1') {
                            str2 = "granted";
                        }
                        bundle.putString(str3, str2);
                    }
                }
            }
            jw60Var = jw60Var;
            bundle = bundle2;
            i5 = 0;
            i6 = 2;
        } else {
            jw60Var = jw60Var;
            i5 = 0;
            i6 = 2;
            bundle = Bundle.EMPTY;
        }
        j().p.a(bundle, "Consent generated from Tcf");
        if (bundle != Bundle.EMPTY) {
            ((ln60) this.c).o.getClass();
            e2(bundle, -30, System.currentTimeMillis());
        }
        Bundle bundle3 = new Bundle();
        StringBuilder sb = new StringBuilder("1");
        try {
            String str4 = (String) map2.get("CmpSdkID");
            i7 = !TextUtils.isEmpty(str4) ? Integer.parseInt(str4) : -1;
        } catch (NumberFormatException unused7) {
        }
        if (i7 < 0 || i7 > 4095) {
            sb.append("00");
        } else {
            sb.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt((i7 >> 6) & 63));
            sb.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i7 & 63));
        }
        int iB2 = jw60Var.b();
        if (iB2 < 0 || iB2 > 63) {
            sb.append("0");
        } else {
            sb.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(iB2));
        }
        if ("1".equals(map2.get("gdprApplies"))) {
            i5 = i6;
        }
        int i8 = i5 | 4;
        if ("1".equals(map2.get("EnableAdvertiserConsentMode"))) {
            i8 = i5 | 12;
        }
        sb.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i8));
        bundle3.putString("_tcfd", sb.toString());
        x2("auto", "_tcf", bundle3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void v2() {
        zzno zznoVar;
        S1();
        boolean z = false;
        Object[] objArr = 0;
        this.o = false;
        if (q2().isEmpty() || this.k || (zznoVar = (zzno) q2().poll()) == null) {
            return;
        }
        String str = zznoVar.b;
        qy60 qy60VarQ1 = Q1();
        uok uokVarA = qy60VarQ1.h;
        if (uokVarA == null) {
            uokVarA = uok.a(((ln60) qy60VarQ1.c).b);
            qy60VarQ1.h = uokVarA;
        }
        if (uokVarA == null) {
            return;
        }
        this.k = true;
        j().p.a(str, "Registering trigger URI");
        lpi lpiVarD = uokVarA.d(Uri.parse(str));
        if (lpiVarD == null) {
            this.k = false;
            q2().add(zznoVar);
            return;
        }
        if (!((ln60) this.c).h.e2(null, se40.M0)) {
            SparseArray sparseArrayD2 = K1().d2();
            sparseArrayD2.put(zznoVar.d, Long.valueOf(zznoVar.c));
            K1().Y1(sparseArrayD2);
        }
        lpiVarD.k(new a6e(lpiVarD, new m330(this, zznoVar, z, (byte) 24), objArr == true ? 1 : 0), new b1h(this));
    }

    public final void w2(Bundle bundle, long j) {
        ln60 ln60Var = (ln60) this.c;
        cn1.x(bundle);
        Bundle bundle2 = new Bundle(bundle);
        if (!TextUtils.isEmpty(bundle2.getString("app_id"))) {
            j().k.b("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove("app_id");
        nz50.a(bundle2, "app_id", String.class, null);
        nz50.a(bundle2, "origin", String.class, null);
        nz50.a(bundle2, "name", String.class, null);
        nz50.a(bundle2, "value", Object.class, null);
        nz50.a(bundle2, "trigger_event_name", String.class, null);
        nz50.a(bundle2, "trigger_timeout", Long.class, 0L);
        nz50.a(bundle2, "timed_out_event_name", String.class, null);
        nz50.a(bundle2, "timed_out_event_params", Bundle.class, null);
        nz50.a(bundle2, "triggered_event_name", String.class, null);
        nz50.a(bundle2, "triggered_event_params", Bundle.class, null);
        nz50.a(bundle2, "time_to_live", Long.class, 0L);
        nz50.a(bundle2, "expired_event_name", String.class, null);
        nz50.a(bundle2, "expired_event_params", Bundle.class, null);
        cn1.u(bundle2.getString("name"));
        cn1.u(bundle2.getString("origin"));
        cn1.x(bundle2.get("value"));
        bundle2.putLong("creation_timestamp", j);
        String string = bundle2.getString("name");
        Object obj = bundle2.get("value");
        if (Q1().O2(string) != 0) {
            j().h.a(ln60Var.n.g(string), "Invalid conditional user property name");
            return;
        }
        if (Q1().Y1(obj, string) != 0) {
            j().h.c("Invalid conditional user property value", ln60Var.n.g(string), obj);
            return;
        }
        Object objV2 = Q1().V2(obj, string);
        if (objV2 == null) {
            j().h.c("Unable to normalize conditional user property value", ln60Var.n.g(string), obj);
            return;
        }
        nz50.b(bundle2, objV2);
        long j2 = bundle2.getLong("trigger_timeout");
        if (!TextUtils.isEmpty(bundle2.getString("trigger_event_name")) && (j2 > 15552000000L || j2 < 1)) {
            j().h.c("Invalid conditional user property timeout", ln60Var.n.g(string), Long.valueOf(j2));
            return;
        }
        long j3 = bundle2.getLong("time_to_live");
        if (j3 > 15552000000L || j3 < 1) {
            j().h.c("Invalid conditional user property time to live", ln60Var.n.g(string), Long.valueOf(j3));
        } else {
            m().d2(new z250(this, bundle2, false, (byte) 16));
        }
    }

    public final void x2(String str, String str2, Bundle bundle) {
        S1();
        ((ln60) this.c).o.getClass();
        b2(System.currentTimeMillis(), bundle, str, str2);
    }
}
