package defpackage;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.os.Looper;
import android.os.RemoteException;
import android.os.SystemClock;
import android.webkit.WebView;
import com.google.android.gms.internal.ads.zzhs;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class kd50 implements Runnable {
    public final /* synthetic */ byte b;
    public Object c;

    public kd50(xu50 xu50Var) {
        this.b = HttpConstants.CR;
        this.c = xu50Var.e;
    }

    private final void a() {
        cf7 cf7Var = (cf7) this.c;
        if (((ux50) cf7Var.j) != null) {
            ((x860) cf7Var.e).d("Unbind from service.", new Object[0]);
            Context context = (Context) cf7Var.d;
            csv csvVar = (csv) cf7Var.i;
            csvVar.getClass();
            context.unbindService(csvVar);
            cf7Var.b = false;
            cf7Var.j = null;
            cf7Var.i = null;
            synchronized (((ArrayList) cf7Var.f)) {
                ((ArrayList) cf7Var.f).clear();
            }
        }
    }

    private final void b() {
        nj60 nj60Var = (nj60) this.c;
        synchronized (nj60Var.d) {
            try {
                n4o n4oVar = (n4o) nj60Var.e;
                if (n4oVar != null) {
                    n4oVar.e();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void c() {
        mp60 mp60Var = (mp60) this.c;
        if (mp60Var.b) {
            if (!(mp60Var.i() && mp60Var.j()) && ((Boolean) vb40.b.e()).booleanValue()) {
                synchronized (mp60Var.a) {
                    try {
                        if (Looper.getMainLooper() == null) {
                            return;
                        }
                        d640 d640Var = mp60Var.e;
                        if (d640Var == null) {
                            d640Var = new d640();
                            mp60Var.e = d640Var;
                        }
                        synchronized (d640Var.d) {
                            try {
                                if (d640Var.b) {
                                    zvz.R("Content hash thread already started, quitting...");
                                } else {
                                    d640Var.b = true;
                                    d640Var.start();
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        zvz.V("start fetching content...");
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
    }

    private final void d() {
        et60 et60Var = (et60) this.c;
        try {
            synchronized (et60Var) {
            }
            try {
                et60Var.a.a(et60Var.b, et60Var.c);
            } finally {
                et60Var.a(true);
            }
        } catch (zzhs e) {
            uwm.R("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
            i1f.q(e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        lpi lpiVar;
        byte b = 3;
        boolean z = false;
        Object[] objArr = 0;
        byte b2 = 1;
        switch (this.b) {
            case 0:
                ((ed50) this.c).a();
                return;
            case 1:
                String str = "persistFlags";
                lpi lpiVarH = ((f2w) ((vwh) this.c).c).H();
                if (!((Boolean) qb40.d.c.a(xa40.t7)).booleanValue()) {
                    rp40.b(lpiVarH, "persistFlags");
                    return;
                } else {
                    lpiVarH.k(new d660(lpiVarH, new x860(b, str, z), objArr == true ? 1 : 0), qp40.g);
                    return;
                }
            case 2:
                ci50 ci50Var = (ci50) this.c;
                synchronized (ci50Var) {
                    ci50Var.a.getClass();
                    ci50Var.h = SystemClock.elapsedRealtime() - ci50Var.i;
                }
                return;
            case 3:
                ej50 ej50Var = (ej50) this.c;
                synchronized (ej50Var) {
                    ej50Var.b4(3, "Signal collection timeout.");
                }
                return;
            case 4:
                boolean zBooleanValue = ((Boolean) qb40.d.c.a(xa40.ba)).booleanValue();
                Throwable th = (Throwable) this.c;
                if (zBooleanValue) {
                    g470.A.g.i("TopicsSignalUnsampled.fetchTopicsSignal", th);
                    return;
                } else {
                    g470.A.g.g("TopicsSignal.fetchTopicsSignal", th);
                    return;
                }
            case 5:
                ((tn50) this.c).d.b1(qq50.e(6, null, null));
                return;
            case 6:
                ((mj50) this.c).D0();
                return;
            case 7:
                ((ao50) this.c).d.b1(qq50.e(6, null, null));
                return;
            case 8:
                ((qo50) this.c).d.b1(qq50.e(6, null, null));
                return;
            case 9:
                ((ap50) this.c).d.b1(qq50.e(6, null, null));
                return;
            case 10:
                ((vo50) this.c).D0();
                return;
            case 11:
                eg40 eg40Var = ((lr50) this.c).b.b;
                if (eg40Var != null) {
                    try {
                        eg40Var.v(1);
                        return;
                    } catch (RemoteException e) {
                        zvz.X("Could not notify onAdFailedToLoad event.", e);
                        return;
                    }
                }
                return;
            case 12:
                eg40 eg40Var2 = ((ct50) this.c).b;
                if (eg40Var2 != null) {
                    try {
                        eg40Var2.v(1);
                        return;
                    } catch (RemoteException e2) {
                        zvz.X("Could not notify onAdFailedToLoad event.", e2);
                        return;
                    }
                }
                return;
            case 13:
                ((WebView) this.c).destroy();
                return;
            case 14:
                ne20 ne20Var = ((ev50) this.c).e;
                hv50 hv50Var = new hv50(ne20Var);
                gv50 gv50Var = (gv50) ne20Var.d;
                hv50Var.a = gv50Var;
                ArrayDeque arrayDeque = (ArrayDeque) gv50Var.c;
                arrayDeque.add(hv50Var);
                if (((fv50) gv50Var.d) == null) {
                    fv50 fv50Var = (fv50) arrayDeque.poll();
                    gv50Var.d = fv50Var;
                    if (fv50Var != null) {
                        fv50Var.executeOnExecutor((ThreadPoolExecutor) gv50Var.b, new Object[0]);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                qn40 qn40Var = (qn40) this.c;
                if (qn40Var != null) {
                    try {
                        qn40Var.v(1);
                        return;
                    } catch (RemoteException e3) {
                        zvz.Y("#007 Could not call remote method.", e3);
                        return;
                    }
                }
                return;
            case 16:
                a();
                return;
            case 17:
                cf7 cf7Var = (cf7) ((csv) this.c).c;
                ((x860) cf7Var.e).d("unlinkToDeath", new Object[0]);
                ux50 ux50Var = (ux50) cf7Var.j;
                ux50Var.getClass();
                ((wm30) ux50Var).c.unlinkToDeath((mm30) cf7Var.h, 0);
                cf7Var.j = null;
                cf7Var.b = false;
                return;
            case 18:
                b();
                return;
            case 19:
                p660 p660Var = (p660) this.c;
                if (p660Var == null || (lpiVar = p660Var.i) == null) {
                    return;
                }
                this.c = null;
                if (lpiVar.isDone()) {
                    p660Var.j(lpiVar);
                    return;
                }
                try {
                    ScheduledFuture scheduledFuture = p660Var.j;
                    p660Var.j = null;
                    String str2 = "Timed out";
                    if (scheduledFuture != null) {
                        try {
                            long jAbs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                            if (jAbs > 10) {
                                str2 = "Timed out (timeout delayed by " + jAbs + " ms after scheduled time)";
                            }
                        } catch (Throwable th2) {
                            p660Var.e(new o660(str2));
                            throw th2;
                        }
                    }
                    p660Var.e(new o660(str2 + ": " + lpiVar.toString()));
                    lpiVar.cancel(true);
                    return;
                } catch (Throwable th3) {
                    lpiVar.cancel(true);
                    throw th3;
                }
            case 20:
                ((ax60) ((ni60) this.c).d).H();
                return;
            case 21:
                c();
                return;
            case 22:
                d();
                return;
            case 23:
                ((az60) this.c).a("Service disconnected");
                return;
            case 24:
                ow60 ow60Var = (ow60) this.c;
                ow60Var.i(ow60Var.g(), 1028, new q760((byte) 8));
                ow60Var.f.j();
                return;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                bw60 bw60Var = (bw60) this.c;
                dw60 dw60Var = bw60Var.d;
                long j = bw60Var.b;
                long j2 = bw60Var.c;
                ((vv60) dw60Var.c).S1();
                vv60 vv60Var = (vv60) dw60Var.c;
                kl8 kl8Var = vv60Var.h;
                vv60Var.j().o.b("Application going to the background");
                vv60Var.K1().v.c(true);
                vv60Var.S1();
                vv60Var.f = true;
                ln60 ln60Var = (ln60) vv60Var.c;
                if (!ln60Var.h.g2()) {
                    if (ln60Var.h.e2(null, se40.O0)) {
                        kl8Var.m(j2, false, false);
                        ((gw60) kl8Var.d).a();
                    } else {
                        ((gw60) kl8Var.d).a();
                        kl8Var.m(j2, false, false);
                    }
                }
                vv60Var.j().n.a(Long.valueOf(j), "Application backgrounded at: timestamp_millis");
                wu30 wu30Var = ln60Var.h;
                i460 i460Var = se40.c1;
                if (wu30Var.e2(null, i460Var)) {
                    uq60 uq60VarV1 = vv60Var.V1();
                    uq60VarV1.S1();
                    uq60VarV1.Y1();
                    ln60 ln60Var2 = (ln60) uq60VarV1.c;
                    if (ln60Var2.h.e2(null, i460Var)) {
                        ou60 ou60VarQ = ln60Var2.q();
                        ou60VarQ.S1();
                        ou60VarQ.Y1();
                        if (ou60VarQ.k2() && ou60VarQ.Q1().f() < 242600) {
                            return;
                        }
                        ou60 ou60VarQ2 = ln60Var2.q();
                        ou60VarQ2.S1();
                        ou60VarQ2.Y1();
                        ou60VarQ2.c2(new av60(ou60VarQ2, ou60VarQ2.n2(true), b2));
                        return;
                    }
                    return;
                }
                return;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ax60 ax60Var = (ax60) this.c;
                ax60Var.m().S1();
                bm60 bm60Var = new bm60();
                bm60Var.a = ax60Var.m;
                ax60Var.l = bm60Var;
                vy30 vy30Var = new vy30(ax60Var);
                vy30Var.s0();
                ax60Var.d = vy30Var;
                wu30 wu30VarT = ax60Var.T();
                mm60 mm60Var = ax60Var.b;
                cn1.x(mm60Var);
                wu30VarT.f = mm60Var;
                lv60 lv60Var = new lv60(ax60Var);
                lv60Var.s0();
                ax60Var.j = lv60Var;
                x170 x170Var = new x170(ax60Var);
                x170Var.s0();
                ax60Var.g = x170Var;
                pe60 pe60Var = new pe60(ax60Var, b2);
                pe60Var.s0();
                ax60Var.i = pe60Var;
                nw60 nw60Var = new nw60(ax60Var);
                nw60Var.s0();
                ax60Var.f = nw60Var;
                ax60Var.e = new ni60(ax60Var);
                if (ax60Var.s != ax60Var.t) {
                    ax60Var.j().h.c("Not all upload components initialized", Integer.valueOf(ax60Var.s), Integer.valueOf(ax60Var.t));
                }
                ax60Var.n = true;
                ax60Var.m().S1();
                vy30 vy30Var2 = ax60Var.d;
                ax60.A(vy30Var2);
                vy30Var2.g3();
                vy30 vy30Var3 = ax60Var.d;
                ax60.A(vy30Var3);
                vy30Var3.S1();
                vy30Var3.Y1();
                if (vy30Var3.F2()) {
                    i460 i460Var2 = se40.h0;
                    if (((Long) i460Var2.a(null)).longValue() != 0) {
                        SQLiteDatabase sQLiteDatabaseA2 = vy30Var3.a2();
                        ((ln60) vy30Var3.c).o.getClass();
                        int iDelete = sQLiteDatabaseA2.delete("trigger_uris", "abs(timestamp_millis - ?) > cast(? as integer)", new String[]{String.valueOf(System.currentTimeMillis()), String.valueOf(i460Var2.a(null))});
                        if (iDelete > 0) {
                            vy30Var3.j().p.a(Integer.valueOf(iDelete), "Deleted stale trigger uris. rowsDeleted");
                        }
                    }
                }
                if (ax60Var.j.j.a() == 0) {
                    kk60 kk60Var = ax60Var.j.j;
                    ax60Var.g().getClass();
                    kk60Var.b(System.currentTimeMillis());
                }
                ax60Var.H();
                return;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                o070 o070Var = (o070) this.c;
                if (o070Var.V >= 300000) {
                    ((q070) o070Var.l.c).g2 = true;
                    o070Var.V = 0L;
                    return;
                }
                return;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ln60 ln60Var3 = (ln60) this.c;
                qy60 qy60Var = ln60Var3.m;
                ln60.c(qy60Var);
                qy60Var.S1();
                if (qy60Var.e3() != 1) {
                    qc60 qc60Var = ln60Var3.j;
                    ln60.e(qc60Var);
                    qc60Var.k.b("registerTrigger called but app not eligible");
                    return;
                } else {
                    uq60 uq60Var = ln60Var3.q;
                    ln60.d(uq60Var);
                    xn60 xn60Var = new xn60(b);
                    xn60Var.c = uq60Var;
                    new Thread(xn60Var).start();
                    return;
                }
            default:
                e170 e170Var = (e170) this.c;
                synchronized (e170Var.a) {
                    try {
                        if (e170Var.m) {
                            return;
                        }
                        long j3 = e170Var.l - 1;
                        e170Var.l = j3;
                        if (j3 > 0) {
                            return;
                        }
                        if (j3 >= 0) {
                            e170Var.a();
                            return;
                        }
                        IllegalStateException illegalStateException = new IllegalStateException();
                        synchronized (e170Var.a) {
                            e170Var.n = illegalStateException;
                            break;
                        }
                        return;
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
        }
    }

    public /* synthetic */ kd50(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    public /* synthetic */ kd50(byte b) {
        this.b = b;
    }

    public /* synthetic */ kd50(gr60 gr60Var, et60 et60Var) {
        this.b = (byte) 22;
        this.c = et60Var;
    }

    public kd50(ni60 ni60Var, boolean z) {
        this.b = (byte) 20;
        this.c = ni60Var;
    }

    public kd50(ax60 ax60Var, sr1 sr1Var) {
        this.b = (byte) 26;
        this.c = ax60Var;
    }
}
