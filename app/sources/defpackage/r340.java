package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.internal.ads.zzbsv;
import com.google.android.gms.internal.ads.zzbxr;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class r340 extends yo40 {
    public static final ArrayList I = new ArrayList(Arrays.asList("/aclk", "/pcs/click", "/dbm/clk"));
    public static final ArrayList J = new ArrayList(Arrays.asList(".doubleclick.net", ".googleadservices.com"));
    public static final ArrayList K = new ArrayList(Arrays.asList("/pagead/adview", "/pcs/view", "/pagead/conversion", "/dbm/ad"));
    public static final ArrayList L = new ArrayList(Arrays.asList(".doubleclick.net", ".googleadservices.com", ".googlesyndication.com"));
    public final ArrayList A;
    public final ArrayList B;
    public final AtomicBoolean C;
    public final AtomicBoolean D;
    public final AtomicInteger E;
    public final w4g F;
    public final rx60 G;
    public final tp50 H;
    public final av40 c;
    public Context d;
    public final x340 e;
    public final eq50 f;
    public final pq50 g;
    public final pp40 h;
    public final ScheduledExecutorService i;
    public zzbsv j;
    public Point k;
    public Point l;
    public final sa50 m;
    public final it50 n;
    public final boolean o;
    public final boolean p;
    public final boolean q;
    public final boolean r;
    public final String s;
    public final String t;
    public final AtomicInteger u;
    public final VersionInfoParcel v;
    public String w;
    public final String x;
    public final ArrayList y;
    public final ArrayList z;

    public r340(av40 av40Var, Context context, x340 x340Var, pq50 pq50Var, pp40 pp40Var, ScheduledExecutorService scheduledExecutorService, sa50 sa50Var, it50 it50Var, VersionInfoParcel versionInfoParcel, w4g w4gVar, eq50 eq50Var, rx60 rx60Var, tp50 tp50Var) {
        ArrayList arrayListI4;
        super("com.google.android.gms.ads.internal.signals.ISignalGenerator");
        this.k = new Point();
        this.l = new Point();
        this.u = new AtomicInteger(0);
        this.C = new AtomicBoolean(false);
        this.D = new AtomicBoolean(false);
        this.E = new AtomicInteger(0);
        this.c = av40Var;
        this.d = context;
        this.e = x340Var;
        this.f = eq50Var;
        this.g = pq50Var;
        this.h = pp40Var;
        this.i = scheduledExecutorService;
        this.m = sa50Var;
        this.n = it50Var;
        this.v = versionInfoParcel;
        this.F = w4gVar;
        qa40 qa40Var = xa40.R6;
        qb40 qb40Var = qb40.d;
        this.o = ((Boolean) qb40Var.c.a(qa40Var)).booleanValue();
        qa40 qa40Var2 = xa40.Q6;
        wa40 wa40Var = qb40Var.c;
        this.p = ((Boolean) wa40Var.a(qa40Var2)).booleanValue();
        this.q = ((Boolean) wa40Var.a(xa40.T6)).booleanValue();
        this.r = ((Boolean) wa40Var.a(xa40.V6)).booleanValue();
        this.s = (String) wa40Var.a(xa40.U6);
        this.t = (String) wa40Var.a(xa40.W6);
        this.x = (String) wa40Var.a(xa40.X6);
        this.G = rx60Var;
        this.H = tp50Var;
        if (((Boolean) wa40Var.a(xa40.Y6)).booleanValue()) {
            this.y = i4((String) wa40Var.a(xa40.Z6));
            this.z = i4((String) wa40Var.a(xa40.a7));
            this.A = i4((String) wa40Var.a(xa40.b7));
            arrayListI4 = i4((String) wa40Var.a(xa40.c7));
        } else {
            this.y = I;
            this.z = J;
            this.A = K;
            arrayListI4 = L;
        }
        this.B = arrayListI4;
    }

    public static boolean h4(Uri uri, List list, List list2) {
        String host = uri.getHost();
        String path = uri.getPath();
        if (host != null && path != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (path.contains((String) it.next())) {
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (host.endsWith((String) it2.next())) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final ArrayList i4(String str) {
        String[] strArrSplit = TextUtils.split(str, ",");
        ArrayList arrayList = new ArrayList();
        for (String str2 : strArrSplit) {
            if (!nz50.c(str2)) {
                arrayList.add(str2);
            }
        }
        return arrayList;
    }

    public static final Uri j4(Uri uri, String str, String str2) {
        String string = uri.toString();
        int iIndexOf = string.indexOf("&adurl=");
        if (iIndexOf == -1) {
            iIndexOf = string.indexOf("?adurl=");
        }
        if (iIndexOf == -1) {
            return uri.buildUpon().appendQueryParameter(str, str2).build();
        }
        int i = iIndexOf + 1;
        StringBuilder sb = new StringBuilder(string.substring(0, i));
        rr4.B(sb, str, "=", str2, "&");
        sb.append(string.substring(i));
        return Uri.parse(sb.toString());
    }

    public static hs50 k4(lpi lpiVar, zzbxr zzbxrVar) {
        if (is50.a() && ((Boolean) xb40.e.e()).booleanValue()) {
            try {
                hs50 hs50Var = (hs50) ((nv40) ha50.j(lpiVar)).a.g();
                String str = zzbxrVar.c;
                zzm zzmVar = zzbxrVar.e;
                hs50Var.d(new ArrayList(Collections.singletonList(str)));
                hs50Var.b(zzmVar == null ? "" : zzmVar.q);
                hs50Var.f(zzmVar.n);
                return hs50Var;
            } catch (ExecutionException e) {
                g470.A.g.h("SignalGeneratorImpl.getConfiguredCriticalUserJourney", e);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:28:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ec  */
    @Override // defpackage.zo40
    public final void I3(h7g h7gVar, zzbxr zzbxrVar, wo40 wo40Var) {
        int i;
        lpi lpiVarD;
        lpi lpiVar;
        lpi lpiVarH;
        Bundle bundle = new Bundle();
        qa40 qa40Var = xa40.b2;
        qb40 qb40Var = qb40.d;
        wa40 wa40Var = qb40Var.c;
        wa40 wa40Var2 = qb40Var.c;
        if (((Boolean) wa40Var.a(qa40Var)).booleanValue()) {
            bundle.putLong(fa50.PUBLIC_API_CALL.zza(), zzbxrVar.e.A);
            n830.k(g470.A, bundle, fa50.DYNAMITE_ENTER.zza());
        }
        Context context = (Context) ngn.E3(h7gVar);
        this.d = context;
        ds50 ds50VarA = cs50.a(22, context);
        ds50VarA.e();
        byte b = 0;
        if (((Boolean) wa40Var2.a(xa40.h7)).booleanValue() && zzbxrVar.e.d.getBoolean("optimize_for_app_start", false) && Objects.equals(p2j.Q(zzbxrVar.e), "requester_type_8")) {
            i = zzbxrVar.f != 2 ? 1 : 2;
        } else {
            i = 0;
        }
        if ("UNKNOWN".equals(zzbxrVar.c)) {
            List arrayList = new ArrayList();
            qa40 qa40Var2 = xa40.g7;
            if (!((String) wa40Var2.a(qa40Var2)).isEmpty()) {
                arrayList = Arrays.asList(((String) wa40Var2.a(qa40Var2)).split(","));
            }
            if (arrayList.contains(p2j.Q(zzbxrVar.e))) {
                e660 e660VarD = ha50.d(new IllegalArgumentException("Unknown format is no longer supported."));
                lpiVarD = ha50.d(new IllegalArgumentException("Unknown format is no longer supported."));
                lpiVar = e660VarD;
            } else if (((Boolean) wa40Var2.a(xa40.Ja)).booleanValue()) {
                pp40 pp40Var = qp40.a;
                lpi lpiVarB = pp40Var.b(new sqd(this, zzbxrVar, i, bundle));
                lpiVarH = ha50.h(lpiVarB, new ry30(b), pp40Var);
                lpiVar = lpiVarB;
            } else {
                nv40 nv40VarB4 = b4(this.d, zzbxrVar.b, zzbxrVar.c, zzbxrVar.d, zzbxrVar.e, i, zzbxrVar.g, bundle, zzbxrVar);
                f660 f660VarE = ha50.e(nv40VarB4);
                lpiVarD = (lpi) nv40VarB4.b.g();
                lpiVar = f660VarE;
            }
            lpiVarH = lpiVarD;
        } else if (((Boolean) wa40Var2.a(xa40.Ja)).booleanValue()) {
            pp40 pp40Var2 = qp40.a;
            lpi lpiVarB2 = pp40Var2.b(new sqd(this, zzbxrVar, i, bundle));
            lpiVarH = ha50.h(lpiVarB2, new ry30(b), pp40Var2);
            lpiVar = lpiVarB2;
        } else {
            nv40 nv40VarB5 = b4(this.d, zzbxrVar.b, zzbxrVar.c, zzbxrVar.d, zzbxrVar.e, i, zzbxrVar.g, bundle, zzbxrVar);
            f660 f660VarE2 = ha50.e(nv40VarB5);
            lpiVarD = (lpi) nv40VarB5.b.g();
            lpiVar = f660VarE2;
            lpiVarH = lpiVarD;
        }
        lpiVarH.k(new d660(lpiVarH, new f2w((byte) 14, (Object) this, (Object) lpiVar, (Object) zzbxrVar, (Object) wo40Var, (Object) ds50VarA, false), b), this.c.a());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:30:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ee  */
    public final nv40 b4(Context context, String str, String str2, zzr zzrVar, zzm zzmVar, int i, String str3, Bundle bundle, zzbxr zzbxrVar) {
        zzr zzrVar2;
        cq50 cq50Var = new cq50();
        boolean zEquals = "REWARDED".equals(str2);
        ee20 ee20Var = cq50Var.o;
        if (zEquals) {
            ee20Var.b = (byte) 2;
        } else if ("REWARDED_INTERSTITIAL".equals(str2)) {
            ee20Var.b = (byte) 3;
        }
        av40 av40Var = this.c.b;
        m050 m050Var = new m050();
        m050Var.a = context;
        cq50Var.c = str == null ? "adUnitId" : str;
        cq50Var.a = zzmVar == null ? new zzm(8, -1L, new Bundle(), -1, new ArrayList(), false, -1, false, null, null, null, null, new Bundle(), new Bundle(), new ArrayList(), null, null, false, null, -1, null, new ArrayList(), 60000, null, x6t.DEFAULT.getValue(), 0L) : zzmVar;
        if (zzrVar == null) {
            switch (str2) {
                case "NATIVE":
                    zzrVar2 = zzr.e0();
                    break;
                case "APP_OPEN_AD":
                    zzrVar2 = zzr.Z();
                    break;
                case "REWARDED":
                case "REWARDED_INTERSTITIAL":
                    zzrVar2 = new zzr("reward_mb", 0, 0, true, 0, 0, null, false, false, false, false, false, false, false, false);
                    break;
                case "BANNER":
                    zzrVar2 = new zzr(context, wo.h);
                    break;
                default:
                    zzrVar2 = new zzr();
                    break;
            }
        } else {
            zzrVar2 = zzrVar;
        }
        cq50Var.b = zzrVar2;
        cq50Var.s = true;
        cq50Var.t = bundle;
        m050Var.b = cq50Var.a();
        m050Var.g = i;
        m050 m050Var2 = new m050(m050Var);
        tnt tntVar = new tnt();
        tntVar.b = str2;
        tntVar.c = str3;
        tntVar.d = zzbxrVar;
        mxt mxtVar = new mxt();
        mxtVar.b = (String) tntVar.b;
        mxtVar.c = (String) tntVar.c;
        mxtVar.d = (zzbxr) tntVar.d;
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        return new nv40(av40Var, mxtVar, m050Var2);
    }

    public final a660 c4(String str) {
        t850[] t850VarArr = new t850[1];
        lpi lpiVarA = this.g.a();
        zt30 zt30Var = new zt30(this, t850VarArr, str, (byte) 0);
        pp40 pp40Var = this.h;
        y460 y460VarH = ha50.h(lpiVarA, zt30Var, pp40Var);
        y460VarH.k(new b6e(this, t850VarArr, (byte) 17), pp40Var);
        return ha50.b(ha50.g((a660) ha50.i(a660.r(y460VarH), ((Integer) qb40.d.c.a(xa40.p7)).intValue(), TimeUnit.MILLISECONDS, this.i), new ew30((byte) 2), pp40Var), Exception.class, new ew30((byte) 3), pp40Var);
    }

    public final void d4() {
        r340 r340Var;
        lpi lpiVarF;
        byte b = 0;
        if (((Boolean) hc40.c.e()).booleanValue()) {
            rx60 rx60Var = this.G;
            synchronized (rx60Var) {
                rx60Var.c(true);
                rx60Var.c(false);
            }
            return;
        }
        if (((Boolean) qb40.d.c.a(xa40.Ja)).booleanValue()) {
            lpiVarF = ha50.f(new gfz((Object) this, (byte) 6), qp40.a);
            r340Var = this;
        } else {
            r340Var = this;
            lpiVarF = (lpi) r340Var.b4(this.d, null, jo.BANNER.name(), null, null, 0, null, new Bundle(), null).b.g();
        }
        yg20 yg20Var = new yg20(r340Var, (byte) 5);
        lpiVarF.k(new d660(lpiVarF, yg20Var, b), r340Var.c.a());
    }

    public final void e4() {
        qa40 qa40Var = xa40.j9;
        qb40 qb40Var = qb40.d;
        wa40 wa40Var = qb40Var.c;
        wa40 wa40Var2 = qb40Var.c;
        if (!((Boolean) wa40Var.a(qa40Var)).booleanValue() || ((Boolean) wa40Var2.a(xa40.m9)).booleanValue()) {
            return;
        }
        if (((Boolean) wa40Var2.a(xa40.q9)).booleanValue() && this.C.getAndSet(true)) {
            return;
        }
        d4();
    }

    public final void f4(ArrayList arrayList, h7g h7gVar, nl40 nl40Var, boolean z) {
        ArrayList arrayList2;
        ArrayList arrayList3;
        lpi lpiVarH;
        Map map;
        if (!((Boolean) qb40.d.c.a(xa40.o7)).booleanValue()) {
            zvz.W("The updating URL feature is not enabled.");
            try {
                ll40 ll40Var = (ll40) nl40Var;
                Parcel parcelL0 = ll40Var.l0();
                parcelL0.writeString("The updating URL feature is not enabled.");
                ll40Var.E1(2, parcelL0);
                return;
            } catch (RemoteException e) {
                zvz.U("", e);
                return;
            }
        }
        Iterator it = arrayList.iterator();
        byte b = 0;
        int i = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            arrayList2 = this.z;
            arrayList3 = this.y;
            if (!zHasNext) {
                break;
            } else if (h4((Uri) it.next(), arrayList3, arrayList2)) {
                i++;
            }
        }
        byte b2 = 1;
        if (i > 1) {
            zvz.W("Multiple google urls found: ".concat(String.valueOf(arrayList)));
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Uri uri = (Uri) it2.next();
            if (h4(uri, arrayList3, arrayList2)) {
                yq30 yq30Var = new yq30(this, uri, h7gVar, b2);
                pp40 pp40Var = this.h;
                lpi lpiVarB = pp40Var.b(yq30Var);
                zzbsv zzbsvVar = this.j;
                if (zzbsvVar == null || (map = zzbsvVar.c) == null || map.isEmpty()) {
                    zvz.V("Asset view map is empty.");
                    lpiVarH = lpiVarB;
                } else {
                    lpiVarH = ha50.h(lpiVarB, new nw30(this, b), pp40Var);
                }
            } else {
                zvz.W("Not a Google URL: ".concat(String.valueOf(uri)));
                lpiVarH = ha50.e(uri);
            }
            arrayList4.add(lpiVarH);
        }
        h560 h560Var = new h560(o160.t(arrayList4), true);
        h560Var.k(new d660(h560Var, new s140(this, nl40Var, z, b2), b), this.c.a());
    }

    public final void g4(ArrayList arrayList, h7g h7gVar, nl40 nl40Var, boolean z) {
        Map map;
        if (!((Boolean) qb40.d.c.a(xa40.o7)).booleanValue()) {
            try {
                ll40 ll40Var = (ll40) nl40Var;
                Parcel parcelL0 = ll40Var.l0();
                parcelL0.writeString("The updating URL feature is not enabled.");
                ll40Var.E1(2, parcelL0);
                return;
            } catch (RemoteException e) {
                zvz.U("", e);
                return;
            }
        }
        yq30 yq30Var = new yq30(this, arrayList, h7gVar, (byte) 3);
        pp40 pp40Var = this.h;
        lpi lpiVarB = pp40Var.b(yq30Var);
        zzbsv zzbsvVar = this.j;
        if (zzbsvVar == null || (map = zzbsvVar.c) == null || map.isEmpty()) {
            zvz.V("Asset view map is empty.");
        } else {
            lpiVarB = ha50.h(lpiVarB, new nw30(this, (byte) 1), pp40Var);
        }
        byte b = 0;
        lpiVarB.k(new d660(lpiVarB, new s140(this, nl40Var, z, b), b), this.c.a());
    }
}
