package defpackage;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class myn extends rjl {
    public final kx50 g;
    public final ynn h;
    public final pqn i;
    public final hqn j;
    public final dsn k;
    public final fvn l;
    public final lqn m;
    public final e6x n;
    public final g1s o;
    public final sm3 p;
    public final eh4 q;

    public myn(kx50 kx50Var, ynn ynnVar, pqn pqnVar, hqn hqnVar, dsn dsnVar, fvn fvnVar, lqn lqnVar) {
        dsnVar.getClass();
        this.g = kx50Var;
        this.h = ynnVar;
        this.i = pqnVar;
        this.j = hqnVar;
        this.k = dsnVar;
        this.l = fvnVar;
        this.m = lqnVar;
        e6x e6xVarO = al6.O(new hyn());
        this.n = e6xVarO;
        this.o = oo3.s(e6xVarO);
        Continuation continuation = null;
        sm3 sm3VarI = ut3.I(Integer.MAX_VALUE, null, null, 6);
        this.p = sm3VarI;
        this.q = j740.t(sm3VarI);
        ln1.f0(a930.G(this), null, null, new txn(this, continuation, (byte) 0), 3);
        ln1.f0(a930.G(this), null, null, new txn(this, continuation, (byte) 1), 3);
    }

    @Override // defpackage.rjl
    public final s63 D6() {
        return new hyn();
    }

    @Override // defpackage.rjl
    public final void F6(v13 v13Var) {
        v13Var.getClass();
        ln1.f0(a930.G(this), null, null, new ibd(v13Var, this, null, (byte) 19), 3);
    }

    @Override // defpackage.rjl
    public final s63 G6(v13 v13Var, s63 s63Var) {
        hyn hynVar = (hyn) s63Var;
        v13Var.getClass();
        hynVar.getClass();
        if (!(v13Var instanceof fyn)) {
            k530.l("Failed requirement.");
            return null;
        }
        fyn fynVar = (fyn) v13Var;
        if ((fynVar instanceof uxn) || (fynVar instanceof vxn) || (fynVar instanceof zxn) || (fynVar instanceof byn) || (fynVar instanceof eyn) || (fynVar instanceof cyn) || (fynVar instanceof wxn) || (fynVar instanceof dyn) || (fynVar instanceof xxn) || (fynVar instanceof ayn) || (fynVar instanceof yxn)) {
            return hynVar;
        }
        k530.a();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x008e  */
    /* JADX WARN: Code duplicated, block: B:44:0x009d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x0099 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0073, code lost:
    
        if (r6.p.send(r2, r0) == r1) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object H6(defpackage.yk6 r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof defpackage.lyn
            if (r0 == 0) goto L13
            r0 = r7
            lyn r0 = (defpackage.lyn) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            lyn r0 = new lyn
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.j
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L35
            if (r2 == r5) goto L31
            if (r2 != r4) goto L2b
            defpackage.hzg.W(r7)
            goto L76
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            return r3
        L31:
            defpackage.hzg.W(r7)
            goto L45
        L35:
            defpackage.hzg.W(r7)
            r0.j = r5
            dsn r7 = r6.k
            jnn r7 = (defpackage.jnn) r7
            java.lang.Object r7 = r7.g(r0)
            if (r7 != r1) goto L45
            goto L75
        L45:
            csn r7 = (defpackage.csn) r7
            if (r7 == 0) goto Lb8
            boolean r2 = r7 instanceof defpackage.bsn
            if (r2 == 0) goto L52
            bsn r7 = (defpackage.bsn) r7
            java.util.List r7 = r7.a
            goto L78
        L52:
            boolean r2 = r7 instanceof defpackage.asn
            if (r2 == 0) goto Lb8
            jyn r2 = new jyn
            asn r7 = (defpackage.asn) r7
            java.lang.Throwable r7 = r7.getThrowable()
            java.lang.String r7 = r7.getMessage()
            java.lang.String r5 = "Failed to load observations: "
            java.lang.String r7 = defpackage.rr4.l(r5, r7)
            r2.<init>(r7)
            r0.j = r4
            sm3 r7 = r6.p
            java.lang.Object r7 = r7.send(r2, r0)
            if (r7 != r1) goto L76
        L75:
            return r1
        L76:
            y9a r7 = defpackage.y9a.b
        L78:
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r7 = r7.iterator()
        L88:
            boolean r2 = r7.hasNext()
            if (r2 == 0) goto La1
            java.lang.Object r2 = r7.next()
            r4 = r2
            zjn r4 = (defpackage.zjn) r4
            mon r4 = r4.b
            if (r4 != 0) goto L9d
            r0.add(r2)
            goto L88
        L9d:
            r1.add(r2)
            goto L88
        La1:
            e6x r7 = r6.n
            java.lang.Object r2 = r7.getValue()
            r4 = r2
            hyn r4 = (defpackage.hyn) r4
            r5 = 4
            hyn r4 = defpackage.hyn.a(r4, r0, r1, r3, r5)
            boolean r7 = r7.k(r2, r4)
            if (r7 == 0) goto La1
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        Lb8:
            defpackage.k530.a()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.myn.H6(yk6):java.lang.Object");
    }
}
