package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.R;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class nz5 extends bl20 {
    public final wde c;
    public final zt9 d;
    public final iee e;
    public final fo6 f;
    public final kpe g;
    public final yif h;
    public final vi i;
    public final wv j;
    public final kvf k;
    public final n640 l;
    public final ao6 m;
    public final tfj n;
    public final qlf o;
    public final pyx p;
    public final x66 q;
    public final yde r;
    public final aa9 s;
    public final e6x t;
    public final e6x u;
    public final m4w v;
    public final m4w w;

    public nz5(wde wdeVar, zt9 zt9Var, iee ieeVar, fo6 fo6Var, kpe kpeVar, yif yifVar, vi viVar, wv wvVar, kvf kvfVar, n640 n640Var, ao6 ao6Var, tfj tfjVar, qlf qlfVar, pyx pyxVar, x66 x66Var, yde ydeVar, aa9 aa9Var) {
        wdeVar.getClass();
        kpeVar.getClass();
        yifVar.getClass();
        ao6Var.getClass();
        tfjVar.getClass();
        qlfVar.getClass();
        ydeVar.getClass();
        this.c = wdeVar;
        this.d = zt9Var;
        this.e = ieeVar;
        this.f = fo6Var;
        this.g = kpeVar;
        this.h = yifVar;
        this.i = viVar;
        this.j = wvVar;
        this.k = kvfVar;
        this.l = n640Var;
        this.m = ao6Var;
        this.n = tfjVar;
        this.o = qlfVar;
        this.p = pyxVar;
        this.q = x66Var;
        this.r = ydeVar;
        this.s = aa9Var;
        e6x e6xVarO = al6.O(oz5.f);
        this.t = e6xVarO;
        this.u = e6xVarO;
        m4w m4wVarC = cn1.c(0, 0, null, 7);
        this.v = m4wVarC;
        this.w = m4wVarC;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0070, code lost:
    
        if (H6(r2, r10, r0) == r1) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00c8, code lost:
    
        if (r9 == r1) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B6(defpackage.yk6 r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nz5.B6(yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0064, code lost:
    
        if (M6(r0) == r1) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0081, code lost:
    
        if (L6(r2, r9, r0) == r1) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0094, code lost:
    
        if (M6(r0) == r1) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object C6(defpackage.yk6 r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof defpackage.fz5
            if (r0 == 0) goto L13
            r0 = r9
            fz5 r0 = (defpackage.fz5) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            fz5 r0 = new fz5
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.j
            r3 = 0
            r4 = 4
            r5 = 3
            r6 = 2
            r7 = 1
            if (r2 == 0) goto L40
            if (r2 == r7) goto L38
            if (r2 == r6) goto L34
            if (r2 == r5) goto L34
            if (r2 != r4) goto L2e
            goto L34
        L2e:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            return r3
        L34:
            defpackage.hzg.W(r9)
            goto L97
        L38:
            defpackage.hzg.W(r9)
            gct r9 = (defpackage.gct) r9
            java.lang.Object r9 = r9.b
            goto L4e
        L40:
            defpackage.hzg.W(r9)
            r0.j = r7
            wde r9 = r8.c
            java.lang.Object r9 = r9.a(r0)
            if (r9 != r1) goto L4e
            goto L96
        L4e:
            java.lang.Throwable r2 = defpackage.gct.b(r9)
            if (r2 != 0) goto L88
            wj4 r9 = (defpackage.wj4) r9
            vj4 r2 = defpackage.vj4.a
            boolean r2 = kotlin.jvm.internal.Intrinsics.f(r9, r2)
            if (r2 == 0) goto L67
            r0.j = r6
            java.lang.Object r8 = r8.M6(r0)
            if (r8 != r1) goto L97
            goto L96
        L67:
            boolean r2 = r9 instanceof defpackage.uj4
            if (r2 == 0) goto L84
            uj4 r9 = (defpackage.uj4) r9
            java.util.ArrayList r9 = r9.a
            gee r2 = defpackage.gee.ACTIVITY_EXPORT
            boolean r2 = r9.contains(r2)
            gee r3 = defpackage.gee.COURSE_IMPORT
            boolean r9 = r9.contains(r3)
            r0.j = r5
            java.lang.Object r8 = r8.L6(r2, r9, r0)
            if (r8 != r1) goto L97
            goto L96
        L84:
            defpackage.k530.a()
            return r3
        L88:
            r9 = 2131953051(0x7f13059b, float:1.9542562E38)
            r8.J6(r9)
            r0.j = r4
            java.lang.Object r8 = r8.M6(r0)
            if (r8 != r1) goto L97
        L96:
            return r1
        L97:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nz5.C6(yk6):java.lang.Object");
    }

    public final void D6() {
        if (((oz5) this.t.getValue()).c == r3r.DEFAULT) {
            this.i.b(iy5.Coros);
        }
        I6(iy5.Coros);
        ln1.f0(a930.G(this), null, null, new dz5(this, null, (byte) 5), 3);
    }

    public final void E6() {
        e6x e6xVar;
        Object value;
        oz5 oz5VarA;
        do {
            e6xVar = this.t;
            value = e6xVar.getValue();
            oz5VarA = (oz5) value;
            ea9 ea9Var = oz5VarA.b;
            ba9 ba9Var = ea9Var instanceof ba9 ? (ba9) ea9Var : null;
            if (ba9Var != null) {
                oz5VarA = oz5.a(oz5VarA, null, ba9.b(ba9Var, false, false, false, false, 447), null, null, 13);
            }
        } while (!e6xVar.k(value, oz5VarA));
    }

    public final void F6() {
        ln1.f0(a930.G(this), null, null, new dz5(this, null, (byte) 10), 3);
    }

    public final void G6() {
        this.p.b(p2y.DeviceIntegrationChanged, a.c(i1y.ME));
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:25:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:28:0x0126  */
    /* JADX WARN: Code duplicated, block: B:30:0x0129  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00ef -> B:13:0x0049). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object H6(boolean r24, boolean r25, defpackage.yk6 r26) {
        /*
            Method dump skipped, instruction units count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nz5.H6(boolean, boolean, yk6):java.lang.Object");
    }

    public final void I6(iy5 iy5Var) {
        e6x e6xVar;
        Object value;
        do {
            e6xVar = this.t;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, oz5.a((oz5) value, null, new ca9(iy5Var), null, null, 13)));
    }

    public final void J6(int i) {
        e6x e6xVar;
        Object value;
        do {
            e6xVar = this.t;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, oz5.a((oz5) value, null, null, null, Integer.valueOf(i), 7)));
    }

    public final void K6(oz5 oz5Var, aee aeeVar) {
        this.t.m(null, oz5.a(oz5Var, null, null, null, Integer.valueOf(aeeVar == aee.AccountAlreadyLinked ? R.string.garmin_connect_account_in_use : R.string.garmin_connect_unable_to_authorize), 7));
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:25:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:28:0x0126  */
    /* JADX WARN: Code duplicated, block: B:30:0x0129  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00ef -> B:13:0x0049). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object L6(boolean r24, boolean r25, defpackage.yk6 r26) {
        /*
            Method dump skipped, instruction units count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nz5.L6(boolean, boolean, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object M6(yk6 yk6Var) {
        mz5 mz5Var;
        iy5 iy5Var;
        Object objB;
        if (yk6Var instanceof mz5) {
            mz5Var = (mz5) yk6Var;
            int i = mz5Var.l;
            if ((i & Level.ALL_INT) != 0) {
                mz5Var.l = i - Level.ALL_INT;
            } else {
                mz5Var = new mz5(this, yk6Var);
            }
        } else {
            mz5Var = new mz5(this, yk6Var);
        }
        Object obj = mz5Var.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = mz5Var.l;
        if (i2 == 0) {
            hzg.W(obj);
            iy5Var = iy5.Garmin;
            mz5Var.h = this;
            mz5Var.i = iy5Var;
            mz5Var.l = 1;
            objB = this.j.a.b(ggc.GarminOAuthDeprecationMessage, mz5Var);
            if (objB == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            iy5 iy5Var2 = mz5Var.i;
            nz5 nz5Var = mz5Var.h;
            hzg.W(obj);
            iy5Var = iy5Var2;
            this = nz5Var;
            objB = obj;
        }
        this.N6(iy5Var, ((Boolean) objB).booleanValue());
        return Unit.a;
    }

    public final void N6(iy5 iy5Var, boolean z) {
        e6x e6xVar;
        Object value;
        do {
            e6xVar = this.t;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, oz5.a((oz5) value, null, new da9(iy5Var, z), null, null, 13)));
    }

    public final void O6(List list) {
        ea9 ea9Var = ((oz5) this.t.getValue()).b;
        Continuation continuation = null;
        ba9 ba9Var = ea9Var instanceof ba9 ? (ba9) ea9Var : null;
        if (ba9Var == null || !ba9Var.i) {
            P6(true);
            ln1.f0(a930.G(this), null, null, new ia(this, list, continuation, (byte) 8), 3);
        }
    }

    public final void P6(boolean z) {
        boolean z2;
        while (true) {
            e6x e6xVar = this.t;
            Object value = e6xVar.getValue();
            oz5 oz5VarA = (oz5) value;
            ea9 ea9Var = oz5VarA.b;
            if (ea9Var instanceof ba9) {
                z2 = z;
                oz5VarA = oz5.a(oz5VarA, null, ba9.b((ba9) ea9Var, false, false, false, z2, 255), null, null, 13);
            } else {
                z2 = z;
            }
            if (e6xVar.k(value, oz5VarA)) {
                return;
            } else {
                z = z2;
            }
        }
    }
}
