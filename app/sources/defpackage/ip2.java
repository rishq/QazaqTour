package defpackage;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ip2 {
    public final wvh a;
    public final v4m b;
    public final tq1 c;
    public final a420 d;
    public final zt9 e;
    public final to6 f;
    public final io6 g;
    public final ofy h;
    public final e6x i;
    public final g1s j;
    public y1x k;
    public boolean l;
    public final e6x m;
    public final e1s n;

    public ip2(wvh wvhVar, v4m v4mVar, tq1 tq1Var, a420 a420Var, zt9 zt9Var, to6 to6Var, io6 io6Var, ofy ofyVar) {
        wvhVar.getClass();
        a420Var.getClass();
        to6Var.getClass();
        io6Var.getClass();
        ofyVar.getClass();
        this.a = wvhVar;
        this.b = v4mVar;
        this.c = tq1Var;
        this.d = a420Var;
        this.e = zt9Var;
        this.f = to6Var;
        this.g = io6Var;
        this.h = ofyVar;
        e6x e6xVarO = al6.O(mp2.a);
        this.i = e6xVarO;
        this.j = oo3.s(e6xVarO);
        e6x e6xVarO2 = al6.O(null);
        this.m = e6xVarO2;
        this.n = oo3.r(e6xVarO2);
    }

    public final g1s a() {
        return this.j;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006a, code lost:
    
        if (r7.invoke(r0) == r1) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.hp2 r7, defpackage.yk6 r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof defpackage.fp2
            if (r0 == 0) goto L13
            r0 = r8
            fp2 r0 = (defpackage.fp2) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            fp2 r0 = new fp2
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L37
            if (r2 == r5) goto L31
            if (r2 != r4) goto L2b
            defpackage.hzg.W(r8)
            goto L6d
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            return r3
        L31:
            hp2 r7 = r0.h
            defpackage.hzg.W(r8)
            goto L4b
        L37:
            defpackage.hzg.W(r8)
            r0.h = r7
            r0.k = r5
            tq1 r8 = r6.c
            hgc r8 = r8.a
            ggc r2 = defpackage.ggc.TrexNavigatorAutoPause
            java.lang.Object r8 = r8.b(r2, r0)
            if (r8 != r1) goto L4b
            goto L6c
        L4b:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            r2 = 12
            java.lang.String r5 = "AutoPauseController"
            ofy r6 = r6.h
            if (r8 == 0) goto L70
            tfj r6 = r6.a()
            java.lang.String r8 = "Feature flag enabled, proceeding"
            defpackage.tfj.i(r6, r5, r8, r3, r2)
            r0.h = r3
            r0.k = r4
            java.lang.Object r6 = r7.invoke(r0)
            if (r6 != r1) goto L6d
        L6c:
            return r1
        L6d:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        L70:
            tfj r6 = r6.a()
            java.lang.String r7 = "Feature flag disabled, skipping monitoring"
            defpackage.tfj.i(r6, r5, r7, r3, r2)
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ip2.b(hp2, yk6):java.lang.Object");
    }

    public final void c(ym ymVar) {
        this.m.m(null, ymVar);
        e6x e6xVar = this.i;
        pp2 pp2Var = (pp2) e6xVar.getValue();
        bn bnVar = ymVar.a;
        eq00 eq00Var = ymVar.b;
        int[] iArr = ep2.a;
        int i = iArr[bnVar.ordinal()];
        wvh wvhVar = this.a;
        lp2 lp2Var = lp2.a;
        ofy ofyVar = this.h;
        op2 op2Var = op2.a;
        switch (i) {
            case 1:
            case 2:
                if (eq00Var == eq00.Enter && Intrinsics.f(pp2Var, op2Var)) {
                    tfj.i(ofyVar.a(), "AutoPauseController", "Stationary transition enter: auto pausing", null, 12);
                    Object obj = wvhVar.get();
                    obj.getClass();
                    ((pcz) ((qdz) obj)).w(b9m.AutoPause);
                    e6xVar.m(null, lp2Var);
                    return;
                }
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                break;
            default:
                k530.a();
        }
        switch (iArr[bnVar.ordinal()]) {
            case 1:
            case 2:
            case 7:
                break;
            case 3:
            case 4:
            case 5:
            case 6:
                if (eq00Var == eq00.Enter) {
                    pp2Var.getClass();
                    if (pp2Var.equals(lp2Var) || pp2Var.equals(np2.a)) {
                        tfj.i(ofyVar.a(), "AutoPauseController", "Stationary transition exit: auto resuming", null, 12);
                        Object obj2 = wvhVar.get();
                        obj2.getClass();
                        ((pcz) ((qdz) obj2)).E(b9m.AutoPause);
                        e6xVar.m(null, op2Var);
                    }
                }
                break;
            default:
                k530.a();
                break;
        }
    }

    public final void d() {
        e6x e6xVar = this.i;
        Continuation continuation = null;
        if (!Intrinsics.f((pp2) e6xVar.getValue(), mp2.a)) {
            tfj.i(this.h.a(), "AutoPauseController", d6e.n("startMonitoring called but state is ", ", skipping", e6xVar.getValue()), null, 12);
            return;
        }
        y1x y1xVar = this.k;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        this.k = ln1.f0(this.f, this.g, null, new l0(this, continuation, (byte) 20), 2);
    }

    public final void e() {
        tfj.i(this.h.a(), "AutoPauseController", "Stopping auto-pause monitoring", null, 12);
        y1x y1xVar = this.k;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        this.k = null;
        if (this.l) {
            this.l = false;
            a420 a420Var = this.d;
            a420Var.h.startWith(a420Var.b, new tc00(a420Var, (byte) 19));
        }
        this.i.m(null, mp2.a);
    }
}
