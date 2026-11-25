package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pgm implements mgm {
    public final i7m a;
    public final c0u b;
    public final dc8 c;
    public final tfj d;
    public final io6 e;

    public pgm(i7m i7mVar, c0u c0uVar, dc8 dc8Var, tfj tfjVar, io6 io6Var) {
        i7mVar.getClass();
        dc8Var.getClass();
        tfjVar.getClass();
        io6Var.getClass();
        this.a = i7mVar;
        this.b = c0uVar;
        this.c = dc8Var;
        this.d = tfjVar;
        this.e = io6Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0066, code lost:
    
        if (r6 == r1) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.util.List r7, defpackage.yk6 r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof defpackage.ngm
            if (r0 == 0) goto L13
            r0 = r8
            ngm r0 = (defpackage.ngm) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            ngm r0 = new ngm
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3d
            if (r2 == r5) goto L35
            if (r2 != r4) goto L2f
            java.util.List r6 = r0.h
            java.util.List r6 = (java.util.List) r6
            defpackage.hzg.W(r8)
            goto L69
        L2f:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            return r3
        L35:
            java.util.List r7 = r0.h
            java.util.List r7 = (java.util.List) r7
            defpackage.hzg.W(r8)
            goto L50
        L3d:
            defpackage.hzg.W(r8)
            r8 = r7
            java.util.List r8 = (java.util.List) r8
            r0.h = r8
            r0.k = r5
            i7m r8 = r6.a
            java.lang.Object r8 = r8.a(r7, r0)
            if (r8 != r1) goto L50
            goto L68
        L50:
            r0.h = r3
            r0.k = r4
            c0u r6 = r6.b
            io6 r8 = r6.f
            ov4 r2 = new ov4
            r2.<init>(r7, r6, r3)
            java.lang.Object r6 = defpackage.ln1.K0(r8, r2, r0)
            if (r6 != r1) goto L64
            goto L66
        L64:
            kotlin.Unit r6 = kotlin.Unit.a
        L66:
            if (r6 != r1) goto L69
        L68:
            return r1
        L69:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pgm.a(java.util.List, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0052, code lost:
    
        if (a((java.util.List) r8, r0) == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(java.util.ArrayList r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof defpackage.ogm
            if (r0 == 0) goto L13
            r0 = r8
            ogm r0 = (defpackage.ogm) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            ogm r0 = new ogm
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.j
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L35
            if (r2 == r4) goto L31
            if (r2 != r3) goto L2b
            defpackage.hzg.W(r8)
            goto L55
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            return r5
        L31:
            defpackage.hzg.W(r8)
            goto L4a
        L35:
            defpackage.hzg.W(r8)
            ewj r8 = new ewj
            r2 = 29
            r8.<init>(r6, r7, r5, r2)
            r0.j = r4
            io6 r7 = r6.e
            java.lang.Object r8 = defpackage.ln1.K0(r7, r8, r0)
            if (r8 != r1) goto L4a
            goto L54
        L4a:
            java.util.List r8 = (java.util.List) r8
            r0.j = r3
            java.lang.Object r6 = r6.a(r8, r0)
            if (r6 != r1) goto L55
        L54:
            return r1
        L55:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pgm.b(java.util.ArrayList, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
