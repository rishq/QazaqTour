package defpackage;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.RemoteException;
import android.view.View;
import com.google.android.gms.ads.internal.client.zze;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class fx40 implements y050, q150, g150, pq30, e150, h450 {
    public final Context b;
    public final pp40 c;
    public final Executor d;
    public final ScheduledExecutorService e;
    public final zp50 f;
    public final fp50 g;
    public final ht50 h;
    public final hq50 i;
    public final x340 j;
    public final lb40 k;
    public final WeakReference l;
    public final WeakReference m;
    public final mxt n;
    public boolean o;
    public final AtomicBoolean p = new AtomicBoolean();

    public fx40(Context context, pp40 pp40Var, Executor executor, ScheduledExecutorService scheduledExecutorService, zp50 zp50Var, fp50 fp50Var, ht50 ht50Var, hq50 hq50Var, View view, gt40 gt40Var, x340 x340Var, lb40 lb40Var, mxt mxtVar) {
        this.b = context;
        this.c = pp40Var;
        this.d = executor;
        this.e = scheduledExecutorService;
        this.f = zp50Var;
        this.g = fp50Var;
        this.h = ht50Var;
        this.i = hq50Var;
        this.j = x340Var;
        this.l = new WeakReference(view);
        this.m = new WeakReference(gt40Var);
        this.k = lb40Var;
        this.n = mxtVar;
    }

    @Override // defpackage.q150
    public final synchronized void D0() {
        mxt mxtVar;
        long j;
        try {
            if (this.o) {
                ArrayList arrayList = new ArrayList(a());
                arrayList.addAll(this.g.f);
                this.i.a(this.h.b(this.f, this.g, true, null, null, arrayList));
            } else {
                hq50 hq50Var = this.i;
                ht50 ht50Var = this.h;
                zp50 zp50Var = this.f;
                fp50 fp50Var = this.g;
                hq50Var.a(ht50Var.a(zp50Var, fp50Var, fp50Var.m));
                if (((Boolean) qb40.d.c.a(xa40.B3)).booleanValue() && (mxtVar = this.n) != null) {
                    List list = ((fp50) mxtVar.c).m;
                    String strB = ((ci50) mxtVar.d).b();
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(ht50.c((String) it.next(), "@gw_adnetstatus@", strB));
                    }
                    ci50 ci50Var = (ci50) this.n.d;
                    synchronized (ci50Var) {
                        j = ci50Var.h;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(ht50.c((String) it2.next(), "@gw_ttr@", Long.toString(j, 10)));
                    }
                    hq50 hq50Var2 = this.i;
                    ht50 ht50Var2 = this.h;
                    mxt mxtVar2 = this.n;
                    hq50Var2.a(ht50Var2.a((zp50) mxtVar2.b, (fp50) mxtVar2.c, arrayList3));
                }
                hq50 hq50Var3 = this.i;
                ht50 ht50Var3 = this.h;
                zp50 zp50Var2 = this.f;
                fp50 fp50Var2 = this.g;
                hq50Var3.a(ht50Var3.a(zp50Var2, fp50Var2, fp50Var2.f));
            }
            this.o = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.g150
    public final void L() {
        if (this.p.compareAndSet(false, true)) {
            qa40 qa40Var = xa40.F3;
            qb40 qb40Var = qb40.d;
            wa40 wa40Var = qb40Var.c;
            wa40 wa40Var2 = qb40Var.c;
            int iIntValue = ((Integer) wa40Var.a(qa40Var)).intValue();
            if (iIntValue > 0) {
                g(iIntValue, ((Integer) wa40Var2.a(xa40.G3)).intValue());
            } else if (!((Boolean) wa40Var2.a(xa40.E3)).booleanValue()) {
                b();
            } else {
                this.d.execute(new dx40(this, (byte) 0));
            }
        }
    }

    @Override // defpackage.h450
    public final void Q() {
        fp50 fp50Var = this.g;
        this.i.a(this.h.a(this.f, fp50Var, fp50Var.u0));
    }

    public final List a() {
        List list = this.g.d;
        if (((Boolean) qb40.d.c.a(xa40.Za)).booleanValue()) {
            m170 m170Var = g470.A.c;
            Context context = this.b;
            if (m170.c(context)) {
                Object systemService = context.getSystemService("display");
                Integer numValueOf = systemService instanceof DisplayManager ? Integer.valueOf(((DisplayManager) systemService).getDisplays().length) : null;
                if (numValueOf != null) {
                    int iMin = Math.min(numValueOf.intValue(), 20);
                    ArrayList arrayList = new ArrayList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Uri.parse((String) it.next()).buildUpon().appendQueryParameter("dspct", Integer.toString(iMin)).toString());
                    }
                    return arrayList;
                }
            }
        }
        return list;
    }

    public final void b() {
        int i;
        fp50 fp50Var = this.g;
        List list = fp50Var.d;
        if (list == null || list.isEmpty()) {
            return;
        }
        qa40 qa40Var = xa40.w3;
        qb40 qb40Var = qb40.d;
        wa40 wa40Var = qb40Var.c;
        wa40 wa40Var2 = qb40Var.c;
        String strI = ((Boolean) wa40Var.a(qa40Var)).booleanValue() ? this.j.b.i(this.b, (View) this.l.get(), null) : null;
        boolean zBooleanValue = ((Boolean) wa40Var2.a(xa40.s0)).booleanValue();
        zp50 zp50Var = this.f;
        if ((zBooleanValue && ((hp50) zp50Var.b.d).h) || !((Boolean) bc40.h.e()).booleanValue()) {
            this.i.a(this.h.b(zp50Var, fp50Var, false, strI, null, a()));
            return;
        }
        if (((Boolean) bc40.g.e()).booleanValue() && ((i = fp50Var.b) == 1 || i == 2 || i == 5)) {
        }
        a660 a660Var = (a660) ha50.i(a660.r(f660.c), ((Long) wa40Var2.a(xa40.V0)).longValue(), TimeUnit.MILLISECONDS, this.e);
        a660Var.k(new d660(a660Var, new m330(this, strI, false, (byte) 11), (byte) 0), this.c);
    }

    @Override // defpackage.y050
    public final void c() {
        fp50 fp50Var = this.g;
        this.i.a(this.h.a(this.f, fp50Var, fp50Var.i));
    }

    @Override // defpackage.y050
    public final void d() {
        fp50 fp50Var = this.g;
        this.i.a(this.h.a(this.f, fp50Var, fp50Var.g));
    }

    @Override // defpackage.pq30
    public final void f0() {
        boolean zBooleanValue = ((Boolean) qb40.d.c.a(xa40.s0)).booleanValue();
        zp50 zp50Var = this.f;
        if ((zBooleanValue && ((hp50) zp50Var.b.d).h) || !((Boolean) bc40.d.e()).booleanValue()) {
            fp50 fp50Var = this.g;
            this.i.b(true == g470.A.g.a(this.b) ? 2 : 1, this.h.a(zp50Var, fp50Var, fp50Var.c));
        } else {
            lb40 lb40Var = this.k;
            lb40Var.getClass();
            l460 l460VarB = ha50.b(a660.r((a660) ha50.i(a660.r(f660.c), ((Long) bc40.c.e()).longValue(), TimeUnit.MILLISECONDS, lb40Var.c)), Throwable.class, new ew30((byte) 6), qp40.g);
            l460VarB.k(new d660(l460VarB, new qvy(this, (byte) 17), (byte) 0), this.c);
        }
    }

    public final void g(int i, int i2) {
        View view;
        if (i <= 0 || !((view = (View) this.l.get()) == null || view.getHeight() == 0 || view.getWidth() == 0)) {
            b();
        } else {
            this.e.schedule(new ex40(this, i, i2, (byte) 0), i2, TimeUnit.MILLISECONDS);
        }
    }

    @Override // defpackage.y050
    public final void k(qm40 qm40Var, String str, String str2) {
        aq50 aq50Var;
        fp50 fp50Var = this.g;
        List list = fp50Var.h;
        ht50 ht50Var = this.h;
        ht50Var.getClass();
        ArrayList arrayList = new ArrayList();
        ht50Var.h.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            String str3 = qm40Var.b;
            String string = Integer.toString(qm40Var.c);
            boolean zBooleanValue = ((Boolean) qb40.d.c.a(xa40.x3)).booleanValue();
            bgs vz50Var = dz50.b;
            if (zBooleanValue) {
                bq50 bq50Var = ht50Var.g;
                if (bq50Var != null && (aq50Var = bq50Var.a) != null) {
                    vz50Var = new vz50(aq50Var);
                }
            } else {
                aq50 aq50Var2 = ht50Var.f;
                if (aq50Var2 != null) {
                    vz50Var = new vz50(aq50Var2);
                }
            }
            String str4 = (String) vz50Var.a(new ew30((byte) 19)).b();
            String str5 = (String) vz50Var.a(new ew30((byte) 20)).b();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(ro40.d(ht50.c(ht50.c(ht50.c(ht50.c(ht50.c(ht50.c((String) it.next(), "@gw_rwd_userid@", Uri.encode(str4)), "@gw_rwd_custom_data@", Uri.encode(str5)), "@gw_tmstmp@", Long.toString(jCurrentTimeMillis)), "@gw_rwd_itm@", Uri.encode(str3)), "@gw_rwd_amt@", string), "@gw_sdkver@", ht50Var.b), ht50Var.e, fp50Var.W, fp50Var.w0));
            }
        } catch (RemoteException e) {
            zvz.U("Unable to determine award type and amount.", e);
        }
        this.i.a(arrayList);
    }

    @Override // defpackage.e150
    public final void l(zze zzeVar) {
        if (((Boolean) qb40.d.c.a(xa40.u1)).booleanValue()) {
            int i = zzeVar.b;
            fp50 fp50Var = this.g;
            List list = fp50Var.o;
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(ht50.c((String) it.next(), "@gw_mpe@", "2." + i));
            }
            this.i.a(this.h.a(this.f, fp50Var, arrayList));
        }
    }

    @Override // defpackage.y050
    public final void i() {
    }

    @Override // defpackage.y050
    public final void n() {
    }

    @Override // defpackage.y050
    public final void p() {
    }
}
