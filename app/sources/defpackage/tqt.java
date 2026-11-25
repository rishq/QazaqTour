package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tqt {
    public final hys a;
    public final e6x b;
    public final g1s c;

    public tqt(hys hysVar) {
        this.a = hysVar;
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        e6x e6xVarO = al6.O(aaaVar);
        this.b = e6xVarO;
        this.c = oo3.s(e6xVarO);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0075, code lost:
    
        if (((defpackage.ycd) r12).collect(r2, r0) == r1) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(long r10, defpackage.yk6 r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof defpackage.sqt
            if (r0 == 0) goto L13
            r0 = r12
            sqt r0 = (defpackage.sqt) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            sqt r0 = new sqt
            r0.<init>(r9, r12)
        L18:
            java.lang.Object r12 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L37
            if (r2 == r4) goto L31
            if (r2 != r3) goto L2a
            defpackage.hzg.W(r12)
            goto L78
        L2a:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r9)
            r9 = 0
            return r9
        L31:
            long r10 = r0.h
            defpackage.hzg.W(r12)
            goto L66
        L37:
            defpackage.hzg.W(r12)
        L3a:
            e6x r12 = r9.b
            java.lang.Object r2 = r12.getValue()
            r5 = r2
            java.util.Map r5 = (java.util.Map) r5
            java.lang.Long r6 = new java.lang.Long
            r6.<init>(r10)
            kotlin.Pair r7 = new kotlin.Pair
            g4h r8 = defpackage.g4h.a
            r7.<init>(r6, r8)
            java.util.Map r5 = defpackage.sjk.i(r5, r7)
            boolean r12 = r12.k(r2, r5)
            if (r12 == 0) goto L3a
            r0.h = r10
            r0.k = r4
            hys r12 = r9.a
            ycd r12 = r12.p(r10)
            if (r12 != r1) goto L66
            goto L77
        L66:
            ycd r12 = (defpackage.ycd) r12
            cvn r2 = new cvn
            r2.<init>(r9, r10, r3)
            r0.h = r10
            r0.k = r3
            java.lang.Object r9 = r12.collect(r2, r0)
            if (r9 != r1) goto L78
        L77:
            return r1
        L78:
            kotlin.Unit r9 = kotlin.Unit.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tqt.a(long, yk6):java.lang.Object");
    }
}
