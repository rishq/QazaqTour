package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.ClientApi;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.client.zzfq;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.internal.ads.zzfhr;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class kt50 {
    public final ClientApi a;
    public final Context b;
    public final int c;
    public final ui40 d;
    public zzfq e;
    public final es40 g;
    public final lt50 i;
    public final ScheduledExecutorService k;
    public qt50 n;
    public final vl8 o;
    public final /* synthetic */ byte p;
    public final ConcurrentLinkedQueue h = new ConcurrentLinkedQueue();
    public final AtomicBoolean f = new AtomicBoolean(true);
    public final AtomicBoolean j = new AtomicBoolean(false);
    public final AtomicBoolean l = new AtomicBoolean(true);
    public final AtomicBoolean m = new AtomicBoolean(false);

    public kt50(ClientApi clientApi, Context context, int i, ui40 ui40Var, zzfq zzfqVar, es40 es40Var, ScheduledExecutorService scheduledExecutorService, lt50 lt50Var, vl8 vl8Var, byte b) {
        this.p = b;
        this.a = clientApi;
        this.b = context;
        this.c = i;
        this.d = ui40Var;
        this.e = zzfqVar;
        this.g = es40Var;
        this.k = scheduledExecutorService;
        this.i = lt50Var;
        this.o = vl8Var;
    }

    public final synchronized void a(zze zzeVar) {
        this.j.set(false);
        int i = zzeVar.b;
        if (i != 1 && i != 8 && i != 10 && i != 11) {
            c(true);
            return;
        }
        zzfq zzfqVar = this.e;
        zvz.V("Preloading " + zzfqVar.c + ", for adUnitId:" + zzfqVar.b + ", Ad load failed. Stop preloading due to non-retriable error:");
        this.f.set(false);
    }

    public final synchronized void b() {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            st50 st50Var = (st50) it.next();
            long j = st50Var.b;
            long j2 = st50Var.d;
            st50Var.c.getClass();
            if (System.currentTimeMillis() >= j + j2) {
                it.remove();
            }
        }
    }

    public final synchronized void c(boolean z) {
        try {
            lt50 lt50Var = this.i;
            if (lt50Var.c <= Math.max(lt50Var.d, ((Integer) qb40.d.c.a(xa40.z)).intValue()) || lt50Var.e < lt50Var.b) {
                if (z) {
                    lt50 lt50Var2 = this.i;
                    double d = lt50Var2.e;
                    lt50Var2.e = Math.min((long) (d + d), lt50Var2.b);
                    lt50Var2.c++;
                }
                ScheduledExecutorService scheduledExecutorService = this.k;
                tt50 tt50Var = new tt50(this, (byte) 1);
                lt50 lt50Var3 = this.i;
                double d2 = lt50Var3.e;
                double d3 = 0.2d * d2;
                long j = (long) (d2 + d3);
                long j2 = (long) (d2 - d3);
                scheduledExecutorService.schedule(tt50Var, j2 + ((long) (lt50Var3.f.nextDouble() * ((j - j2) + 1))), TimeUnit.MILLISECONDS);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final /* bridge */ vd50 d(Object obj) {
        switch (this.p) {
            case 0:
                try {
                    return ((r640) obj).d();
                } catch (RemoteException e) {
                    zvz.S("Failed to get response info for the app open ad.", e);
                    return null;
                }
            case 1:
                try {
                    return ((mo40) obj).a();
                } catch (RemoteException e2) {
                    zvz.S("Failed to get response info for  the interstitial ad.", e2);
                    return null;
                }
            default:
                try {
                    return ((jn40) obj).i();
                } catch (RemoteException e3) {
                    zvz.S("Failed to get response info for the rewarded ad.", e3);
                    return null;
                }
        }
    }

    public final n660 e(Context context) {
        switch (this.p) {
            case 0:
                n660 n660Var = new n660();
                ngn ngnVar = new ngn(context);
                zzr zzrVarZ = zzr.Z();
                String str = this.e.b;
                mo40 mo40VarY3 = this.a.Y3(ngnVar, zzrVarZ, str, this.d, this.c);
                if (mo40VarY3 != null) {
                    try {
                        zn50 zn50Var = (zn50) mo40VarY3;
                        zn50Var.Q0(new jt50(this, n660Var, this.e));
                        zn50Var.G1(this.e.d);
                    } catch (RemoteException e) {
                        zvz.X("Failed to load app open ad.", e);
                        n660Var.e(new zzfhr());
                    }
                    break;
                } else {
                    n660Var.e(new zzfhr());
                }
                return n660Var;
            case 1:
                n660 n660Var2 = new n660();
                ngn ngnVar2 = new ngn(context);
                zzr zzrVar = new zzr();
                String str2 = this.e.b;
                mo40 mo40VarQ3 = this.a.q3(ngnVar2, zzrVar, str2, this.d, this.c);
                if (mo40VarQ3 != null) {
                    try {
                        ((rj50) mo40VarQ3).e2(this.e.d, new mt50(this, n660Var2, (rj50) mo40VarQ3));
                    } catch (RemoteException e2) {
                        zvz.X("Failed to load interstitial ad.", e2);
                        n660Var2.e(new zzfhr());
                    }
                    break;
                } else {
                    n660Var2.e(new zzfhr());
                }
                return n660Var2;
            default:
                n660 n660Var3 = new n660();
                ngn ngnVar3 = new ngn(context);
                String str3 = this.e.b;
                jn40 jn40VarV1 = this.a.V1(ngnVar3, str3, this.d, this.c);
                vt50 vt50Var = new vt50(this, n660Var3, (cp50) jn40VarV1);
                if (jn40VarV1 != null) {
                    try {
                        ((cp50) jn40VarV1).V3(this.e.d, vt50Var);
                    } catch (RemoteException unused) {
                        zvz.W("Failed to load rewarded ad.");
                        n660Var3.e(new zzfhr());
                    }
                    break;
                } else {
                    n660Var3.e(new zzfhr());
                }
                return n660Var3;
        }
    }

    public final synchronized Object f() {
        lt50 lt50Var = this.i;
        lt50Var.e = lt50Var.a;
        lt50Var.c = 0L;
        st50 st50Var = (st50) this.h.poll();
        this.m.set(st50Var != null);
        h();
        if (st50Var == null) {
            return null;
        }
        return st50Var.a;
    }

    public final synchronized String g() {
        String str;
        Object obj;
        synchronized (this) {
            st50 st50Var = (st50) this.h.peek();
            str = null;
            obj = st50Var == null ? null : st50Var.a;
        }
        return str;
        vd50 vd50VarD = obj == null ? null : d(obj);
        if (vd50VarD instanceof r050) {
            str = ((r050) vd50VarD).e;
        }
        return str;
    }

    public final synchronized void h() {
        Activity activity;
        n660 n660VarE;
        try {
            b();
            l();
            if (!this.j.get() && this.f.get() && this.h.size() < this.e.e) {
                this.j.set(true);
                wgw wgwVar = g470.A.f;
                synchronized (wgwVar.d) {
                    try {
                        a640 a640Var = (a640) wgwVar.e;
                        activity = a640Var != null ? a640Var.b : null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (activity == null) {
                    zvz.W("Empty activity context at preloading: ".concat(String.valueOf(this.e.b)));
                    n660VarE = e(this.b);
                } else {
                    n660VarE = e(activity);
                }
                n660VarE.k(new d660(n660VarE, new vp40((Object) this, (byte) 11), (byte) 0), this.k);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void i() {
        this.f.set(true);
        this.l.set(true);
        this.k.submit(new tt50(this, (byte) 1));
    }

    public final synchronized void j(int i) {
        try {
            cn1.p(i > 0);
            zzfq zzfqVar = this.e;
            String str = zzfqVar.b;
            int i2 = zzfqVar.c;
            zzm zzmVar = zzfqVar.d;
            if (i <= 0) {
                i = zzfqVar.e;
            }
            this.e = new zzfq(str, i2, zzmVar, i);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void k(Object obj) {
        st50 st50Var = new st50(obj, this.o);
        this.h.add(st50Var);
        vl8 vl8Var = this.o;
        vd50 vd50VarD = d(obj);
        vl8Var.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        m170.l.post(new tt50(this, (byte) 0));
        this.k.execute(new hr30(this, jCurrentTimeMillis, vd50VarD));
        this.k.schedule(new tt50(this, (byte) 1), (st50Var.d + Math.min(Math.max(((Long) qb40.d.c.a(xa40.v)).longValue(), -900000L), 10000L)) - (System.currentTimeMillis() - st50Var.b), TimeUnit.MILLISECONDS);
    }

    public final synchronized void l() {
        if (this.m.get() && this.h.isEmpty()) {
            this.m.set(false);
            m170.l.post(new tt50(this, (byte) 2));
            this.k.execute(new tt50(this, (byte) 3));
        }
    }
}
