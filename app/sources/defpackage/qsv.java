package defpackage;

import android.os.Build;
import android.os.SystemClock;
import android.os.Trace;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class qsv implements isv {
    public volatile n620 A;
    public final zdk b;
    public final cr4 c;
    public final xs5 d;
    public final ysv e;
    public final swf f;
    public final ltp g;
    public final gsp h;
    public final ufy i;
    public final zt9 j;
    public final kbo k;
    public final aih l;
    public final hpk m;
    public final xxg n;
    public final vy2 o;
    public final swf p;
    public final b92 q;
    public boolean r;
    public final Object s;
    public final CopyOnWriteArrayList t;
    public volatile lbr u;
    public volatile p620 v;
    public volatile Long w;
    public kvf x;
    public kvf y;
    public kvf z;

    public qsv(obr obrVar, zdk zdkVar, cr4 cr4Var, xs5 xs5Var, ysv ysvVar, swf swfVar, ltp ltpVar, hsp hspVar, stg stgVar, ufy ufyVar, zt9 zt9Var, kbo kboVar, aih aihVar, hpk hpkVar, xxg xxgVar, vy2 vy2Var, swf swfVar2, b92 b92Var) {
        p620 o620Var;
        obrVar.getClass();
        xs5Var.getClass();
        ysvVar.getClass();
        ufyVar.getClass();
        kboVar.getClass();
        aihVar.getClass();
        this.b = zdkVar;
        this.c = cr4Var;
        this.d = xs5Var;
        this.e = ysvVar;
        this.f = swfVar;
        this.g = ltpVar;
        this.h = hspVar;
        this.i = ufyVar;
        this.j = zt9Var;
        this.k = kboVar;
        this.l = aihVar;
        this.m = hpkVar;
        this.n = xxgVar;
        this.o = vy2Var;
        this.p = swfVar2;
        this.q = b92Var;
        this.r = true;
        Object obj = new Object();
        this.s = obj;
        this.t = new CopyOnWriteArrayList();
        this.u = obrVar.c.b();
        this.v = ss4.z;
        synchronized (obj) {
            try {
                try {
                    d620 d620VarD = hpkVar.D();
                    boolean zV = d620VarD != null ? x9j.V(d620VarD, cr4Var) : false;
                    boolean zT = d620VarD != null ? x9j.T(d620VarD, cr4Var) : false;
                    if (d620VarD == null) {
                        o620Var = egc.A;
                    } else if (cr4Var.d() < d620VarD.a) {
                        ((zxg) xxgVar).c(owg.d, new IllegalStateException("Clock shifted backwards from previous user session."));
                        ((t4w) ((aih) hpkVar.c)).b(new pu10((byte) 7));
                        this.A = new m620(d620VarD.b, "clock_mismatch", d620VarD.h);
                        o620Var = egc.A;
                    } else {
                        boolean z = d620VarD.h;
                        if (z && !zV) {
                            this.A = new l620(d620VarD.b, z);
                            o620Var = new o620(d620VarD);
                        } else if (z || zV || zT) {
                            this.A = new m620(d620VarD.b, zV ? "max_duration_reached" : "inactivity", z);
                            o620Var = egc.A;
                        } else {
                            this.A = new l620(d620VarD.b, z);
                            i(d620VarD);
                            o620Var = new o620(d620VarD);
                        }
                    }
                    this.v = o620Var;
                } catch (Exception unused) {
                    this.v = egc.A;
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        obrVar.a(this);
        zsv zsvVar = (zsv) this.e;
        zsvVar.getClass();
        zsvVar.d.add(stgVar);
        zsv zsvVar2 = (zsv) this.e;
        zsvVar2.getClass();
        zsvVar2.c.add(stgVar);
    }

    public static void n(final qsv qsvVar, final dq00 dq00Var, final long j, final Function1 function1, Function0 function0, Function0 function2, String str, int i) {
        if ((i & 4) != 0) {
            function1 = null;
        }
        if ((i & 8) != 0) {
            function0 = null;
        }
        if ((i & 16) != 0) {
            function2 = new bk((byte) 10);
        }
        if ((i & 32) != 0) {
            str = null;
        }
        qsvVar.getClass();
        if (((Boolean) function2.invoke()).booleanValue()) {
            return;
        }
        synchronized (qsvVar.s) {
            if (((Boolean) function2.invoke()).booleanValue()) {
                return;
            }
            final String str2 = str;
            final Function0 function3 = function0;
            ((t4w) qsvVar.l).a(new Function0() { // from class: osv
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return qsv.o(this.b, dq00Var, str2, function1, j, function3);
                }
            });
            Unit unit = Unit.a;
        }
    }

    public static final Unit o(qsv qsvVar, dq00 dq00Var, String str, Function1 function1, long j, Function0 function0) {
        ltp ltpVar;
        a4a a4aVar = a4a.a;
        int i = Build.VERSION.SDK_INT;
        boolean z = true;
        z = i >= 29 && Trace.isEnabled();
        if (z) {
            Trace.beginSection("emb-transition-state-start");
        }
        try {
            gsp gspVar = qsvVar.h;
            if (gspVar != null) {
                hsp hspVar = (hsp) gspVar;
                tvp tvpVar = hspVar.a;
                tvpVar.e = true;
                ScheduledFuture scheduledFuture = tvpVar.d;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(true);
                }
                hspVar.e.set(true);
            }
            xsv xsvVar = ((zsv) qsvVar.e).e;
            if (xsvVar != null) {
                qsvVar.j.I(dq00Var.lifeEventType(qsvVar.u), str, xsvVar.e, dq00Var.getEndAttributes());
            }
            lbr lbrVarPostTransitionEndState = dq00Var.postTransitionEndState(qsvVar.u);
            xsv xsvVarA = ((zsv) qsvVar.e).a(new qks(qsvVar, function1, dq00Var, (byte) 14), new psv(qsvVar, dq00Var, lbrVarPostTransitionEndState, j, function0), lbrVarPostTransitionEndState);
            qsvVar.u = lbrVarPostTransitionEndState;
            f620 f620VarE = qsvVar.e();
            if (xsvVarA != null) {
                if (f620VarE != null) {
                    qsvVar.k(f620VarE.f(xsvVarA.g));
                    if (lbrVarPostTransitionEndState == lbr.FOREGROUND) {
                        ((zsv) qsvVar.e).b(xsvVarA.a, f620VarE.a());
                    }
                }
                qsvVar.f.G();
                qsvVar.j.J(xsvVarA, f620VarE);
                if (dq00Var != dq00.CRASH) {
                    if (i < 29 || !Trace.isEnabled()) {
                        z = false;
                    }
                    if (z) {
                        Trace.beginSection("emb-initiate-periodic-caching");
                    }
                    try {
                        qsvVar.s();
                        long j2 = (f620VarE == null || f620VarE.c() <= 120) ? 20000L : 60000L;
                        gsp gspVar2 = qsvVar.h;
                        if (gspVar2 != null) {
                            wef wefVar = new wef(qsvVar, j2, (byte) 3);
                            hsp hspVar2 = (hsp) gspVar2;
                            tvp tvpVar2 = hspVar2.a;
                            f32 f32Var = new f32(lbrVarPostTransitionEndState, hspVar2, xsvVarA, wefVar, (byte) 21);
                            tvpVar2.e = false;
                            tvpVar2.d = tvpVar2.a.a.scheduleWithFixedDelay(new c9i(tvpVar2, f32Var, (byte) 19), 0L, tvpVar2.c, TimeUnit.MILLISECONDS);
                        }
                        Unit unit = Unit.a;
                        if (z) {
                            Trace.endSection();
                        }
                    } finally {
                        if (z) {
                            Trace.endSection();
                        }
                    }
                }
            } else if (dq00Var == dq00.ON_BACKGROUND && (ltpVar = qsvVar.g) != null) {
                skd skdVar = (skd) qsvVar.b.c;
                skdVar.getClass();
                ltpVar.b.c(skdVar.l(new uej(y9a.b)), ltp.a(ltpVar, vsx.CRASH, otp.UNKNOWN, null, 8), null);
            }
            Unit unit2 = Unit.a;
            return Unit.a;
        } catch (Throwable th) {
            if (!z) {
                throw th;
            }
            Trace.endSection();
            throw th;
        }
    }

    public static final Unit p(qsv qsvVar, Function1 function1, dq00 dq00Var, xsv xsvVar) {
        isa isaVar;
        xsvVar.getClass();
        a4a a4aVar = a4a.a;
        boolean z = Build.VERSION.SDK_INT >= 29 && Trace.isEnabled();
        if (z) {
            Trace.beginSection("emb-end-current-session");
        }
        if (function1 != null) {
            try {
                isaVar = (isa) function1.invoke(xsvVar);
            } finally {
                if (z) {
                    Trace.endSection();
                }
            }
        } else {
            isaVar = null;
        }
        if (isaVar != null) {
            ltp ltpVar = qsvVar.g;
            if (ltpVar != null) {
                dq00Var.getClass();
                ltpVar.b.c(isaVar, ltp.a(ltpVar, vsx.SESSION, otp.SESSION, null, 10), null);
            }
        } else {
            qsvVar.getClass();
        }
        Unit unit = Unit.a;
        return Unit.a;
    }

    public static final xsv q(qsv qsvVar, dq00 dq00Var, lbr lbrVar, long j, Function0 function0) {
        boolean z;
        xsv xsvVar;
        xsv xsvVar2;
        a4a a4aVar = a4a.a;
        byte b = 0;
        boolean z2 = Build.VERSION.SDK_INT >= 29 && Trace.isEnabled();
        if (z2) {
            Trace.beginSection("emb-prepare-new-session");
        }
        try {
            qsvVar.f.z();
            Unit unit = Unit.a;
            if (z2) {
                Trace.endSection();
            }
            if (dq00Var == dq00.CRASH) {
                z = false;
                xsvVar = null;
            } else {
                if (dq00Var != dq00.INITIAL || qsvVar.u != lbr.BACKGROUND) {
                    boolean endsUserSession = dq00Var.getEndsUserSession();
                    kvf kvfVar = qsvVar.z;
                    if (endsUserSession) {
                        if (kvfVar != null) {
                            kvfVar.l();
                        }
                        qsvVar.z = null;
                        boolean zQ = ((zs5) qsvVar.d).i.q();
                        if (lbrVar != lbr.BACKGROUND || zQ) {
                            qsvVar.r(j, lbrVar);
                        } else {
                            qsvVar.m();
                        }
                        qsvVar.j(lbrVar);
                    } else {
                        if (kvfVar != null) {
                            kvfVar.l();
                        }
                        qsvVar.z = null;
                        f620 f620VarE = qsvVar.e();
                        if (f620VarE instanceof e620) {
                            e620 e620Var = (e620) f620VarE;
                            xsvVar = null;
                            z = false;
                            qsvVar.k(new d620(e620Var.a, e620Var.b, e620Var.c, e620Var.d, e620Var.e, e620Var.f, j, lbrVar == lbr.BACKGROUND));
                        } else {
                            z = false;
                            xsvVar = null;
                            if (f620VarE instanceof d620) {
                                d620 d620Var = (d620) f620VarE;
                                if (j < d620Var.a) {
                                    ((zxg) qsvVar.n).c(owg.d, new IllegalStateException("Clock shifted backwards from user session start time."));
                                } else if ((!d620Var.h || lbrVar != lbr.FOREGROUND) && !x9j.V(d620Var, qsvVar.c)) {
                                    qsvVar.k(new d620(d620Var.a, d620Var.b, d620Var.c, d620Var.d, d620Var.e, d620Var.f, j, d620Var.h));
                                }
                                qsvVar.r(j, lbrVar);
                            } else {
                                if (f620VarE != null) {
                                    k530.a();
                                    return null;
                                }
                                qsvVar.r(j, lbrVar);
                            }
                        }
                        qsvVar.j(lbrVar);
                    }
                } else if (!(qsvVar.v instanceof o620)) {
                    qsvVar.k(qsvVar.a(j));
                    Iterator it = qsvVar.t.iterator();
                    while (it.hasNext()) {
                        try {
                            ((y520) it.next()).getClass();
                            throw null;
                        } catch (Exception e) {
                            ((zxg) qsvVar.n).c(sxg.d, e);
                        }
                    }
                    qsvVar.z = new kvf(qsvVar.o.a(new jsv(qsvVar, b), 5000L, TimeUnit.MILLISECONDS));
                }
                z = false;
                xsvVar = null;
            }
            a4a a4aVar2 = a4a.a;
            boolean z3 = (Build.VERSION.SDK_INT < 29 || !Trace.isEnabled()) ? z : true;
            if (z3) {
                Trace.beginSection("emb-create-new-session");
            }
            if (function0 != null) {
                try {
                    xsvVar2 = (xsv) function0.invoke();
                } finally {
                    if (z3) {
                        Trace.endSection();
                    }
                }
            } else {
                xsvVar2 = xsvVar;
            }
            return xsvVar2;
        } catch (Throwable th) {
            if (z2) {
                Trace.endSection();
            }
            throw th;
        }
    }

    public final e620 a(long j) {
        String strA = this.p.A();
        long jO = d3j.O(this.k, ibo.USER_SESSION, null, null, 6);
        zs5 zs5Var = (zs5) this.d;
        long jIntValue = (((long) ((Number) ((v2y) zs5Var.p.c).getValue()).intValue()) * 1000) / 1000;
        mxt mxtVar = zs5Var.p;
        return new e620(j, strA, jO, jIntValue, (((long) (((Number) ((v2y) mxtVar.d).getValue()).intValue() <= ((Number) ((v2y) mxtVar.c).getValue()).intValue() ? ((Number) ((v2y) mxtVar.d).getValue()).intValue() : 1800)) * 1000) / 1000, 0, j);
    }

    @Override // defpackage.mbr
    public final void b() {
        dq00 dq00Var;
        synchronized (this.s) {
            try {
                kvf kvfVar = this.x;
                if (kvfVar != null) {
                    kvfVar.l();
                }
                this.x = null;
                f620 f620VarE = e();
                byte b = 0;
                if (f620VarE != null ? Intrinsics.f(f620VarE.d(), Boolean.TRUE) : false) {
                    dq00Var = dq00.BACKGROUND_ONLY_SESSION_END;
                } else if (f620VarE == null || !f620VarE.h(this.c)) {
                    dq00Var = (f620VarE == null || !f620VarE.j(this.c)) ? dq00.ON_FOREGROUND : dq00.MAX_DURATION;
                } else {
                    dq00Var = dq00.INACTIVITY_FOREGROUND;
                }
                dq00 dq00Var2 = dq00Var;
                long jD = this.c.d();
                n(this, dq00Var2, jD, new msv(this, jD, (byte) 3), new ksv(this, jD, b), new lsv(this, b), null, 32);
                this.r = false;
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.mbr
    public final void c() {
        long jD = this.c.d();
        byte b = 1;
        n(this, dq00.ON_BACKGROUND, jD, new msv(this, jD, (byte) 0), new ksv(this, jD, b), new lsv(this, b), null, 32);
    }

    @Override // defpackage.rp6
    public final void d(String str) {
        long jD = this.c.d();
        n(this, dq00.CRASH, jD, new suu(this, jD, str), null, null, str, 24);
    }

    public final f620 e() {
        p620 p620Var = this.v;
        o620 o620Var = p620Var instanceof o620 ? (o620) p620Var : null;
        if (o620Var != null) {
            return o620Var.b;
        }
        return null;
    }

    public final int f() {
        f620 f620VarE = e();
        return (f620VarE != null ? f620VarE.e() : 0) + 1;
    }

    public final int g() {
        return d3j.O(this.k, ibo.SESSION_PART, null, new lsv(this, (byte) 2), 2);
    }

    public final void h() {
        gsp gspVar;
        if (this.u != lbr.BACKGROUND || (gspVar = this.h) == null) {
            return;
        }
        ((hsp) gspVar).e.set(true);
    }

    public final void i(d620 d620Var) {
        if (d620Var == null || d620Var.h) {
            return;
        }
        kvf kvfVar = this.y;
        if (kvfVar != null) {
            kvfVar.l();
        }
        long jMax = Math.max(d620Var.d - ((this.c.d() - d620Var.a) / 1000), 0L);
        this.y = new kvf(this.o.a(new jsv(this, (byte) 2), jMax, TimeUnit.SECONDS));
    }

    public final void j(lbr lbrVar) {
        f620 f620VarE = e();
        d620 d620Var = f620VarE instanceof d620 ? (d620) f620VarE : null;
        if (lbrVar == lbr.FOREGROUND && this.y == null) {
            i(d620Var);
            return;
        }
        if (lbrVar == lbr.BACKGROUND) {
            kvf kvfVar = this.x;
            if (kvfVar != null) {
                kvfVar.l();
            }
            if (d620Var == null || d620Var.h) {
                return;
            }
            this.x = new kvf(this.o.a(new jsv(this, (byte) 1), d620Var.e, TimeUnit.SECONDS));
        }
    }

    public final void k(f620 f620Var) {
        d620 d620Var;
        if (f620Var instanceof d620) {
            d620Var = (d620) f620Var;
        } else if (!(f620Var instanceof e620)) {
            k530.a();
            return;
        } else {
            e620 e620Var = (e620) f620Var;
            d620Var = new d620(e620Var.a, e620Var.b, e620Var.c, e620Var.d, e620Var.e, e620Var.f, e620Var.g, true);
        }
        ((t4w) ((aih) this.m.c)).b(new tc00(d620Var, (byte) 24));
        this.v = new o620(f620Var);
    }

    public final void l() {
        a4a a4aVar = a4a.a;
        boolean z = Build.VERSION.SDK_INT >= 29 && Trace.isEnabled();
        if (z) {
            Trace.beginSection("emb-start-first-session");
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            long jD = this.c.d();
            n(this, dq00.INITIAL, jD, null, new ksv(this, jD, (byte) 2), null, null, 52);
            Unit unit = Unit.a;
        } finally {
            h18.p(jElapsedRealtime, a4a.b, "start-first-session");
            if (z) {
                Trace.endSection();
            }
        }
    }

    public final void m() {
        f620 f620VarE = e();
        if (f620VarE != null) {
            kvf kvfVar = this.y;
            if (kvfVar != null) {
                kvfVar.l();
            }
            this.y = null;
            kvf kvfVar2 = this.x;
            if (kvfVar2 != null) {
                kvfVar2.l();
            }
            this.x = null;
            ((t4w) ((aih) this.m.c)).b(new pu10((byte) 7));
            this.v = chg.z;
            f620VarE.a().getClass();
            Iterator it = this.t.iterator();
            while (it.hasNext()) {
                try {
                    ((y520) it.next()).getClass();
                    throw null;
                } catch (Exception e) {
                    ((zxg) this.n).c(sxg.d, e);
                }
            }
        }
    }

    public final void r(long j, lbr lbrVar) {
        m();
        e620 e620VarA = a(j);
        k(new d620(e620VarA.a, e620VarA.b, e620VarA.c, e620VarA.d, e620VarA.e, 0, e620VarA.g, lbrVar == lbr.BACKGROUND));
        Iterator it = this.t.iterator();
        while (it.hasNext()) {
            try {
                ((y520) it.next()).getClass();
                throw null;
            } catch (Exception e) {
                ((zxg) this.n).c(sxg.d, e);
            }
        }
    }

    public final void s() {
        String strValueOf = String.valueOf(TimeUnit.MILLISECONDS.toNanos(this.c.d()));
        ufy ufyVar = this.i;
        ufyVar.a("emb.heartbeat_time_unix_nano", strValueOf);
        ufyVar.a("emb.terminated", "true");
    }
}
