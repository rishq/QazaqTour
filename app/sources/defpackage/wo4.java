package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wo4 {
    public final to6 a;
    public final vte b;
    public final m920 c;
    public final tfj d;

    public wo4(to6 to6Var, vte vteVar, m920 m920Var, tfj tfjVar) {
        to6Var.getClass();
        tfjVar.getClass();
        this.a = to6Var;
        this.b = vteVar;
        this.c = m920Var;
        this.d = tfjVar;
    }

    public final void a() {
        ln1.f0(this.a, null, null, new l0(this, null, (byte) 26), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0056, code lost:
    
        if (r8.c.b(r0) == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.yk6 r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof defpackage.vo4
            if (r0 == 0) goto L13
            r0 = r9
            vo4 r0 = (defpackage.vo4) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            vo4 r0 = new vo4
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.j
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L35
            if (r2 == r5) goto L31
            if (r2 != r4) goto L2b
            defpackage.hzg.W(r9)
            goto L59
        L2b:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            return r3
        L31:
            defpackage.hzg.W(r9)
            goto L4e
        L35:
            defpackage.hzg.W(r9)
            java.lang.String r9 = "Clearing offer and current subscription caches"
            r2 = 12
            tfj r6 = r8.d
            java.lang.String r7 = "ClearPurchaseCachesUseCase"
            defpackage.tfj.i(r6, r7, r9, r3, r2)
            r0.j = r5
            vte r9 = r8.b
            java.lang.Object r9 = r9.a(r0)
            if (r9 != r1) goto L4e
            goto L58
        L4e:
            r0.j = r4
            m920 r8 = r8.c
            java.lang.Object r8 = r8.b(r0)
            if (r8 != r1) goto L59
        L58:
            return r1
        L59:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wo4.b(yk6):java.lang.Object");
    }
}
