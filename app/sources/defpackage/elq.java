package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class elq {
    public final yza a;
    public final kfa b;
    public final qvy c;
    public final tf10 d;
    public final tfj e;

    public elq(yza yzaVar, kfa kfaVar, qvy qvyVar, tf10 tf10Var, tfj tfjVar) {
        yzaVar.getClass();
        kfaVar.getClass();
        tf10Var.getClass();
        tfjVar.getClass();
        this.a = yzaVar;
        this.b = kfaVar;
        this.c = qvyVar;
        this.d = tf10Var;
        this.e = tfjVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x007d, code lost:
    
        if (r8 == r1) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.yk6 r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof defpackage.clq
            if (r0 == 0) goto L13
            r0 = r8
            clq r0 = (defpackage.clq) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            clq r0 = new clq
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L42
            if (r2 == r4) goto L38
            if (r2 != r3) goto L32
            defpackage.hzg.W(r8)     // Catch: java.lang.Throwable -> L2f
            gct r8 = (defpackage.gct) r8     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r8 = r8.b     // Catch: java.lang.Throwable -> L2f
            goto L80
        L2f:
            r0 = move-exception
            r8 = r0
            goto L88
        L32:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r7)
            return r5
        L38:
            elq r2 = r0.h
            defpackage.hzg.W(r8)     // Catch: java.lang.Throwable -> L2f
            gct r8 = (defpackage.gct) r8     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r8 = r8.b     // Catch: java.lang.Throwable -> L2f
            goto L5a
        L42:
            defpackage.hzg.W(r8)
            ect r8 = defpackage.gct.c     // Catch: java.lang.Throwable -> L2f
            yza r8 = r7.a     // Catch: java.lang.Throwable -> L2f
            dlq r2 = new dlq     // Catch: java.lang.Throwable -> L2f
            r2.<init>(r7, r5)     // Catch: java.lang.Throwable -> L2f
            r0.h = r7     // Catch: java.lang.Throwable -> L2f
            r0.k = r4     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r8 = r8.b(r2, r0)     // Catch: java.lang.Throwable -> L2f
            if (r8 != r1) goto L59
            goto L7f
        L59:
            r2 = r7
        L5a:
            defpackage.hzg.W(r8)     // Catch: java.lang.Throwable -> L2f
            kfa$a r8 = (kfa.a) r8     // Catch: java.lang.Throwable -> L2f
            java.util.List r8 = r8.getUsers()     // Catch: java.lang.Throwable -> L2f
            r8.getClass()     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r8 = kotlin.collections.CollectionsKt.U(r8)     // Catch: java.lang.Throwable -> L2f
            r8.getClass()     // Catch: java.lang.Throwable -> L2f
            kfa$a$b r8 = (kfa.a.b) r8     // Catch: java.lang.Throwable -> L2f
            tf10 r2 = r2.d     // Catch: java.lang.Throwable -> L2f
            wq10 r8 = defpackage.lfa.a(r8)     // Catch: java.lang.Throwable -> L2f
            r0.h = r5     // Catch: java.lang.Throwable -> L2f
            r0.k = r3     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r8 = r2.b(r8, r0)     // Catch: java.lang.Throwable -> L2f
            if (r8 != r1) goto L80
        L7f:
            return r1
        L80:
            defpackage.hzg.W(r8)     // Catch: java.lang.Throwable -> L2f
            kotlin.Unit r8 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L2f
            ect r0 = defpackage.gct.c     // Catch: java.lang.Throwable -> L2f
            goto L90
        L88:
            ect r0 = defpackage.gct.c
            fct r0 = new fct
            r0.<init>(r8)
            r8 = r0
        L90:
            java.lang.Throwable r3 = defpackage.gct.b(r8)
            if (r3 == 0) goto Lb1
            pfj r0 = defpackage.pfj.a
            java.util.Set r5 = defpackage.luv.b(r0)
            r6 = 8
            tfj r0 = r7.e
            java.lang.String r1 = "PlusWelcomeRepository"
            java.lang.String r2 = "Failed to sync user"
            r4 = 0
            defpackage.tfj.k(r0, r1, r2, r3, r4, r5, r6)
            qvy r7 = r7.c
            java.lang.Object r7 = r7.c
            ba20 r7 = (defpackage.ba20) r7
            r7.getClass()
        Lb1:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.elq.a(yk6):java.lang.Object");
    }
}
