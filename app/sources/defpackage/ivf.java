package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import android.util.AttributeSet;
import android.view.View;
import ch.qos.logback.core.CoreConstants;
import com.google.android.gms.ads.internal.client.zzfx;
import com.google.android.gms.ads.internal.client.zzr;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ivf {
    public final /* synthetic */ byte a = 2;
    public String b;
    public boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;
    public Object k;
    public Object l;
    public Object m;
    public final Object n;

    public ivf(i23 i23Var, AttributeSet attributeSet, boolean z) {
        zzr zzrVar;
        w2l w2lVar = w2l.x;
        this.d = new oi40();
        this.f = new xg20();
        this.g = new io(this);
        this.n = i23Var;
        this.e = w2lVar;
        this.l = null;
        new AtomicBoolean(false);
        if (attributeSet != null) {
            Context context = i23Var.getContext();
            try {
                dw60 dw60Var = new dw60(context, attributeSet);
                wo[] woVarArr = (wo[]) dw60Var.b;
                if (!z && woVarArr.length != 1) {
                    throw new IllegalArgumentException("The adSizes XML attribute is only allowed on PublisherAdViews.");
                }
                this.j = woVarArr;
                this.b = (String) dw60Var.c;
                if (i23Var.isInEditMode()) {
                    sp50 sp50Var = ua40.f.a;
                    wo woVar = ((wo[]) this.j)[0];
                    if (woVar.equals(wo.p)) {
                        zzrVar = new zzr("invalid", 0, 0, false, 0, 0, null, false, false, false, true, false, false, false, false);
                    } else {
                        zzrVar = new zzr(context, woVar);
                        zzrVar.k = false;
                    }
                    sp50Var.getClass();
                    sp50.e(i23Var, zzrVar, "Ads by Google", -16777216, -1);
                }
            } catch (IllegalArgumentException e) {
                sp50 sp50Var2 = ua40.f.a;
                zzr zzrVar2 = new zzr(context, wo.h);
                String message = e.getMessage();
                String message2 = e.getMessage();
                sp50Var2.getClass();
                if (message2 != null) {
                    zvz.W(message2);
                }
                sp50.e(i23Var, zzrVar2, message, -65536, -16777216);
            }
        }
    }

    public static Uri.Builder g(Uri uri, j9x j9xVar) {
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        String str = j9xVar.a;
        if (str != null) {
            builderClearQuery.authority(str);
        }
        TreeMap treeMap = new TreeMap();
        for (String str2 : uri.getQueryParameterNames()) {
            String queryParameter = uri.getQueryParameter(str2);
            queryParameter.getClass();
            treeMap.put(str2, queryParameter);
        }
        treeMap.putAll(j9xVar.b);
        for (Map.Entry entry : treeMap.entrySet()) {
            builderClearQuery.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        return builderClearQuery;
    }

    public static void j(i9x i9xVar, List list, nfg nfgVar, nfg nfgVar2) {
        Uri uriBuild;
        j9x j9xVar = i9xVar.c;
        xfg xfgVar = j9xVar.d;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ewf ewfVar = (ewf) it.next();
            Uri uri = (Uri) ewfVar.b.get(i9xVar.a);
            String str = ewfVar.a.b;
            uri.getClass();
            if (xfgVar.containsKey(str)) {
                uriBuild = (Uri) xfgVar.get(str);
                uriBuild.getClass();
            } else {
                uriBuild = g(uri, j9xVar).build();
            }
            if (uriBuild != null) {
                nfgVar.b(uriBuild);
                nfgVar2.b(uri);
            }
        }
    }

    public static zzr o(Context context, wo[] woVarArr) {
        for (wo woVar : woVarArr) {
            if (woVar.equals(wo.p)) {
                return new zzr("invalid", 0, 0, false, 0, 0, null, false, false, false, true, false, false, false, false);
            }
        }
        zzr zzrVar = new zzr(context, woVarArr);
        zzrVar.k = false;
        return zzrVar;
    }

    public boolean a(long j) {
        if (!this.c || ((sfg) this.k) == null) {
            return false;
        }
        String str = this.b;
        k(j);
        if (this.b.equals(str)) {
            return false;
        }
        ((HashSet) this.m).add(str);
        n3y n3yVar = (n3y) this.n;
        n3yVar.a.postDelayed(new om8(this, str, (byte) 23), j);
        return true;
    }

    public Bundle b() {
        Bundle bundle = (Bundle) this.f;
        if (bundle == null) {
            return null;
        }
        aaa.b.getClass();
        Pair[] pairArr = new Pair[0];
        Bundle bundleX = ut3.X((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        waj.a0(bundleX, bundle);
        return bundleX;
    }

    public fgl c() {
        fgl fglVar = new fgl(0);
        xpu xpuVar = uq50.c;
        nml nmlVar = (nml) this.d;
        LinkedHashMap linkedHashMap = fglVar.a;
        linkedHashMap.put(xpuVar, nmlVar);
        linkedHashMap.put(uq50.d, nmlVar);
        Bundle bundleB = b();
        if (bundleB != null) {
            linkedHashMap.put(uq50.e, bundleB);
        }
        return fglVar;
    }

    public il20 d() {
        return (kqu) this.m;
    }

    public p8i e() {
        return (p8i) this.k;
    }

    public fqu f() {
        return ((gqu) this.j).b;
    }

    public ll20 h() {
        if (!this.c) {
            k530.f("You cannot access the NavBackStackEntry's ViewModels until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).");
            return null;
        }
        if (((p8i) this.k).d == k7i.DESTROYED) {
            k530.f("You cannot access the NavBackStackEntry's ViewModels after the NavBackStackEntry is destroyed.");
            return null;
        }
        wml wmlVar = (wml) this.h;
        if (wmlVar == null) {
            k530.f("You must call setViewModelStore() on your NavHostController before accessing the ViewModelStore of a navigation graph.");
            return null;
        }
        String str = this.b;
        LinkedHashMap linkedHashMap = wmlVar.c;
        ll20 ll20Var = (ll20) linkedHashMap.get(str);
        if (ll20Var != null) {
            return ll20Var;
        }
        ll20 ll20Var2 = new ll20();
        linkedHashMap.put(str, ll20Var2);
        return ll20Var2;
    }

    public void i(long j) {
        ox50 ox50Var = (ox50) this.e;
        String str = this.b;
        mn8 mn8Var = (mn8) ox50Var.c;
        boolean z = j == -9223372036854775807L && mn8Var.t == null;
        for (ln8 ln8Var : mn8Var.e.values()) {
            Uri uriB = j != -9223372036854775807L ? ln8Var.a.b() : null;
            if (uriB == null) {
                ln8Var.f(str, z);
            } else {
                ln8Var.a(uriB, j, str);
            }
        }
    }

    public void k(long j) {
        String str = this.b;
        ofg ofgVarListIterator = ((sfg) this.k).listIterator(0);
        while (ofgVarListIterator.hasNext()) {
            String str2 = (String) ofgVarListIterator.next();
            if (j == -9223372036854775807L || !str2.equals(str)) {
                if (((HashSet) this.l).contains(str2) && !((HashSet) this.m).contains(str2)) {
                    this.b = str2;
                    break;
                }
            }
        }
        if (this.b.equals(str)) {
            return;
        }
        i(j);
    }

    public void l(k7i k7iVar) {
        k7iVar.getClass();
        this.l = k7iVar;
        n();
    }

    public void m() {
        vl40 vl40Var = (vl40) this.d;
        mq50 mq50Var = (mq50) vl40Var.k;
        if (mq50Var != null) {
            mq50Var.z(null);
            vl40Var.k = null;
        }
        n3y n3yVar = (n3y) vl40Var.j;
        if (n3yVar != null) {
            n3yVar.f();
            vl40Var.j = null;
        }
        vl40Var.g = null;
        vl40Var.i = null;
        vl40Var.h = null;
        vl40Var.b = false;
        ((n3y) this.n).f();
        this.c = false;
    }

    public void n() {
        gqu gquVar = (gqu) this.j;
        if (!this.c) {
            gquVar.a.d();
            this.c = true;
            if (((wml) this.h) != null) {
                uq50.C((nml) this.d);
            }
            gquVar.a((Bundle) this.i);
        }
        int iOrdinal = ((k7i) this.g).ordinal();
        int iOrdinal2 = ((k7i) this.l).ordinal();
        p8i p8iVar = (p8i) this.k;
        if (iOrdinal < iOrdinal2) {
            p8iVar.h((k7i) this.g);
        } else {
            p8iVar.h((k7i) this.l);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00f6 A[Catch: RemoteException -> 0x00f4, TRY_LEAVE, TryCatch #0 {RemoteException -> 0x00f4, blocks: (B:27:0x00c2, B:29:0x00c8, B:31:0x00d6, B:33:0x00e8, B:36:0x00f6), top: B:50:0x00c2, outer: #1 }] */
    public void p(nz3 nz3Var) {
        i23 i23Var = (i23) this.n;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (((mo40) this.l) == null) {
                if (((wo[]) this.j) == null || this.b == null) {
                    throw new IllegalStateException("The ad size and ad unit ID must be set before loadAd is called.");
                }
                Context context = i23Var.getContext();
                zzr zzrVarO = o(context, (wo[]) this.j);
                mo40 mo40Var = "search_v2".equals(zzrVarO.b) ? (mo40) new sz30(ua40.f.b, context, zzrVarO, this.b).d(context, false) : (mo40) new py30(ua40.f.b, context, zzrVarO, this.b, (oi40) this.d).d(context, false);
                this.l = mo40Var;
                mo40Var.E2(new r560((io) this.g));
                pq30 pq30Var = (pq30) this.h;
                if (pq30Var != null) {
                    ((mo40) this.l).s3(new w740(pq30Var));
                }
                dn1 dn1Var = (dn1) this.k;
                if (dn1Var != null) {
                    ((mo40) this.l).T0(new w540(dn1Var));
                }
                if (((ai20) this.m) != null) {
                    ((mo40) this.l).p2(new zzfx((ai20) this.m));
                }
                ((mo40) this.l).g3(new ix50());
                ((mo40) this.l).W3(this.c);
                mo40 mo40Var2 = (mo40) this.l;
                if (mo40Var2 != null) {
                    try {
                        h7g h7gVarR = mo40Var2.r();
                        if (h7gVarR != null) {
                            if (((Boolean) ac40.d.e()).booleanValue()) {
                                if (((Boolean) qb40.d.c.a(xa40.Oa)).booleanValue()) {
                                    sp50.b.post(new m650((Object) this, (Object) h7gVarR, (byte) 5));
                                } else {
                                    i23Var.addView((View) ngn.E3(h7gVarR));
                                }
                            } else {
                                i23Var.addView((View) ngn.E3(h7gVarR));
                            }
                        }
                    } catch (RemoteException e) {
                        zvz.Y("#007 Could not call remote method.", e);
                    }
                }
            }
            nz3Var.d = jCurrentTimeMillis;
            mo40 mo40Var3 = (mo40) this.l;
            if (mo40Var3 == null) {
                throw null;
            }
            w2l w2lVar = (w2l) this.e;
            Context context2 = i23Var.getContext();
            w2lVar.getClass();
            mo40Var3.G1(w2l.f1(context2, nz3Var));
        } catch (RemoteException e2) {
            zvz.Y("#007 Could not call remote method.", e2);
        }
    }

    public void q(pq30 pq30Var) {
        try {
            this.h = pq30Var;
            mo40 mo40Var = (mo40) this.l;
            if (mo40Var != null) {
                mo40Var.s3(pq30Var != null ? new w740(pq30Var) : null);
            }
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        }
    }

    public void r(wo... woVarArr) {
        i23 i23Var = (i23) this.n;
        this.j = woVarArr;
        try {
            mo40 mo40Var = (mo40) this.l;
            if (mo40Var != null) {
                mo40Var.a1(o(i23Var.getContext(), (wo[]) this.j));
            }
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        }
        i23Var.requestLayout();
    }

    public void s(dn1 dn1Var) {
        try {
            this.k = dn1Var;
            mo40 mo40Var = (mo40) this.l;
            if (mo40Var != null) {
                mo40Var.T0(dn1Var != null ? new w540(dn1Var) : null);
            }
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        }
    }

    public String toString() {
        switch (this.a) {
            case 1:
                StringBuilder sb = new StringBuilder();
                sb.append(tos.a.b(nml.class).A());
                sb.append("(" + this.b + CoreConstants.RIGHT_PARENTHESIS_CHAR);
                sb.append(" destination=");
                sb.append((enl) this.e);
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public ivf(nml nmlVar) {
        this.d = nmlVar;
        this.e = nmlVar.c;
        this.f = nmlVar.d;
        this.g = nmlVar.e;
        this.h = nmlVar.f;
        this.b = nmlVar.g;
        this.i = nmlVar.h;
        this.j = new gqu(new hqu(nmlVar, new de1(nmlVar, (byte) 21)));
        v2y v2yVarB = myh.b(new guk((byte) 15));
        this.k = new p8i(nmlVar, true);
        this.l = k7i.INITIALIZED;
        this.m = (kqu) v2yVarB.getValue();
        this.n = myh.b(new guk((byte) 16));
    }

    public ivf(kx50 kx50Var, mn8 mn8Var, ox50 ox50Var, nl8 nl8Var) {
        this.d = new vl40(new hvf(kx50Var));
        this.e = ox50Var;
        this.f = nl8Var;
        sfg sfgVarD = mn8Var.d(0);
        sfgVarD.getClass();
        this.g = sfgVarD;
        sfg sfgVarD2 = mn8Var.d(1);
        sfgVarD2.getClass();
        this.h = sfgVarD2;
        sfg sfgVarD3 = mn8Var.d(2);
        sfgVarD3.getClass();
        this.i = sfgVarD3;
        sfg sfgVarD4 = mn8Var.d(3);
        sfgVarD4.getClass();
        this.j = sfgVarD4;
        ln1.F(!sfgVarD.isEmpty());
        ewf ewfVar = (ewf) sfgVarD.get(0);
        ewfVar.getClass();
        this.l = new HashSet(ewfVar.a());
        this.m = new HashSet();
        this.n = new n3y(new Handler(va20.x(), null));
        this.b = ((ewf) sfgVarD.get(0)).d;
    }
}
